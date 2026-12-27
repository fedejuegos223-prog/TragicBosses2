package com.tragicbosses;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Matrix4f;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** Dibuja el hielo con bloques del juego, así se ve con cualquier pack de texturas. */
public class IceShardRenderer extends EntityRenderer<IceShard> {
    private final BlockRenderDispatcher blocks;

    public IceShardRenderer(EntityRendererProvider.Context ctx) {
        super(ctx);
        this.blocks = ctx.getBlockRenderDispatcher();
    }

    @Override
    public void render(IceShard e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light) {
        float age = e.tickCount + partial;
        pose.pushPose();
        if (e.isFalling()) {
            ring(pose, buffers, 1.35F);
            if (age < 32) {
                // espera arriba (aviso) y después cae
                float height = age < 20 ? 7F : 7F * (32 - age) / 12F;
                pose.translate(0, height, 0);
                stack(pose, buffers, Blocks.BLUE_ICE.defaultBlockState(), 1.0F, true);
            }
        } else {
            float grow = age < 4 ? age / 4F : age > 18 ? Math.max(0F, (24 - age) / 6F) : 1F;
            pose.scale(1F, grow, 1F);
            stack(pose, buffers, Blocks.PACKED_ICE.defaultBlockState(), 0.95F, false);
        }
        pose.popPose();
        super.render(e, yaw, partial, pose, buffers, light);
    }

    // Cuatro bloques cada vez más finos: punta hacia arriba (pico) o hacia abajo (carámbano)
    private void stack(PoseStack pose, MultiBufferSource buffers, BlockState state, float width, boolean down) {
        float y = 0;
        for (int i = 0; i < 4; i++) {
            float w = width * (down ? 0.25F + i * 0.25F : 1F - i * 0.25F);
            pose.pushPose();
            pose.translate(-w / 2, y, -w / 2);
            pose.scale(w, 0.6F, w);
            blocks.renderSingleBlock(state, pose, buffers, 15728880, OverlayTexture.NO_OVERLAY);
            pose.popPose();
            y += 0.6F;
        }
    }

    // Círculo celeste que marca dónde va a caer
    private static void ring(PoseStack pose, MultiBufferSource buffers, float radius) {
        VertexConsumer buffer = buffers.getBuffer(RenderType.lightning());
        Matrix4f m = pose.last().pose();
        for (int i = 0; i < 32; i++) {
            double a = i * Math.PI / 16, b = (i + 1) * Math.PI / 16;
            float in = radius - 0.25F;
            float[][] p = {{(float) Math.cos(a) * in, (float) Math.sin(a) * in}, {(float) Math.cos(a) * radius, (float) Math.sin(a) * radius},
                    {(float) Math.cos(b) * radius, (float) Math.sin(b) * radius}, {(float) Math.cos(b) * in, (float) Math.sin(b) * in}};
            for (int k = 0; k < 8; k++) {
                float[] v = p[k < 4 ? k : 7 - k];
                buffer.vertex(m, v[0], 0.06F, v[1]).color(0.2F, 0.85F, 1F, 0.9F).endVertex();
            }
        }
    }

    @Override public ResourceLocation getTextureLocation(IceShard e) { return InventoryMenu.BLOCK_ATLAS; }
}
