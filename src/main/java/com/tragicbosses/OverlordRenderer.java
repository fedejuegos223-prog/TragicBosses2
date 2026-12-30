package com.tragicbosses;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;

public class OverlordRenderer extends MobRenderer<OverlordEntity, OverlordModel> {
    private final OverlordModel[] forms;
    private static final String[] TEXTURES = {"overlord_cocoon", "overlord_combat", "overlord_core", "overlord_core_damaged"};

    public OverlordRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new OverlordModel(ctx.bakeLayer(OverlordModel.COCOON)), 1.6F);
        forms = new OverlordModel[]{model, new OverlordModel(ctx.bakeLayer(OverlordModel.COMBAT)),
                new OverlordModel(ctx.bakeLayer(OverlordModel.CORE))};
    }

    @Override public ResourceLocation getTextureLocation(OverlordEntity e) {
        int i = e.phase() == 2 && e.getHealth() < e.getMaxHealth() / 2 ? 3 : e.phase();
        return new ResourceLocation(TragicBosses.ID, "textures/entity/" + TEXTURES[i] + ".png");
    }

    @Override protected void scale(OverlordEntity e, PoseStack pose, float partial) {
        float s = e.phase() == 0 ? 3.25F : 2.25F;
        pose.scale(s, s, s);
    }

    @Override protected int getBlockLightLevel(OverlordEntity e, BlockPos pos) { return 15; }

    @Override protected void setupRotations(OverlordEntity e, PoseStack pose, float age, float yaw, float partial) {
        pose.mulPose(Vector3f.YP.rotationDegrees(180.0F - yaw));
    }

    @Override
    public void render(OverlordEntity e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light) {
        model = forms[e.phase()];
        super.render(e, yaw, partial, pose, buffers, light);
        if (e.deathTime > 0) DeathRays.render(pose, buffers, e.deathTime, partial, 3.0, 0.1F, 0.8F, 1F);
    }
}
