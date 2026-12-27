package com.tragicbosses;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Matrix4f;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.world.phys.Vec3;
import com.mojang.math.Vector3f;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class EmpariahRenderer extends MobRenderer<EmpariahEntity, EmpariahModel> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(TragicBosses.ID, "textures/entity/empariah.png");
    private static final RenderType GLOW =
            RenderType.eyes(new ResourceLocation(TragicBosses.ID, "textures/entity/empariah_glow.png"));

    public EmpariahRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new EmpariahModel(ctx.bakeLayer(EmpariahModel.LAYER)), 1.3F);
        addLayer(new EyesLayer<EmpariahEntity, EmpariahModel>(this) {
            @Override public RenderType renderType() { return GLOW; }
        });
    }

    @Override public ResourceLocation getTextureLocation(EmpariahEntity e) { return TEXTURE; }

    @Override protected void setupRotations(EmpariahEntity e, PoseStack pose, float age, float yaw, float partial) {
        pose.mulPose(Vector3f.YP.rotationDegrees(180.0F - yaw));
    }

    @Override protected void scale(EmpariahEntity e, PoseStack pose, float partial) {
        pose.scale(1.1F, 1.1F, 1.1F);
    }

    // Chorro helado en forma de cono: tres capas, de la más ancha y suave a la más fina y brillante
    private static void breath(EmpariahEntity e, float partial, PoseStack pose, MultiBufferSource buffers) {
        Vec3 dir = e.getViewVector(partial);
        Vec3 side = dir.cross(new Vec3(0, 1, 0)).normalize();
        Vec3 up = side.cross(dir).normalize();
        Vec3 mouth = new Vec3(0, 2.9, 0).add(dir.scale(1.2));
        VertexConsumer buffer = buffers.getBuffer(RenderType.lightning());
        Matrix4f m = pose.last().pose();
        float time = (e.tickCount + partial) * 0.35F;
        float[][] layers = {{2.2F, 0.20F}, {1.4F, 0.35F}, {0.6F, 0.75F}};
        for (float[] layer : layers) {
            for (int i = 0; i < 10; i++) {
                double a = time + i * Math.PI / 5, b = time + (i + 1) * Math.PI / 5;
                Vec3 end = mouth.add(dir.scale(8));
                Vec3 p1 = end.add(side.scale(Math.cos(a) * layer[0])).add(up.scale(Math.sin(a) * layer[0]));
                Vec3 p2 = end.add(side.scale(Math.cos(b) * layer[0])).add(up.scale(Math.sin(b) * layer[0]));
                float alpha = i % 2 == 0 ? layer[1] : layer[1] * 0.5F;
                Vec3[] p = {mouth, mouth, p1, p2};
                for (int k = 0; k < 8; k++) {
                    int n = k < 4 ? k : 7 - k;
                    buffer.vertex(m, (float) p[n].x, (float) p[n].y, (float) p[n].z)
                            .color(0.45F, 0.85F, 1F, n < 2 ? alpha : alpha * 0.3F).endVertex();
                }
            }
        }
    }

    @Override
    public boolean shouldRender(EmpariahEntity e, Frustum frustum, double x, double y, double z) {
        return e.action() == EmpariahEntity.BREATH || super.shouldRender(e, frustum, x, y, z);
    }

    @Override
    public void render(EmpariahEntity e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light) {
        super.render(e, yaw, partial, pose, buffers, light);
        if (e.action() == EmpariahEntity.BREATH && e.deathTime == 0) breath(e, partial, pose, buffers);
        if (e.deathTime > 0) DeathRays.render(pose, buffers, e.deathTime, partial, 2.2, 0.4F, 0.8F, 1F);
    }
}
