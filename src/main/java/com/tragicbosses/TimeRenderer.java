package com.tragicbosses;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class TimeRenderer extends MobRenderer<TimeEntity, TimeModel> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(TragicBosses.ID, "textures/entity/time_controller.png");
    private static final RenderType GLOW =
            RenderType.eyes(new ResourceLocation(TragicBosses.ID, "textures/entity/time_controller_glow.png"));

    public TimeRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new TimeModel(ctx.bakeLayer(TimeModel.LAYER)), 1.1F);
        addLayer(new EyesLayer<TimeEntity, TimeModel>(this) {
            @Override public RenderType renderType() { return GLOW; }
            @Override
            public void render(PoseStack pose, MultiBufferSource buffers, int light, TimeEntity e, float swing, float amount,
                               float partial, float age, float yaw, float pitch) {
                if (!e.isInvisible()) super.render(pose, buffers, light, e, swing, amount, partial, age, yaw, pitch);
            }
        });
    }

    @Override public ResourceLocation getTextureLocation(TimeEntity e) { return TEXTURE; }

    @Override protected void setupRotations(TimeEntity e, PoseStack pose, float age, float yaw, float partial) {
        pose.mulPose(Vector3f.YP.rotationDegrees(180.0F - yaw));
    }

    @Override
    public void render(TimeEntity e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light) {
        super.render(e, yaw, partial, pose, buffers, light);
        if (e.deathTime > 0) DeathRays.render(pose, buffers, e.deathTime, partial, 2.2, 0.5F, 1F, 0.1F);
    }
}
