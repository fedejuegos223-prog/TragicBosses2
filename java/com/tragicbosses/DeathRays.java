package com.tragicbosses;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Matrix4f;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.phys.Vec3;

/** Rayos de la muerte (misma animación que Aegar), con el color de cada jefe. */
public final class DeathRays {
    public static void render(PoseStack pose, MultiBufferSource buffers, int deathTime, float partial,
                              double height, float r, float g, float b) {
        float progress = Math.min(1F, (deathTime + partial) / 160F);
        java.util.Random random = new java.util.Random(432L);
        VertexConsumer buffer = buffers.getBuffer(RenderType.lightning());
        pose.pushPose();
        pose.translate(0, height, 0);
        Matrix4f m = pose.last().pose();
        for (int i = 0; i < 6 + (int) (progress * 40); i++) {
            Vec3 dir = new Vec3(random.nextDouble() - 0.5, random.nextDouble() - 0.5, random.nextDouble() - 0.5)
                    .normalize().yRot(progress * 3F);
            Vec3 end = dir.scale(1.5 + random.nextDouble() * 6 * progress);
            Vec3 side = dir.cross(new Vec3(0, 1, 0)).normalize().scale(end.length() * 0.09);
            Vec3[] p = {Vec3.ZERO, Vec3.ZERO, end.add(side), end.subtract(side)};
            for (int k = 0; k < 8; k++) {
                Vec3 v = p[k < 4 ? k : 7 - k];
                boolean center = v == Vec3.ZERO;
                buffer.vertex(m, (float) v.x, (float) v.y, (float) v.z)
                        .color(center ? (r + 1F) / 2F : r, center ? (g + 1F) / 2F : g,
                                center ? (b + 1F) / 2F : b, center ? 0.9F : 0F).endVertex();
            }
        }
        pose.popPose();
    }
}
