package com.tragicbosses;

import com.mojang.blaze3d.vertex.PoseStack;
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

    @Override
    public void render(EmpariahEntity e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light) {
        super.render(e, yaw, partial, pose, buffers, light);
        if (e.deathTime > 0) DeathRays.render(pose, buffers, e.deathTime, partial, 2.2, 0.4F, 0.8F, 1F);
    }
}
