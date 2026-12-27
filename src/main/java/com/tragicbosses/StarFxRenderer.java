package com.tragicbosses;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Matrix4f;
import com.mojang.math.Vector3f;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.InventoryMenu;

public class StarFxRenderer extends EntityRenderer<StarFx> {
    public StarFxRenderer(EntityRendererProvider.Context ctx) {
        super(ctx);
    }

    @Override
    public void render(StarFx e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light) {
        float age = e.tickCount + partial;
        VertexConsumer buffer = buffers.getBuffer(RenderType.lightning());
        if (e.mode() == StarFx.STAR) {
            ring(pose, buffer, 1.6F, 0.06F);
            if (age < 34) {
                float height = age < 20 ? 8F : Math.max(0.5F, 8F * (34 - age) / 14F);
                // estela
                for (int i = 1; i <= 5 && age >= 20; i++) star(pose, buffer, height + i * 0.7F, 0.8F - i * 0.12F, age, 0.6F, 0.3F, 1F);
                star(pose, buffer, height, 1.2F, age, 0.7F, 0.5F, 1F);
            } else {
                ring(pose, buffer, 1.6F * (1F + (age - 34) / 4F), 0.3F);
                star(pose, buffer, 0.6F, 2F, age, 0.5F, 0.8F, 1F);
            }
        } else if (e.mode() == StarFx.FLASH) {
            star(pose, buffer, 1.5F, 0.5F + age * 0.22F, age, 0.65F, 0.25F, 1F);
        } else {
            star(pose, buffer, 0F, 0.35F, age, 0.4F, 1F, 0.2F);
        }
        super.render(e, yaw, partial, pose, buffers, light);
    }

    // Estrella de cuatro puntas mirando siempre a la cámara, con centro blanco
    private void star(PoseStack pose, VertexConsumer buffer, float y, float size, float age, float r, float g, float b) {
        pose.pushPose();
        pose.translate(0, y, 0);
        pose.mulPose(entityRenderDispatcher.cameraOrientation());
        pose.mulPose(Vector3f.ZP.rotationDegrees(age * 6F));
        Matrix4f m = pose.last().pose();
        float thin = size * 0.18F;
        quad(buffer, m, new float[][]{{0, size}, {thin, 0}, {0, -size}, {-thin, 0}}, r, g, b, 1F);
        quad(buffer, m, new float[][]{{size, 0}, {0, -thin}, {-size, 0}, {0, thin}}, r, g, b, 1F);
        float c = size * 0.25F;
        quad(buffer, m, new float[][]{{0, c}, {c, 0}, {0, -c}, {-c, 0}}, 1F, 1F, 1F, 1F);
        pose.popPose();
    }

    private static void quad(VertexConsumer buffer, Matrix4f m, float[][] p, float r, float g, float b, float alpha) {
        for (int k = 0; k < 8; k++) {
            float[] v = p[k < 4 ? k : 7 - k];
            buffer.vertex(m, v[0], v[1], 0F).color(r, g, b, alpha).endVertex();
        }
    }

    private static void ring(PoseStack pose, VertexConsumer buffer, float radius, float y) {
        Matrix4f m = pose.last().pose();
        for (int i = 0; i < 32; i++) {
            double a = i * Math.PI / 16, c = (i + 1) * Math.PI / 16;
            float in = radius - 0.22F;
            float[][] p = {{(float) Math.cos(a) * in, (float) Math.sin(a) * in}, {(float) Math.cos(a) * radius, (float) Math.sin(a) * radius},
                    {(float) Math.cos(c) * radius, (float) Math.sin(c) * radius}, {(float) Math.cos(c) * in, (float) Math.sin(c) * in}};
            for (int k = 0; k < 8; k++) {
                float[] v = p[k < 4 ? k : 7 - k];
                buffer.vertex(m, v[0], y, v[1]).color(0.65F, 0.3F, 1F, 0.95F).endVertex();
            }
        }
    }

    @Override public ResourceLocation getTextureLocation(StarFx e) { return InventoryMenu.BLOCK_ATLAS; }
}
