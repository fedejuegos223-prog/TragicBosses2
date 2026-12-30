package com.tragicbosses;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Vector3f;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public class EnyvilFxRenderer extends EntityRenderer<EnyvilFx> {
    private static final ResourceLocation BOLT = texture("bolt"), BEAM = texture("beam"),
            CIRCLE = texture("circle"), EYE = texture("eye"), CRYSTAL = texture("crystal");

    private static ResourceLocation texture(String name) {
        return new ResourceLocation(TragicBosses.ID, "textures/effect/enyvil_" + name + ".png");
    }

    public EnyvilFxRenderer(EntityRendererProvider.Context ctx) {
        super(ctx);
    }

    @Override
    public void render(EnyvilFx e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light) {
        float age = e.tickCount + partial;
        pose.pushPose();
        if (e.mode() == EnyvilFx.BOLT) {
            floor(pose, buffers, CIRCLE, 2F, age * 6F);
            if (age >= 24) {
                // Dos planos cruzados de 12 bloques de alto
                for (int i = 0; i < 2; i++) {
                    pose.pushPose();
                    pose.mulPose(Vector3f.YP.rotationDegrees(i * 90F + 45F));
                    quad(pose, buffers, BOLT, new Vec3(-1.2, 12, 0), new Vec3(-1.2, 0, 0),
                            new Vec3(1.2, 0, 0), new Vec3(1.2, 12, 0), 0F, 1F);
                    pose.popPose();
                }
            }
        } else if (e.mode() == EnyvilFx.BEAM) {
            Entity target = e.victim();
            if (target != null) {
                Vec3 from = new Vec3(0, 2.2, 0);
                Vec3 to = target.getPosition(partial).add(0, 1, 0).subtract(e.getPosition(partial));
                Vec3 way = to.subtract(from);
                Vec3 side = way.cross(new Vec3(0, 1, 0)).normalize().scale(0.45);
                Vec3 up = side.cross(way).normalize().scale(0.45);
                float v = (float) way.length() / 2F, scroll = -(age * 0.08F) % 1F;
                quad(pose, buffers, BEAM, from.add(side), to.add(side), to.subtract(side), from.subtract(side), scroll, scroll + v);
                quad(pose, buffers, BEAM, from.add(up), to.add(up), to.subtract(up), from.subtract(up), scroll, scroll + v);
            }
        } else if (e.mode() == EnyvilFx.FEAR) {
            floor(pose, buffers, CIRCLE, 1.6F, -age * 8F);
            pose.translate(0, 3.2, 0);
            pose.mulPose(entityRenderDispatcher.cameraOrientation());
            float open = Math.min(1F, age / 30F);
            quad(pose, buffers, EYE, new Vec3(-1.3, 1.3 * open, 0), new Vec3(-1.3, -1.3 * open, 0),
                    new Vec3(1.3, -1.3 * open, 0), new Vec3(1.3, 1.3 * open, 0), 0F, 1F);
        } else {
            for (int i = 0; i < e.count(); i++) {
                double a = age * 0.07 + i * Math.PI * 2 / 3;
                pose.pushPose();
                pose.translate(Math.cos(a) * 3, 2.2 + Math.sin(a * 2) * 0.3, Math.sin(a) * 3);
                pose.mulPose(entityRenderDispatcher.cameraOrientation());
                quad(pose, buffers, CRYSTAL, new Vec3(-0.6, 0.6, 0), new Vec3(-0.6, -0.6, 0),
                        new Vec3(0.6, -0.6, 0), new Vec3(0.6, 0.6, 0), 0F, 1F);
                pose.popPose();
            }
        }
        pose.popPose();
        super.render(e, yaw, partial, pose, buffers, light);
    }

    private static void floor(PoseStack pose, MultiBufferSource buffers, ResourceLocation texture, float s, float spin) {
        pose.pushPose();
        pose.mulPose(Vector3f.YP.rotationDegrees(spin));
        quad(pose, buffers, texture, new Vec3(-s, 0.08, -s), new Vec3(-s, 0.08, s),
                new Vec3(s, 0.08, s), new Vec3(s, 0.08, -s), 0F, 1F);
        pose.popPose();
    }

    // Esquinas en orden: (0,v0) (0,v1) (1,v1) (1,v0)
    private static void quad(PoseStack pose, MultiBufferSource buffers, ResourceLocation texture,
                             Vec3 a, Vec3 b, Vec3 c, Vec3 d, float v0, float v1) {
        VertexConsumer buffer = buffers.getBuffer(RenderType.entityTranslucentEmissive(texture));
        Vec3[] p = {a, b, c, d};
        float[][] uv = {{0, v0}, {0, v1}, {1, v1}, {1, v0}};
        for (int k = 0; k < 8; k++) {
            int i = k < 4 ? k : 7 - k;
            buffer.vertex(pose.last().pose(), (float) p[i].x, (float) p[i].y, (float) p[i].z)
                    .color(255, 255, 255, 255).uv(uv[i][0], uv[i][1]).overlayCoords(OverlayTexture.NO_OVERLAY)
                    .uv2(15728880).normal(pose.last().normal(), 0F, 1F, 0F).endVertex();
        }
    }

    @Override public ResourceLocation getTextureLocation(EnyvilFx e) { return BOLT; }
}
