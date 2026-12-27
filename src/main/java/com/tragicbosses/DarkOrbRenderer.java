package com.tragicbosses;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class DarkOrbRenderer extends EntityRenderer<DarkOrb> {
    public DarkOrbRenderer(EntityRendererProvider.Context ctx) {
        super(ctx);
    }

    @Override
    public void render(DarkOrb e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light) {
        float spin = (e.tickCount + partial) * 14F;
        cube(Blocks.BLACK_CONCRETE.defaultBlockState(), 0.55F, spin, pose, buffers);
        cube(Blocks.PURPLE_STAINED_GLASS.defaultBlockState(), 0.85F, -spin, pose, buffers);
    }

    private void cube(BlockState state, float size, float spin, PoseStack pose, MultiBufferSource buffers) {
        pose.pushPose();
        pose.translate(0, 0.35, 0);
        pose.mulPose(Vector3f.YP.rotationDegrees(spin));
        pose.mulPose(Vector3f.XP.rotationDegrees(spin * 0.7F));
        pose.scale(size, size, size);
        pose.translate(-0.5, -0.5, -0.5);
        Minecraft.getInstance().getBlockRenderer().renderSingleBlock(state, pose, buffers, 0xF000F0, OverlayTexture.NO_OVERLAY);
        pose.popPose();
    }

    @Override
    public ResourceLocation getTextureLocation(DarkOrb e) {
        return TextureAtlas.LOCATION_BLOCKS;
    }
}
