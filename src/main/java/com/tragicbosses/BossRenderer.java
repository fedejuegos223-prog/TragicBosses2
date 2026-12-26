package com.tragicbosses;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Matrix4f;
import com.mojang.math.Vector3f;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;

public class BossRenderer extends MobRenderer<BossBase, BossModel> {
    private final BossModel apis, clay;

    public BossRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new BossModel(ctx.bakeLayer(BossModel.APIS)), 0.8F);
        apis = model;
        clay = new BossModel(ctx.bakeLayer(BossModel.CLAY));
    }

    private static boolean isClay(BossBase e) { return e instanceof ShifterBase boss && !boss.apisForm(); }

    private static ResourceLocation texture(String name) {
        return new ResourceLocation(TragicBosses.ID, "textures/entity/" + name + ".png");
    }

    @Override public ResourceLocation getTextureLocation(BossBase e) {
        return texture(isClay(e) ? "claymation" : e.isHyper() ? "apiscombat2" : e.action() != 0 ? "apiscombat" : "claymation_apis");
    }

    @Override protected void scale(BossBase e, PoseStack pose, float partial) {
        if (isClay(e)) pose.scale(1.47F, 1.47F, 1.47F);
    }

    @Override protected int getBlockLightLevel(BossBase e, BlockPos pos) { return 15; }

    @Override protected void setupRotations(BossBase e, PoseStack pose, float age, float yaw, float partial) {
        pose.mulPose(Vector3f.YP.rotationDegrees(180.0F - yaw));
    }

    @Override
    public void render(BossBase e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light) {
        model = isClay(e) ? clay : apis;
        super.render(e, yaw, partial, pose, buffers, light);
        if (e.deathTime <= 0) return;
        float progress = Math.min(1F, (e.deathTime + partial) / 160F);
        java.util.Random random = new java.util.Random(432L);
        VertexConsumer buffer = buffers.getBuffer(RenderType.lightning());
        pose.pushPose();
        pose.translate(0, e.getBbHeight() * 0.55, 0);
        Matrix4f m = pose.last().pose();
        for (int i = 0; i < 6 + (int) (progress * 40); i++) {
            Vec3 dir = new Vec3(random.nextDouble() - 0.5, random.nextDouble() - 0.5, random.nextDouble() - 0.5).normalize()
                    .yRot(progress * 3F);
            Vec3 end = dir.scale(1.5 + random.nextDouble() * 6 * progress);
            Vec3 side = dir.cross(new Vec3(0, 1, 0)).normalize().scale(end.length() * 0.09);
            Vec3[] p = {Vec3.ZERO, Vec3.ZERO, end.add(side), end.subtract(side)};
            for (int k = 0; k < 8; k++) {
                Vec3 v = p[k < 4 ? k : 7 - k];
                boolean center = v == Vec3.ZERO;
                buffer.vertex(m, (float) v.x, (float) v.y, (float) v.z)
                        .color(1F, center ? 0.95F : 0.45F, center ? 0.8F : 0.1F, center ? 0.9F : 0F).endVertex();
            }
        }
        pose.popPose();
    }
}
