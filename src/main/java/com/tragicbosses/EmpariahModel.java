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

public class EmpariahModel extends EntityModel<EmpariahEntity> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(new ResourceLocation(TragicBosses.ID, "empariah"), "main");
    private final ModelPart root, head, body, rightArm, leftArm, rightLeg, leftLeg;

    public EmpariahModel(ModelPart root) {
        this.root = root;
        head = root.getChild("head");
        body = root.getChild("body");
        rightArm = root.getChild("right_arm");
        leftArm = root.getChild("left_arm");
        rightLeg = root.getChild("right_leg");
        leftLeg = root.getChild("left_leg");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition body = mesh.getRoot().addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 0F, 0F));
        body.addOrReplaceChild("chest", CubeListBuilder.create().texOffs(0, 0).addBox(-13F, -22F, -8F, 26, 18, 18), PartPose.ZERO);
        body.addOrReplaceChild("hump", CubeListBuilder.create().texOffs(88, 0).addBox(-11F, -28F, -2F, 22, 6, 14), PartPose.ZERO);
        body.addOrReplaceChild("hips", CubeListBuilder.create().texOffs(160, 0).addBox(-8F, -4F, -5F, 16, 10, 12), PartPose.ZERO);
        body.addOrReplaceChild("ice0", CubeListBuilder.create().texOffs(216, 0).addBox(-9F, -36F, 0F, 4, 9, 4), PartPose.ZERO);
        body.addOrReplaceChild("ice1", CubeListBuilder.create().texOffs(232, 0).addBox(-2F, -40F, 3F, 4, 12, 4), PartPose.ZERO);
        body.addOrReplaceChild("ice2", CubeListBuilder.create().texOffs(0, 36).addBox(5F, -36F, 1F, 4, 9, 4), PartPose.ZERO);
        body.addOrReplaceChild("ice3", CubeListBuilder.create().texOffs(16, 36).addBox(-6F, -33F, 9F, 4, 7, 4), PartPose.ZERO);
        body.addOrReplaceChild("ice4", CubeListBuilder.create().texOffs(32, 36).addBox(3F, -33F, 9F, 4, 7, 4), PartPose.ZERO);
        PartDefinition head = mesh.getRoot().addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0F, -16F, -10F));
        head.addOrReplaceChild("skull", CubeListBuilder.create().texOffs(48, 36).addBox(-6F, -8F, -8F, 12, 12, 10), PartPose.ZERO);
        head.addOrReplaceChild("face", CubeListBuilder.create().texOffs(92, 36).addBox(-4F, -3F, -9F, 8, 7, 1), PartPose.ZERO);
        head.addOrReplaceChild("horn_ar", CubeListBuilder.create().texOffs(110, 36).addBox(-11F, -6F, -4F, 5, 3, 3), PartPose.ZERO);
        head.addOrReplaceChild("horn_br", CubeListBuilder.create().texOffs(126, 36).addBox(-12F, -13F, -4F, 3, 7, 3), PartPose.ZERO);
        head.addOrReplaceChild("fangr", CubeListBuilder.create().texOffs(138, 36).addBox(-3F, 3F, -10F, 1, 3, 1), PartPose.ZERO);
        head.addOrReplaceChild("horn_al", CubeListBuilder.create().texOffs(142, 36).addBox(6F, -6F, -4F, 5, 3, 3), PartPose.ZERO);
        head.addOrReplaceChild("horn_bl", CubeListBuilder.create().texOffs(158, 36).addBox(9F, -13F, -4F, 3, 7, 3), PartPose.ZERO);
        head.addOrReplaceChild("fangl", CubeListBuilder.create().texOffs(170, 36).addBox(2F, 3F, -10F, 1, 3, 1), PartPose.ZERO);
        PartDefinition right_arm = mesh.getRoot().addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset(-18F, -16F, 0F));
        right_arm.addOrReplaceChild("shoulder", CubeListBuilder.create().texOffs(174, 36).addBox(-6F, -6F, -6F, 11, 9, 12), PartPose.ZERO);
        right_arm.addOrReplaceChild("crystal", CubeListBuilder.create().texOffs(220, 36).addBox(-3F, -13F, -2F, 3, 7, 3), PartPose.ZERO);
        right_arm.addOrReplaceChild("upper", CubeListBuilder.create().texOffs(0, 58).addBox(-4F, 3F, -4F, 8, 15, 9), PartPose.ZERO);
        right_arm.addOrReplaceChild("fore", CubeListBuilder.create().texOffs(34, 58).addBox(-5F, 18F, -6F, 9, 13, 10), PartPose.ZERO);
        right_arm.addOrReplaceChild("fist", CubeListBuilder.create().texOffs(72, 58).addBox(-6F, 31F, -8F, 11, 9, 12), PartPose.ZERO);
        right_arm.addOrReplaceChild("claw0", CubeListBuilder.create().texOffs(118, 58).addBox(2F, 37F, -11F, 2, 3, 3), PartPose.ZERO);
        right_arm.addOrReplaceChild("claw1", CubeListBuilder.create().texOffs(128, 58).addBox(-2F, 37F, -11F, 2, 3, 3), PartPose.ZERO);
        right_arm.addOrReplaceChild("claw2", CubeListBuilder.create().texOffs(138, 58).addBox(-6F, 37F, -11F, 2, 3, 3), PartPose.ZERO);
        PartDefinition left_arm = mesh.getRoot().addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset(18F, -16F, 0F));
        left_arm.addOrReplaceChild("shoulder", CubeListBuilder.create().texOffs(0, 82).addBox(-5F, -6F, -6F, 11, 9, 12), PartPose.ZERO);
        left_arm.addOrReplaceChild("crystal", CubeListBuilder.create().texOffs(46, 82).addBox(0F, -13F, -2F, 3, 7, 3), PartPose.ZERO);
        left_arm.addOrReplaceChild("upper", CubeListBuilder.create().texOffs(58, 82).addBox(-4F, 3F, -4F, 8, 15, 9), PartPose.ZERO);
        left_arm.addOrReplaceChild("fore", CubeListBuilder.create().texOffs(92, 82).addBox(-4F, 18F, -6F, 9, 13, 10), PartPose.ZERO);
        left_arm.addOrReplaceChild("fist", CubeListBuilder.create().texOffs(130, 82).addBox(-5F, 31F, -8F, 11, 9, 12), PartPose.ZERO);
        left_arm.addOrReplaceChild("claw0", CubeListBuilder.create().texOffs(176, 82).addBox(-4F, 37F, -11F, 2, 3, 3), PartPose.ZERO);
        left_arm.addOrReplaceChild("claw1", CubeListBuilder.create().texOffs(186, 82).addBox(0F, 37F, -11F, 2, 3, 3), PartPose.ZERO);
        left_arm.addOrReplaceChild("claw2", CubeListBuilder.create().texOffs(196, 82).addBox(4F, 37F, -11F, 2, 3, 3), PartPose.ZERO);
        PartDefinition right_leg = mesh.getRoot().addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.offset(-7F, 6F, 1F));
        right_leg.addOrReplaceChild("thigh", CubeListBuilder.create().texOffs(148, 58).addBox(-4F, 0F, -4F, 8, 12, 9), PartPose.ZERO);
        right_leg.addOrReplaceChild("foot", CubeListBuilder.create().texOffs(182, 58).addBox(-5F, 12F, -7F, 10, 6, 12), PartPose.ZERO);
        PartDefinition left_leg = mesh.getRoot().addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.offset(7F, 6F, 1F));
        left_leg.addOrReplaceChild("thigh", CubeListBuilder.create().texOffs(206, 82).addBox(-4F, 0F, -4F, 8, 12, 9), PartPose.ZERO);
        left_leg.addOrReplaceChild("foot", CubeListBuilder.create().texOffs(0, 106).addBox(-5F, 12F, -7F, 10, 6, 12), PartPose.ZERO);
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public void setupAnim(EmpariahEntity e, float swing, float amount, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        head.yRot = yaw / 57.2958F;
        head.xRot = pitch / 57.2958F;
        float move = Math.min(1F, amount * 2F);
        float walk = Mth.cos(swing * 0.5F) * move;
        // camina apoyándose en los nudillos, como un gorila
        rightArm.xRot = walk * 0.55F;
        leftArm.xRot = -walk * 0.55F;
        rightLeg.xRot = -walk * 0.5F;
        leftLeg.xRot = walk * 0.5F;
        body.y += Math.abs(walk) * 1.2F;
        float breath = Mth.sin(age * 0.07F);
        body.y += breath * 0.5F;
        head.y += breath * 0.9F;
        rightArm.zRot = 0.04F + breath * 0.03F;
        leftArm.zRot = -rightArm.zRot;

        if (e.attackTicks() > 0) { // levanta los dos puños y aplasta
            float t = (20 - e.attackTicks()) / 20F;
            float arm = t < 0.4F ? -2.6F * t / 0.4F : t < 0.6F ? -2.6F + 2.4F * (t - 0.4F) / 0.2F : -0.2F * (1F - t) / 0.4F;
            rightArm.xRot = leftArm.xRot = arm;
        }
        int t = e.actionTicks();
        if (e.action() == EmpariahEntity.BREATH) {
            head.xRot += 0.15F;
            head.z -= 3F;
            rightArm.zRot = 0.35F;
            leftArm.zRot = -0.35F;
        } else if (e.action() == EmpariahEntity.SPIKES) {
            rightArm.xRot = leftArm.xRot = t > 20 ? -2.8F : -0.35F;
            head.xRot = t > 20 ? -0.3F : 0.4F;
        } else if (e.action() == EmpariahEntity.ICICLES) {
            leftArm.xRot = -3.0F + Mth.sin(age) * 0.1F;
            head.xRot = -0.5F;
        } else if (e.action() == EmpariahEntity.ROAR) {
            head.xRot = -0.7F;
            rightArm.zRot = 1.1F + Mth.sin(age * 2F) * 0.1F;
            leftArm.zRot = -rightArm.zRot;
        }
        if (e.isHyper()) head.x += Mth.sin(age * 2F) * 0.3F;
        if (e.deathTime > 0) {
            float d = Math.min(1F, e.deathTime / 160F) * 14F;
            head.y -= d;
            rightArm.x -= d;
            leftArm.x += d;
            rightLeg.y += d;
            leftLeg.y += d;
            body.yRot = e.deathTime * e.deathTime * 0.0008F;
        }
    }

    @Override
    public void renderToBuffer(PoseStack pose, VertexConsumer buffer, int light, int overlay, float r, float g, float b, float a) {
        root.render(pose, buffer, light, overlay, r, g, b, a);
    }
}
