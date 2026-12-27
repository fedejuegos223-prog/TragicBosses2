package com.tragicbosses;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class PolarisRenderer extends MobRenderer<PolarisEntity, PolarisModel> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(TragicBosses.ID, "textures/entity/polaris.png");
    private static final RenderType GLOW =
            RenderType.eyes(new ResourceLocation(TragicBosses.ID, "textures/entity/polaris_glow.png"));

    public PolarisRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new PolarisModel(ctx.bakeLayer(PolarisModel.LAYER)), 0.6F);
        addLayer(new EyesLayer<PolarisEntity, PolarisModel>(this) {
            @Override public RenderType renderType() { return GLOW; }
            @Override
            public void render(PoseStack pose, MultiBufferSource buffers, int light, PolarisEntity e, float swing, float amount,
                               float partial, float age, float yaw, float pitch) {
                if (!e.isInvisible()) super.render(pose, buffers, light, e, swing, amount, partial, age, yaw, pitch);
            }
        });
    }

    @Override public ResourceLocation getTextureLocation(PolarisEntity e) { return TEXTURE; }

    @Override protected void setupRotations(PolarisEntity e, PoseStack pose, float age, float yaw, float partial) {
        pose.mulPose(Vector3f.YP.rotationDegrees(180.0F - yaw));
    }

    @Override
    public void render(PolarisEntity e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light) {
        super.render(e, yaw, partial, pose, buffers, light);
        if (e.deathTime > 0) DeathRays.render(pose, buffers, e.deathTime, partial, 1.8, 0.65F, 0.25F, 1F);
    }
}
