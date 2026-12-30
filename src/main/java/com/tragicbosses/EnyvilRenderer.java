package com.tragicbosses;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class EnyvilRenderer extends MobRenderer<EnyvilEntity, EnyvilModel> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(TragicBosses.ID, "textures/entity/enyvil.png");
    private static final RenderType GLOW =
            RenderType.eyes(new ResourceLocation(TragicBosses.ID, "textures/entity/enyvil_glow.png"));

    public EnyvilRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new EnyvilModel(ctx.bakeLayer(EnyvilModel.LAYER)), 1.8F);
        addLayer(new EyesLayer<EnyvilEntity, EnyvilModel>(this) {
            @Override public RenderType renderType() { return GLOW; }
        });
    }

    @Override public ResourceLocation getTextureLocation(EnyvilEntity e) { return TEXTURE; }

    @Override protected void scale(EnyvilEntity e, PoseStack pose, float partial) {
        pose.scale(1.8F, 1.8F, 1.8F);
        pose.translate(0, -0.25, 0); // flota un poco
    }

    @Override protected void setupRotations(EnyvilEntity e, PoseStack pose, float age, float yaw, float partial) {
        pose.mulPose(Vector3f.YP.rotationDegrees(180.0F - yaw));
    }

    @Override
    public void render(EnyvilEntity e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light) {
        super.render(e, yaw, partial, pose, buffers, light);
        if (e.deathTime > 0) DeathRays.render(pose, buffers, e.deathTime, partial, 2.4, 1F, 0.1F, 0.7F);
    }
}
