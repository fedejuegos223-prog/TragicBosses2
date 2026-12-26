package com.tragicbosses.apis;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EnergySwirlLayer;
import net.minecraft.resources.ResourceLocation;

public class ApisRenderer extends MobRenderer<ApisEntity, ApisModel> {
    private static final ResourceLocation TEXTURE = ApisRegistry.id("textures/entity/apis.png");
    private static final ResourceLocation SHIELD = ApisRegistry.id("textures/entity/apis_shield.png");

    public ApisRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new ApisModel(ctx.bakeLayer(ApisModel.LAYER)), 0.556F);
        ApisModel shieldModel = new ApisModel(ctx.bakeLayer(ApisModel.LAYER));
        addLayer(new EnergySwirlLayer<ApisEntity, ApisModel>(this) {
            @Override
            protected float xOffset(float age) {
                return age * 0.01F;
            }

            @Override
            protected ResourceLocation getTextureLocation() {
                return SHIELD;
            }

            @Override
            protected EntityModel<ApisEntity> model() {
                return shieldModel;
            }
        });
    }

    @Override
    protected void setupRotations(ApisEntity e, com.mojang.blaze3d.vertex.PoseStack pose, float age, float yaw, float partial) {
        pose.mulPose(com.mojang.math.Vector3f.YP.rotationDegrees(180.0F - yaw));
    }

    @Override
    public void render(ApisEntity e, float yaw, float partial, com.mojang.blaze3d.vertex.PoseStack pose,
                       net.minecraft.client.renderer.MultiBufferSource buffers, int light) {
        super.render(e, yaw, partial, pose, buffers, light);
        if (e.deathTime > 0) com.tragicbosses.DeathRays.render(pose, buffers, e.deathTime, partial, 1.8, 1F, 0.8F, 0.15F);
    }

    @Override
    public ResourceLocation getTextureLocation(ApisEntity entity) {
        return TEXTURE;
    }
}
