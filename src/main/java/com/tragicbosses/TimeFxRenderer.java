package com.tragicbosses;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Matrix3f;
import com.mojang.math.Matrix4f;
import com.mojang.math.Vector3f;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

public class TimeFxRenderer extends EntityRenderer<TimeFx> {
    private static final ResourceLocation CLOCK = new ResourceLocation(TragicBosses.ID, "textures/effect/time_clock.png");
    private static final ResourceLocation HAND = new ResourceLocation(TragicBosses.ID, "textures/effect/time_hand.png");
    private static final ResourceLocation GLASS = new ResourceLocation(TragicBosses.ID, "textures/effect/time_hourglass.png");

    public TimeFxRenderer(EntityRendererProvider.Context ctx) {
        super(ctx);
    }

    @Override
    public void render(TimeFx e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light) {
        float age = e.tickCount + partial;
        pose.pushPose();
        if (e.mode() == TimeFx.STOP) {
            // El reloj se cierra mientras avisa y queda quieto al detener el tiempo
            float r = age < 30 ? 4F - age * 0.08F : 1.6F;
            pose.mulPose(Vector3f.YP.rotationDegrees(Math.min(age, 30F) * 12F));
            floor(pose, buffers, CLOCK, -r, -r, r, r, 0.1F);
            floor(pose, buffers, CLOCK, -r * 0.7F, -r * 0.7F, r * 0.7F, r * 0.7F, 2.3F);
        } else if (e.mode() == TimeFx.HANDS) {
            floor(pose, buffers, CLOCK, -8F, -8F, 8F, 8F, 0.05F);
            hand(pose, buffers, TimeFx.angle(age), 8F, 0.45F);
            hand(pose, buffers, TimeFx.angle(age) * 0.5F + (float) Math.PI, 5F, 0.35F);
        } else if (e.mode() == TimeFx.MARK) {
            pose.mulPose(Vector3f.YP.rotationDegrees(-age * 14F));
            floor(pose, buffers, CLOCK, -1.6F, -1.6F, 1.6F, 1.6F, 0.08F);
        } else {
            float size = 3.5F;
            if (age < 40) {
                floor(pose, buffers, CLOCK, -size, -size, size, size, 0.05F);
                pose.translate(0, 1.8, 0);
                pose.mulPose(entityRenderDispatcher.cameraOrientation());
                // late cada vez más rápido antes de estallar
                float beat = 1F + 0.15F * (float) Math.sin(age * age * 0.03F);
                wall(pose, buffers, GLASS, 1.1F * beat);
            } else {
                float grow = 1F + (age - 40) * 0.06F;
                floor(pose, buffers, CLOCK, -size * grow, -size * grow, size * grow, size * grow, 0.4F);
            }
        }
        pose.popPose();
        super.render(e, yaw, partial, pose, buffers, light);
    }

    private void hand(PoseStack pose, MultiBufferSource buffers, float angle, float length, float width) {
        pose.pushPose();
        pose.mulPose(Vector3f.YP.rotation(-angle));
        floor(pose, buffers, HAND, 0F, -width, length, width, 0.3F);
        pose.popPose();
    }

    private static void floor(PoseStack pose, MultiBufferSource buffers, ResourceLocation texture,
                              float x0, float z0, float x1, float z1, float y) {
        VertexConsumer b = buffers.getBuffer(RenderType.entityTranslucentEmissive(texture));
        Matrix4f m = pose.last().pose();
        Matrix3f n = pose.last().normal();
        float[][] p = {{x0, z0, 0, 0}, {x0, z1, 0, 1}, {x1, z1, 1, 1}, {x1, z0, 1, 0}};
        for (int k = 0; k < 8; k++) {
            float[] v = p[k < 4 ? k : 7 - k];
            vertex(b, m, n, v[0], y, v[1], v[2], v[3]);
        }
    }

    private static void wall(PoseStack pose, MultiBufferSource buffers, ResourceLocation texture, float s) {
        VertexConsumer b = buffers.getBuffer(RenderType.entityTranslucentEmissive(texture));
        Matrix4f m = pose.last().pose();
        Matrix3f n = pose.last().normal();
        float[][] p = {{-s, s, 0, 0}, {-s, -s, 0, 1}, {s, -s, 1, 1}, {s, s, 1, 0}};
        for (int k = 0; k < 8; k++) {
            float[] v = p[k < 4 ? k : 7 - k];
            vertex(b, m, n, v[0], v[1], 0F, v[2], v[3]);
        }
    }

    private static void vertex(VertexConsumer b, Matrix4f m, Matrix3f n, float x, float y, float z, float u, float v) {
        b.vertex(m, x, y, z).color(255, 255, 255, 255).uv(u, v).overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(15728880).normal(n, 0F, 1F, 0F).endVertex();
    }

    @Override public ResourceLocation getTextureLocation(TimeFx e) { return CLOCK; }
}
