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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public class OverlordFxRenderer extends EntityRenderer<OverlordFx> {
    private static final ResourceLocation RING = effect("overlord_ring"), ANOMALY = effect("overlord_anomaly"),
            BEAM = effect("overlord_beam"), SWARM = effect("overlord_swarm"), ORB = effect("overlord_orb");

    private static ResourceLocation effect(String name) {
        return new ResourceLocation(TragicBosses.ID, "textures/effect/" + name + ".png");
    }

    public OverlordFxRenderer(EntityRendererProvider.Context ctx) {
        super(ctx);
    }

    private void facing(PoseStack pose, MultiBufferSource buffers, ResourceLocation texture, double x, double y, double z, float size) {
        pose.pushPose();
        pose.translate(x, y, z);
        pose.mulPose(entityRenderDispatcher.cameraOrientation());
        wall(pose, buffers, texture, size);
        pose.popPose();
    }

    @Override
    public void render(OverlordFx e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light) {
        float age = e.tickCount + partial;
        pose.pushPose();
        int mode = e.mode();
        if (mode == OverlordFx.SWARM) {
            for (int i = 0; i < 14; i++) {
                double a = age * (0.15 + i * 0.012) + i * 2.4;
                facing(pose, buffers, SWARM, Math.cos(a) * (0.4 + i % 4 * 0.2), Math.sin(a * 1.3) * 0.6,
                        Math.sin(a) * (0.4 + i % 5 * 0.15), 0.18F);
            }
        } else if (mode == OverlordFx.ANOMALY) {
            float size = Math.min(1F, age / 15F);
            pose.pushPose();
            pose.mulPose(Vector3f.YP.rotationDegrees(age * 9F));
            floor(pose, buffers, ANOMALY, -5F * size, -5F * size, 5F * size, 5F * size, 0.08F);
            pose.popPose();
            pose.translate(0, 1.6, 0);
            pose.mulPose(entityRenderDispatcher.cameraOrientation());
            pose.mulPose(Vector3f.ZP.rotationDegrees(-age * 14F));
            wall(pose, buffers, ANOMALY, 1.6F * size);
        } else if (mode == OverlordFx.HOOK) {
            Entity boss = e.owner(), target = e.target();
            if (boss != null && target != null) {
                Vec3 origin = e.getPosition(partial);
                Vec3 from = boss.getPosition(partial).add(0, 3, 0).subtract(origin);
                Vec3 to = target.getPosition(partial).add(0, 1, 0).subtract(origin);
                to = from.add(to.subtract(from).scale(Math.min(1F, age / 10F)));
                Vec3 side = to.subtract(from).cross(new Vec3(0, 1, 0)).normalize();
                strip(pose, buffers, BEAM, from, to, side.scale(0.25));
                strip(pose, buffers, BEAM, from, to, new Vec3(0, 0.25, 0));
                facing(pose, buffers, ORB, to.x, to.y, to.z, 0.5F);
            }
        } else if (mode == OverlordFx.MORTAR) {
            floor(pose, buffers, RING, -2.5F, -2.5F, 2.5F, 2.5F, 0.07F);
            if (age < 30) facing(pose, buffers, ORB, 0, 10 * Math.max(0F, (30 - age) / 30F) + 0.5, 0, 0.9F);
            else facing(pose, buffers, ORB, 0, 1, 0, 1F + (age - 30) * 0.7F);
        } else {
            float r = 1F + age * 0.6F;
            floor(pose, buffers, RING, -r, -r, r, r, 0.3F);
        }
        pose.popPose();
        super.render(e, yaw, partial, pose, buffers, light);
    }

    private static void strip(PoseStack pose, MultiBufferSource buffers, ResourceLocation texture, Vec3 from, Vec3 to, Vec3 half) {
        VertexConsumer b = buffers.getBuffer(RenderType.entityTranslucentEmissive(texture));
        Matrix4f m = pose.last().pose();
        Matrix3f n = pose.last().normal();
        Vec3[] p = {from.add(half), to.add(half), to.subtract(half), from.subtract(half)};
        float[][] uv = {{0, 0}, {0, 1}, {1, 1}, {1, 0}};
        for (int k = 0; k < 8; k++) {
            int i = k < 4 ? k : 7 - k;
            vertex(b, m, n, (float) p[i].x, (float) p[i].y, (float) p[i].z, uv[i][0], uv[i][1]);
        }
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

    @Override public ResourceLocation getTextureLocation(OverlordFx e) { return RING; }
}
