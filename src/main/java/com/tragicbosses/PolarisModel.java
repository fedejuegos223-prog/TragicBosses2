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

public class PolarisModel extends EntityModel<PolarisEntity> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(new ResourceLocation(TragicBosses.ID, "polaris"), "main");
    private final ModelPart root, head, body, rightArm, leftArm, rightLeg, leftLeg, cape, halo, orbit;

    public PolarisModel(ModelPart root) {
        this.root = root;
        head = root.getChild("head");
        body = root.getChild("body");
        rightArm = root.getChild("right_arm");
        leftArm = root.getChild("left_arm");
        rightLeg = root.getChild("right_leg");
        leftLeg = root.getChild("left_leg");
        cape = root.getChild("cape");
        halo = root.getChild("halo");
        orbit = root.getChild("orbit");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition body = mesh.getRoot().addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, -14F, 0F));
        body.addOrReplaceChild("torso", CubeListBuilder.create().texOffs(66, 0).addBox(-5F, 0F, -3F, 10, 10, 6), PartPose.ZERO);
        body.addOrReplaceChild("waist", CubeListBuilder.create().texOffs(44, 47).addBox(-3F, 10F, -2F, 6, 6, 4), PartPose.ZERO);
        body.addOrReplaceChild("core", CubeListBuilder.create().texOffs(0, 59).addBox(-2F, 2F, -4F, 4, 6, 1), PartPose.ZERO);
        PartDefinition head = mesh.getRoot().addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0F, -14F, 0F));
        head.addOrReplaceChild("skull", CubeListBuilder.create().texOffs(0, 31).addBox(-4F, -8F, -4F, 8, 8, 8), PartPose.ZERO);
        head.addOrReplaceChild("band", CubeListBuilder.create().texOffs(88, 31).addBox(-5F, -9F, -5F, 10, 2, 10), PartPose.ZERO);
        head.addOrReplaceChild("spike_r", CubeListBuilder.create().texOffs(58, 59).addBox(-5F, -13F, -1F, 2, 4, 2), PartPose.ZERO);
        head.addOrReplaceChild("spike_l", CubeListBuilder.create().texOffs(66, 59).addBox(3F, -13F, -1F, 2, 4, 2), PartPose.ZERO);
        head.addOrReplaceChild("gem", CubeListBuilder.create().texOffs(98, 59).addBox(-1F, -13F, -5F, 2, 4, 1), PartPose.ZERO);
        PartDefinition right_arm = mesh.getRoot().addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset(-7F, -12F, 0F));
        right_arm.addOrReplaceChild("upper", CubeListBuilder.create().texOffs(32, 31).addBox(-2F, 1F, -1F, 3, 11, 3), PartPose.ZERO);
        right_arm.addOrReplaceChild("fore", CubeListBuilder.create().texOffs(44, 31).addBox(-3F, 12F, -2F, 4, 10, 4), PartPose.ZERO);
        right_arm.addOrReplaceChild("pad", CubeListBuilder.create().texOffs(64, 47).addBox(-5F, -3F, -3F, 7, 4, 6), PartPose.ZERO);
        right_arm.addOrReplaceChild("tip", CubeListBuilder.create().texOffs(10, 59).addBox(-5F, -8F, -1F, 2, 5, 2), PartPose.ZERO);
        right_arm.addOrReplaceChild("claw0", CubeListBuilder.create().texOffs(74, 59).addBox(0F, 22F, -2F, 1, 5, 1), PartPose.ZERO);
        right_arm.addOrReplaceChild("claw1", CubeListBuilder.create().texOffs(78, 59).addBox(-2F, 22F, -2F, 1, 5, 1), PartPose.ZERO);
        right_arm.addOrReplaceChild("claw2", CubeListBuilder.create().texOffs(82, 59).addBox(-4F, 22F, -2F, 1, 5, 1), PartPose.ZERO);
        PartDefinition left_arm = mesh.getRoot().addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset(7F, -12F, 0F));
        left_arm.addOrReplaceChild("upper", CubeListBuilder.create().texOffs(60, 31).addBox(-1F, 1F, -1F, 3, 11, 3), PartPose.ZERO);
        left_arm.addOrReplaceChild("fore", CubeListBuilder.create().texOffs(72, 31).addBox(-1F, 12F, -2F, 4, 10, 4), PartPose.ZERO);
        left_arm.addOrReplaceChild("pad", CubeListBuilder.create().texOffs(90, 47).addBox(-2F, -3F, -3F, 7, 4, 6), PartPose.ZERO);
        left_arm.addOrReplaceChild("tip", CubeListBuilder.create().texOffs(18, 59).addBox(3F, -8F, -1F, 2, 5, 2), PartPose.ZERO);
        left_arm.addOrReplaceChild("claw0", CubeListBuilder.create().texOffs(86, 59).addBox(-1F, 22F, -2F, 1, 5, 1), PartPose.ZERO);
        left_arm.addOrReplaceChild("claw1", CubeListBuilder.create().texOffs(90, 59).addBox(1F, 22F, -2F, 1, 5, 1), PartPose.ZERO);
        left_arm.addOrReplaceChild("claw2", CubeListBuilder.create().texOffs(94, 59).addBox(3F, 22F, -2F, 1, 5, 1), PartPose.ZERO);
        PartDefinition right_leg = mesh.getRoot().addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.offset(-3F, 2F, 0F));
        right_leg.addOrReplaceChild("leg", CubeListBuilder.create().texOffs(34, 0).addBox(-2F, 0F, -2F, 4, 13, 4), PartPose.ZERO);
        right_leg.addOrReplaceChild("boot", CubeListBuilder.create().texOffs(0, 47).addBox(-2F, 13F, -3F, 4, 7, 5), PartPose.ZERO);
        PartDefinition left_leg = mesh.getRoot().addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.offset(3F, 2F, 0F));
        left_leg.addOrReplaceChild("leg", CubeListBuilder.create().texOffs(50, 0).addBox(-2F, 0F, -2F, 4, 13, 4), PartPose.ZERO);
        left_leg.addOrReplaceChild("boot", CubeListBuilder.create().texOffs(18, 47).addBox(-2F, 13F, -3F, 4, 7, 5), PartPose.ZERO);
        PartDefinition cape = mesh.getRoot().addOrReplaceChild("cape", CubeListBuilder.create(), PartPose.offset(0F, -13F, 4F));
        cape.addOrReplaceChild("cloth", CubeListBuilder.create().texOffs(0, 0).addBox(-8F, 0F, 0F, 16, 30, 1), PartPose.ZERO);
        PartDefinition halo = mesh.getRoot().addOrReplaceChild("halo", CubeListBuilder.create(), PartPose.offset(0F, -19F, 6F));
        halo.addOrReplaceChild("ring_l", CubeListBuilder.create().texOffs(36, 47).addBox(6F, -5F, 0F, 1, 10, 1), PartPose.ZERO);
        halo.addOrReplaceChild("ring_r", CubeListBuilder.create().texOffs(40, 47).addBox(-7F, -5F, 0F, 1, 10, 1), PartPose.ZERO);
        halo.addOrReplaceChild("up", CubeListBuilder.create().texOffs(116, 47).addBox(-1F, -14F, 0F, 2, 8, 1), PartPose.ZERO);
        halo.addOrReplaceChild("down", CubeListBuilder.create().texOffs(122, 47).addBox(-1F, 6F, 0F, 2, 8, 1), PartPose.ZERO);
        halo.addOrReplaceChild("left", CubeListBuilder.create().texOffs(104, 59).addBox(6F, -1F, 0F, 8, 2, 1), PartPose.ZERO);
        halo.addOrReplaceChild("right", CubeListBuilder.create().texOffs(0, 66).addBox(-14F, -1F, 0F, 8, 2, 1), PartPose.ZERO);
        halo.addOrReplaceChild("d1", CubeListBuilder.create().texOffs(18, 66).addBox(5F, -7F, 0F, 2, 2, 1), PartPose.ZERO);
        halo.addOrReplaceChild("d2", CubeListBuilder.create().texOffs(24, 66).addBox(-7F, -7F, 0F, 2, 2, 1), PartPose.ZERO);
        halo.addOrReplaceChild("d3", CubeListBuilder.create().texOffs(30, 66).addBox(5F, 5F, 0F, 2, 2, 1), PartPose.ZERO);
        halo.addOrReplaceChild("d4", CubeListBuilder.create().texOffs(36, 66).addBox(-7F, 5F, 0F, 2, 2, 1), PartPose.ZERO);
        halo.addOrReplaceChild("ring_t", CubeListBuilder.create().texOffs(42, 66).addBox(-5F, -7F, 0F, 10, 1, 1), PartPose.ZERO);
        halo.addOrReplaceChild("ring_b", CubeListBuilder.create().texOffs(64, 66).addBox(-5F, 6F, 0F, 10, 1, 1), PartPose.ZERO);
        PartDefinition orbit = mesh.getRoot().addOrReplaceChild("orbit", CubeListBuilder.create(), PartPose.offset(0F, -4F, 0F));
        orbit.addOrReplaceChild("shard0", CubeListBuilder.create().texOffs(26, 59).addBox(-15F, -6F, 0F, 2, 5, 2), PartPose.ZERO);
        orbit.addOrReplaceChild("shard1", CubeListBuilder.create().texOffs(34, 59).addBox(13F, 0F, 0F, 2, 5, 2), PartPose.ZERO);
        orbit.addOrReplaceChild("shard2", CubeListBuilder.create().texOffs(42, 59).addBox(-1F, 4F, -15F, 2, 5, 2), PartPose.ZERO);
        orbit.addOrReplaceChild("shard3", CubeListBuilder.create().texOffs(50, 59).addBox(-1F, -8F, 13F, 2, 5, 2), PartPose.ZERO);
        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public void setupAnim(PolarisEntity e, float swing, float amount, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        head.yRot = yaw / 57.2958F;
        head.xRot = pitch / 57.2958F;
        float move = Math.min(1F, amount * 2F);
        // flota: nunca camina
        float hover = Mth.sin(age * 0.09F) * 1.2F;
        for (ModelPart part : new ModelPart[]{head, body, rightArm, leftArm, rightLeg, leftLeg, cape, halo}) part.y += hover;
        halo.zRot = age * 0.04F;
        orbit.yRot = age * 0.08F;
        cape.xRot = 0.12F + move * 0.7F + Mth.sin(age * 0.11F) * 0.06F;
        body.xRot = move * 0.2F;
        rightLeg.xRot = leftLeg.xRot = move * 0.4F;
        leftLeg.xRot += 0.1F;
        rightArm.zRot = 0.2F + Mth.sin(age * 0.07F) * 0.06F;
        leftArm.zRot = -rightArm.zRot;
        if (e.attackTicks() > 0) {
            float t = Mth.sin((20 - e.attackTicks()) / 20F * (float) Math.PI);
            rightArm.xRot = leftArm.xRot = -1.7F * t;
            rightArm.zRot = 0.2F - 0.7F * t;
            leftArm.zRot = -rightArm.zRot;
        }
        if (e.action() == PolarisEntity.CAST) {
            rightArm.xRot = leftArm.xRot = -2.8F;
            rightArm.zRot = 0.45F;
            leftArm.zRot = -0.45F;
            head.xRot = -0.4F;
            halo.zRot = age * 0.3F;
        }
        if (e.isHyper()) orbit.yRot = age * 0.2F;
        if (e.deathTime > 0) {
            float d = Math.min(1F, e.deathTime / 160F) * 14F;
            head.y -= d;
            rightArm.x -= d;
            leftArm.x += d;
            rightLeg.y += d;
            leftLeg.y += d;
            halo.z += d;
            halo.zRot = e.deathTime * e.deathTime * 0.001F;
        }
    }

    @Override
    public void renderToBuffer(PoseStack pose, VertexConsumer buffer, int light, int overlay, float r, float g, float b, float a) {
        root.render(pose, buffer, light, overlay, r, g, b, a);
    }
}
