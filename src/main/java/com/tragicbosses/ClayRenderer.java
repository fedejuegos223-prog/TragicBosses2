package com.tragicbosses;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class ClayRenderer extends MobRenderer<ClaymationEntity, ClayModel> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(TragicBosses.ID, "textures/entity/claymation.png");
    private static final RenderType GLOW =
            RenderType.eyes(new ResourceLocation(TragicBosses.ID, "textures/entity/claymation_glow.png"));

    public ClayRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new ClayModel(ctx.bakeLayer(ClayModel.LAYER)), 1.2F);
        addLayer(new EyesLayer<ClaymationEntity, ClayModel>(this) {
            @Override public RenderType renderType() { return GLOW; }
        });
    }

    @Override public ResourceLocation getTextureLocation(ClaymationEntity e) { return TEXTURE; }

    @Override protected void setupRotations(ClaymationEntity e, PoseStack pose, float age, float yaw, float partial) {
        pose.mulPose(Vector3f.YP.rotationDegrees(180.0F - yaw));
    }

    // Al hundirse se aplasta hasta quedar como un charco
    @Override protected void scale(ClaymationEntity e, PoseStack pose, float partial) {
        float melt = e.melt(partial);
        if (melt > 0F) pose.scale(1F + melt * 0.5F, 1F - melt * 0.93F, 1F + melt * 0.5F);
    }

    @Override
    public void render(ClaymationEntity e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light) {
        super.render(e, yaw, partial, pose, buffers, light);
        if (e.deathTime > 0) DeathRays.render(pose, buffers, e.deathTime, partial, 1.8, 1F, 0.5F, 0.1F);
    }
}
