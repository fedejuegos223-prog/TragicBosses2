package com.tragicbosses;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Matrix4f;
import com.mojang.math.Vector3f;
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

public class SkultarFxRenderer extends EntityRenderer<SkultarFx> {
    private final BlockRenderDispatcher blocks;

    public SkultarFxRenderer(EntityRendererProvider.Context ctx) {
        super(ctx);
        this.blocks = ctx.getBlockRenderDispatcher();
    }

    @Override
    public void render(SkultarFx e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light) {
        float age = e.tickCount + partial;
        pose.pushPose();
        if (e.mode() == SkultarFx.SCYTHE) {
            pose.mulPose(Vector3f.YP.rotationDegrees(age * 40F));
            BlockState bone = Blocks.BONE_BLOCK.defaultBlockState(), blade = Blocks.IRON_BLOCK.defaultBlockState();
            box(pose, buffers, bone, -1.5F, 0F, -0.12F, 3F, 0.22F, 0.24F);
            // una sola hoja larga que se curva y termina en punta
            pose.translate(1.4F, 0F, 0F);
            pose.mulPose(Vector3f.YP.rotationDegrees(-15F));
            box(pose, buffers, blade, -0.2F, 0F, 0F, 0.4F, 0.14F, 1.1F);
            pose.translate(0F, 0F, 1.05F);
            pose.mulPose(Vector3f.YP.rotationDegrees(-30F));
            box(pose, buffers, blade, -0.14F, 0.01F, 0F, 0.28F, 0.12F, 0.7F);
        } else if (e.mode() == SkultarFx.SLASH) {
            // media luna roja delante de la parca
            float base = (e.getYRot() + 90F) * ((float) Math.PI / 180F);
            float sweep = Math.min(1F, age / 7F);
            arc(pose, buffers, base - 1.5F, base - 1.5F + 3F * sweep, 3F, 5F, 0F, 1F, 0.08F, 0.08F);
            arc(pose, buffers, base - 1.5F, base - 1.5F + 3F * sweep, 4.2F, 4.6F, 0.03F, 1F, 0.8F, 0.8F);
        } else if (e.mode() == SkultarFx.DOOM) {
            float left = Math.max(0F, 1F - age / 60F);
            arc(pose, buffers, 0F, (float) Math.PI * 2, 0.6F + 2F * left, 0.85F + 2F * left, 0.08F, 1F, 0.05F, 0.05F);
            // calavera sobre la cabeza
            pose.translate(0, 2.8, 0);
            pose.mulPose(Vector3f.YP.rotationDegrees(age * 6F));
            box(pose, buffers, Blocks.BONE_BLOCK.defaultBlockState(), -0.35F, 0.2F, -0.3F, 0.7F, 0.55F, 0.6F);
            box(pose, buffers, Blocks.BONE_BLOCK.defaultBlockState(), -0.22F, 0F, -0.22F, 0.44F, 0.2F, 0.44F);
            box(pose, buffers, Blocks.REDSTONE_BLOCK.defaultBlockState(), -0.26F, 0.38F, 0.27F, 0.18F, 0.16F, 0.08F);
            box(pose, buffers, Blocks.REDSTONE_BLOCK.defaultBlockState(), 0.08F, 0.38F, 0.27F, 0.18F, 0.16F, 0.08F);
        } else {
            float up = Math.min(1F, age / 8F);
            for (int i = 0; i < 6; i++) {
                double a = i * Math.PI / 3;
                box(pose, buffers, Blocks.BONE_BLOCK.defaultBlockState(), (float) Math.cos(a) * 0.8F - 0.12F, -1.4F + 1.4F * up,
                        (float) Math.sin(a) * 0.8F - 0.12F, 0.24F, 1.1F, 0.24F);
            }
        }
        pose.popPose();
        super.render(e, yaw, partial, pose, buffers, light);
    }

    private void box(PoseStack pose, MultiBufferSource buffers, BlockState state, float x, float y, float z, float w, float h, float d) {
        pose.pushPose();
        pose.translate(x, y, z);
        pose.scale(w, h, d);
        blocks.renderSingleBlock(state, pose, buffers, 15728880, OverlayTexture.NO_OVERLAY);
        pose.popPose();
    }

    private static void arc(PoseStack pose, MultiBufferSource buffers, float from, float to, float in, float out, float y,
                            float r, float g, float b) {
        VertexConsumer buffer = buffers.getBuffer(RenderType.lightning());
        Matrix4f m = pose.last().pose();
        for (int i = 0; i < 24; i++) {
            float a = from + (to - from) * i / 24F, c = from + (to - from) * (i + 1) / 24F;
            float[][] p = {{(float) Math.cos(a) * in, (float) Math.sin(a) * in}, {(float) Math.cos(a) * out, (float) Math.sin(a) * out},
                    {(float) Math.cos(c) * out, (float) Math.sin(c) * out}, {(float) Math.cos(c) * in, (float) Math.sin(c) * in}};
            for (int k = 0; k < 8; k++) {
                float[] v = p[k < 4 ? k : 7 - k];
                buffer.vertex(m, v[0], y, v[1]).color(r, g, b, 0.9F).endVertex();
            }
        }
    }

    @Override public ResourceLocation getTextureLocation(SkultarFx e) { return InventoryMenu.BLOCK_ATLAS; }
}
