package com.tragicbosses;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class AegarModel extends EntityModel<AegarEntity> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(new ResourceLocation(TragicBosses.ID, "aegar"), "main");
    private final ModelPart root, head, body, rightShoulder, leftShoulder, leftJoint;
    private final ModelPart[] bars = new ModelPart[7];

    public AegarModel(ModelPart root) {
        this.root = root;
        head = root.getChild("head");
        body = root.getChild("body");
        rightShoulder = root.getChild("right_shoulder");
        leftShoulder = root.getChild("left_shoulder");
        leftJoint = leftShoulder.getChild("joint");
        for (int i = 0; i < 7; i++) bars[i] = root.getChild("bar" + i);
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(8, 0).addBox(-2F, -4F, -2F, 4, 4, 4), PartPose.offset(0F, -6F, 0F));
        PartDefinition headTop = head.addOrReplaceChild("top", CubeListBuilder.create().texOffs(26, 0).addBox(-1F, -5F, -1F, 2, 1, 2), PartPose.offset(0F, 0F, 0F));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 14).addBox(-3F, -3F, -3F, 6, 6, 6), PartPose.offset(0F, -2F, 0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create().texOffs(24, 8).addBox(-1.5F, 4F, -1.5F, 3, 4, 3), PartPose.offset(0F, 0F, 0F));
        PartDefinition low = body.addOrReplaceChild("low", CubeListBuilder.create().texOffs(26, 16).addBox(-1F, 8F, -1F, 2, 3, 2), PartPose.offset(0F, 0F, 0F));
        PartDefinition bar0 = root.addOrReplaceChild("bar0", CubeListBuilder.create().texOffs(0, 0).addBox(0F, -3F, -7F, 1, 5, 1), PartPose.offset(0F, -2F, 0F));
        PartDefinition bar1 = root.addOrReplaceChild("bar1", CubeListBuilder.create().texOffs(0, 0).addBox(-4F, -1F, -5F, 1, 5, 1), PartPose.offset(0F, -2F, 0F));
        PartDefinition bar2 = root.addOrReplaceChild("bar2", CubeListBuilder.create().texOffs(0, 0).addBox(3F, -3F, -5F, 1, 4, 1), PartPose.offset(0F, -2F, 0F));
        PartDefinition bar3 = root.addOrReplaceChild("bar3", CubeListBuilder.create().texOffs(0, 0).addBox(-6F, -2F, 0F, 1, 4, 1), PartPose.offset(0F, -3F, 0F));
        PartDefinition bar4 = root.addOrReplaceChild("bar4", CubeListBuilder.create().texOffs(0, 0).addBox(5F, -2F, 0F, 1, 5, 1), PartPose.offset(0F, -2F, 0F));
        PartDefinition bar5 = root.addOrReplaceChild("bar5", CubeListBuilder.create().texOffs(0, 0).addBox(-2F, -2F, 5F, 1, 4, 1), PartPose.offset(0F, -2F, 0F));
        PartDefinition bar6 = root.addOrReplaceChild("bar6", CubeListBuilder.create().texOffs(0, 0).addBox(4F, -4F, 6F, 1, 4, 1), PartPose.offset(0F, -2F, 0F));
        PartDefinition rs = root.addOrReplaceChild("right_shoulder", CubeListBuilder.create().texOffs(36, 0).addBox(-3F, -2F, -2F, 4, 6, 4), PartPose.offset(-8F, -4F, 0F));
        PartDefinition rj = rs.addOrReplaceChild("joint", CubeListBuilder.create().texOffs(54, 0).addBox(-2.5F, 5F, -1F, 2, 2, 2), PartPose.offset(0F, 0F, 0F));
        PartDefinition rf = rj.addOrReplaceChild("forearm", CubeListBuilder.create().texOffs(24, 22).addBox(-4F, 12F, -2F, 5, 4, 4), PartPose.offset(0F, 0F, 0F));
        PartDefinition rp = rj.addOrReplaceChild("palm", CubeListBuilder.create().texOffs(42, 12).addBox(-3F, 8F, -1F, 3, 4, 2), PartPose.offset(0F, 0F, 0F));
        PartDefinition c1 = rj.addOrReplaceChild("claw1", CubeListBuilder.create().texOffs(54, 8).addBox(1F, 15F, -1F, 1, 5, 2), PartPose.offset(0F, 0F, 0F));
        PartDefinition c2 = rj.addOrReplaceChild("claw2", CubeListBuilder.create().texOffs(54, 8).addBox(-2F, 14F, -3F, 1, 7, 2), PartPose.offset(0F, 0F, 0F));
        PartDefinition c3 = rj.addOrReplaceChild("claw3", CubeListBuilder.create().texOffs(54, 8).addBox(-5F, 15F, -1F, 1, 5, 2), PartPose.offset(0F, 0F, 0F));
        PartDefinition ls = root.addOrReplaceChild("left_shoulder", CubeListBuilder.create().texOffs(36, 0).addBox(-2F, -2F, -2F, 4, 6, 4), PartPose.offset(9F, -4F, 0F));
        PartDefinition lj = ls.addOrReplaceChild("joint", CubeListBuilder.create().texOffs(54, 0).addBox(-0.5F, 5F, -1F, 2, 2, 2), PartPose.offset(0F, 0F, 0F));
        PartDefinition lf = lj.addOrReplaceChild("forearm", CubeListBuilder.create().texOffs(42, 12).addBox(-1F, 8F, -1F, 3, 4, 2), PartPose.offset(0F, 0F, 0F));
        PartDefinition lc = lj.addOrReplaceChild("cannon", CubeListBuilder.create().texOffs(42, 20).addBox(-2F, 12F, -2F, 5, 6, 4), PartPose.offset(0F, 0F, 0F));
        PartDefinition r1 = lj.addOrReplaceChild("rail1", CubeListBuilder.create().texOffs(0, 7).addBox(-1F, 18F, 0F, 1, 5, 1), PartPose.offset(0F, 0F, 0F));
        PartDefinition r2 = lj.addOrReplaceChild("rail2", CubeListBuilder.create().texOffs(0, 7).addBox(1F, 18F, 0F, 1, 5, 1), PartPose.offset(0F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 32);
    }

    private static float wave(float value, float period) {
        return (Math.abs(value % period - period * 0.5F) - period * 0.25F) / (period * 0.25F);
    }

    @Override
    public void setupAnim(AegarEntity e, float swing, float amount, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        int[] lift = {13, 97, -7, -79, -87, -44, 69};
        int[] spin = {33, -27, 57, -3, 17, 6, -48};
        float[] base = {0.15F, -0.35F, 0.65F, -0.85F, -0.35F, 0.65F, -0.85F};
        for (int i = 0; i < 7; i++) {
            bars[i].visible = e.isHyper();
            bars[i].y += 0.35F * wave(e.tickCount + lift[i], 120) * 16;
            bars[i].yRot = base[i] + 3 * wave(e.tickCount + spin[i], 60);
        }
        head.yRot = yaw / 57.2958F;
        head.xRot = pitch / 57.2958F;
        float walk = Math.min(1F, amount * 2F);
        // reposo: cada pieza flota a su ritmo
        head.y += Mth.sin(age * 0.09F) * 0.6F;
        body.y += Mth.sin(age * 0.07F + 1F) * 0.5F;
        body.yRot = Mth.sin(age * 0.04F) * 0.35F;
        rightShoulder.y += Mth.sin(age * 0.08F + 2F) * 0.8F;
        leftShoulder.y += Mth.sin(age * 0.08F + 4F) * 0.8F;
        rightShoulder.zRot = 0.05F + Mth.sin(age * 0.06F) * 0.05F;
        leftShoulder.zRot = -rightShoulder.zRot;
        // caminar: inclinación y balanceo
        float step = Mth.cos(swing * 0.6F) * walk;
        leftShoulder.xRot = step * 0.8F;
        rightShoulder.xRot = -step * 0.8F;
        body.xRot = 0.2F * walk;
        head.z -= 1.2F * walk;

        if (e.attackTicks() > 0) {
            float t = 20 - e.attackTicks() + (age % 1F);
            float arm = t < 6 ? 0.9F * t / 6F : t < 10 ? 0.9F - 3F * (t - 6) / 4F : -2.1F * Math.max(0F, (20 - t) / 10F);
            rightShoulder.xRot = leftShoulder.xRot = arm;
            body.xRot = t > 8 ? 0.3F : -0.1F;
        }
        if (e.laserTicks() > 0 || e.beamTicks() > 0 || e.autoTicks() > 20) {
            float recoil = e.beamTicks() > 0 ? 0.25F : 0F;
            leftShoulder.xRot = -1.35F + head.xRot + recoil;
            leftJoint.xRot = -0.2F;
            body.yRot = -0.25F;
        }
        if (e.mortarTicks() > 20) {
            rightShoulder.xRot = leftShoulder.xRot = -2.4F + Mth.sin(age * 0.9F) * 0.2F;
            head.xRot = -0.4F;
        }
        if (e.shockTicks() > 0) {
            int t = e.shockTicks();
            float raise = t > 10 ? Math.min(1F, (60 - t) / 30F) : 0F;
            float arm = t > 10 ? -2.9F * raise : -0.15F;
            rightShoulder.xRot = leftShoulder.xRot = arm;
            body.xRot = t > 10 ? -0.3F * raise : 0.5F;
            head.xRot = t > 10 ? -0.3F * raise : 0.4F;
        }
        if (e.isHyper()) {
            float shake = Mth.sin(age * 2.3F) * 0.25F;
            head.x += shake;
            body.x -= shake;
            rightShoulder.zRot += 0.25F;
            leftShoulder.zRot -= 0.25F;
        }
        if (e.deathTime > 0) {
            float d = Math.min(1F, e.deathTime / 160F) * 14F;
            head.y -= d;
            body.y += d * 0.3F;
            rightShoulder.x -= d;
            leftShoulder.x += d;
            rightShoulder.zRot = d * 0.08F;
            leftShoulder.zRot = -d * 0.08F;
            body.yRot = e.deathTime * e.deathTime * 0.001F;
            for (int i = 0; i < 7; i++) {
                bars[i].x *= 1F + d * 0.15F;
                bars[i].z *= 1F + d * 0.15F;
            }
        }
    }

    public void renderCrystal(PoseStack pose, VertexConsumer buffer, float glow) {
        ModelPart torso = body.getChild("torso"), low = body.getChild("low");
        torso.visible = false;
        low.visible = false;
        body.render(pose, buffer, 15728880, net.minecraft.client.renderer.texture.OverlayTexture.NO_OVERLAY, glow, glow, glow, 1.0F);
        torso.visible = true;
        low.visible = true;
    }

    @Override
    public void renderToBuffer(PoseStack pose, VertexConsumer buffer, int light, int overlay, float r, float g, float b, float a) {
        root.render(pose, buffer, light, overlay, r, g, b, a);
    }
}
