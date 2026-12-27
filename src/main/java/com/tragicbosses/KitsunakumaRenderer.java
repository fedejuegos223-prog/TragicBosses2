package com.tragicbosses;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

public class KitsunakumaRenderer extends MobRenderer<KitsunakumaEntity, KitsunakumaModel> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(TragicBosses.ID, "textures/entity/kitsunakuma.png");
    private static final RenderType GLOW =
            RenderType.eyes(new ResourceLocation(TragicBosses.ID, "textures/entity/kitsunakuma_glow.png"));

    public KitsunakumaRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new KitsunakumaModel(ctx.bakeLayer(KitsunakumaModel.LAYER)), 0.9F);
        addLayer(new EyesLayer<KitsunakumaEntity, KitsunakumaModel>(this) {
            @Override public RenderType renderType() { return GLOW; }
        });
    }

    @Override public ResourceLocation getTextureLocation(KitsunakumaEntity e) { return TEXTURE; }

    @Override protected void scale(KitsunakumaEntity e, PoseStack pose, float partial) {
        pose.scale(1.75F, 1.75F, 1.75F);
    }

    @Override protected void setupRotations(KitsunakumaEntity e, PoseStack pose, float age, float yaw, float partial) {
        float spin = e.action() == KitsunakumaEntity.WHIP ? (20 - e.actionTicks() + partial) * 18F : 0F;
        pose.mulPose(Vector3f.YP.rotationDegrees(180.0F - yaw + spin));
    }

    @Override
    public void render(KitsunakumaEntity e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light) {
        super.render(e, yaw, partial, pose, buffers, light);
        if (e.action() == KitsunakumaEntity.MIRAGE) {
            // Dos copias translúcidas como espejismo
            for (int i = 1; i <= 2; i++) {
                pose.pushPose();
                pose.translate(-(e.getX() - e.xo) * i * 2.5, 0, -(e.getZ() - e.zo) * i * 2.5);
                pose.mulPose(Vector3f.YP.rotationDegrees(180.0F - e.yBodyRot));
                pose.scale(-1.75F, -1.75F, 1.75F);
                pose.translate(0, -1.501, 0);
                model.renderToBuffer(pose, buffers.getBuffer(RenderType.entityTranslucent(TEXTURE)), light,
                        OverlayTexture.NO_OVERLAY, 1F, 0.7F, 0.5F, 0.45F / i);
                pose.popPose();
            }
        }
        if (e.deathTime > 0) DeathRays.render(pose, buffers, e.deathTime, partial, 1.5, 1F, 0.3F, 0.08F);
    }
}
