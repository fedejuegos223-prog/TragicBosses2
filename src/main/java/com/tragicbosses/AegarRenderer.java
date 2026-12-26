package com.tragicbosses;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Matrix4f;
import com.mojang.math.Vector3f;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;

public class AegarRenderer extends MobRenderer<AegarEntity, AegarModel> {
    private static final ResourceLocation NORMAL = new ResourceLocation(TragicBosses.ID, "textures/entity/aegar.png");
    private static final ResourceLocation DAMAGED = new ResourceLocation(TragicBosses.ID, "textures/entity/aegar_damaged.png");

    public AegarRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new AegarModel(ctx.bakeLayer(AegarModel.LAYER)), 1.07F);
        addLayer(new RenderLayer<>(this) {
            @Override
            public void render(PoseStack pose, MultiBufferSource buffers, int light, AegarEntity e, float swing, float amount,
                               float partial, float age, float yaw, float pitch) {
                if (e.isCrystalBroken() || e.isInvisible()) return;
                float glow = 0.45F + 0.25F * (float) Math.sin(age * 0.2F);
                getParentModel().renderCrystal(pose, buffers.getBuffer(RenderType.eyes(getTextureLocation(e))), glow);
            }
        });
    }

    @Override
    public boolean shouldRender(AegarEntity e, Frustum frustum, double x, double y, double z) {
        return e.beamTicks() > 0 || e.deathTime > 0 || super.shouldRender(e, frustum, x, y, z);
    }

    @Override
    public void render(AegarEntity e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light) {
        super.render(e, yaw, partial, pose, buffers, light);
        if (e.deathTime > 0) deathRays(e, partial, pose, buffers);
        Entity target = e.beamTarget();
        if (e.beamTicks() <= 0 || target == null) return;
        float body = Mth.rotLerp(partial, e.yBodyRotO, e.yBodyRot) * ((float) Math.PI / 180F);
        Vec3 from = new Vec3(Math.cos(body) * 1.2 - Math.sin(body), 2.7, Math.sin(body) * 1.2 + Math.cos(body));
        Vec3 to = target.getPosition(partial).add(0, target.getBbHeight() * 0.5, 0).subtract(e.getPosition(partial));
        Vec3 dir = to.subtract(from).normalize();
        Vec3 side = dir.cross(Math.abs(dir.y) > 0.95 ? new Vec3(1, 0, 0) : new Vec3(0, 1, 0)).normalize();
        Vec3 up = dir.cross(side).normalize();
        VertexConsumer buffer = buffers.getBuffer(RenderType.lightning());
        Matrix4f matrix = pose.last().pose();
        boolean hyper = e.isHyper();
        for (Vec3 axis : new Vec3[]{side, up}) {
            quad(buffer, matrix, from, to, axis.scale(0.28), hyper ? 1F : 0.1F, hyper ? 0.1F : 0.9F, hyper ? 0.1F : 1F, 0.6F);
            quad(buffer, matrix, from, to, axis.scale(0.1), 1F, 1F, 1F, 1F);
        }
    }

    @Override
    protected void setupRotations(AegarEntity e, PoseStack pose, float age, float yaw, float partial) {
        pose.mulPose(Vector3f.YP.rotationDegrees(180.0F - yaw));
    }

    private void deathRays(AegarEntity e, float partial, PoseStack pose, MultiBufferSource buffers) {
        float progress = Math.min(1F, (e.deathTime + partial) / 160F);
        java.util.Random random = new java.util.Random(432L);
        VertexConsumer buffer = buffers.getBuffer(RenderType.lightning());
        pose.pushPose();
        pose.translate(0, 2.8, 0);
        Matrix4f m = pose.last().pose();
        int rays = 6 + (int) (progress * 40);
        for (int i = 0; i < rays; i++) {
            Vec3 dir = new Vec3(random.nextDouble() - 0.5, random.nextDouble() - 0.5, random.nextDouble() - 0.5).normalize()
                    .yRot(progress * 3F);
            Vec3 end = dir.scale(1.5 + random.nextDouble() * 6 * progress);
            Vec3 side = dir.cross(new Vec3(0, 1, 0)).normalize().scale(end.length() * 0.09);
            Vec3[] p = {Vec3.ZERO, Vec3.ZERO, end.add(side), end.subtract(side)};
            for (int k = 0; k < 8; k++) {
                Vec3 v = p[k < 4 ? k : 7 - k];
                boolean center = v == Vec3.ZERO;
                buffer.vertex(m, (float) v.x, (float) v.y, (float) v.z)
                        .color(center ? 0.9F : 0.3F, 1F, center ? 0.95F : 0.6F, center ? 0.9F : 0F).endVertex();
            }
        }
        pose.popPose();
    }

    private static void quad(VertexConsumer buffer, Matrix4f m, Vec3 a, Vec3 b, Vec3 w, float r, float g, float bl, float alpha) {
        Vec3[] corners = {a.add(w), b.add(w), b.subtract(w), a.subtract(w)};
        for (int i = 0; i < 8; i++) {
            Vec3 p = corners[i < 4 ? i : 7 - i];
            buffer.vertex(m, (float) p.x, (float) p.y, (float) p.z).color(r, g, bl, alpha).endVertex();
        }
    }

    @Override public ResourceLocation getTextureLocation(AegarEntity e) { return e.isHyper() ? DAMAGED : NORMAL; }
    @Override protected void scale(AegarEntity e, PoseStack pose, float partial) { pose.scale(2.21F, 2.21F, 2.21F); }
    @Override protected int getBlockLightLevel(AegarEntity e, BlockPos pos) { return 15; }
}
