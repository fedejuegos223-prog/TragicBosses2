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
    public ResourceLocation getTextureLocation(ApisEntity entity) {
        return TEXTURE;
    }
}
