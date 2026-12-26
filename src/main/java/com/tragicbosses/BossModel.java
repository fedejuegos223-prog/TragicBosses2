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

public class BossModel extends EntityModel<BossBase> {
    public static final ModelLayerLocation APIS = new ModelLayerLocation(new ResourceLocation(TragicBosses.ID, "claymation_apis"), "main");
    public static final ModelLayerLocation CLAY = new ModelLayerLocation(new ResourceLocation(TragicBosses.ID, "claymation"), "main");
    private final ModelPart root, head, body, rightArm, leftArm, rightLeg, leftLeg;

    public BossModel(ModelPart root) {
        this.root = root;
        head = root.getChild("head");
        body = root.getChild("body");
        rightArm = root.getChild("right_arm");
        leftArm = root.getChild("left_arm");
        rightLeg = root.getChild("right_leg");
        leftLeg = root.getChild("left_leg");
    }

    public static LayerDefinition apisLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition head = mesh.getRoot().addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-5F, -9F, -6F, 10, 9, 10), PartPose.offsetAndRotation(0F, -18F, 0F, 0F, 0F, 0F));
        PartDefinition snout = head.addOrReplaceChild("snout", CubeListBuilder.create().texOffs(0, 22).addBox(-2F, -4F, -11F, 4, 4, 5), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition lh = head.addOrReplaceChild("lh", CubeListBuilder.create().texOffs(0, 100).addBox(3F, -2F, 6F, 3, 3, 12), PartPose.offsetAndRotation(0F, 0F, 0F, 1.264073F, 0F, 0.2974289F));
        PartDefinition lht = head.addOrReplaceChild("lht", CubeListBuilder.create().texOffs(32, 100).addBox(12F, -22F, 0F, 2, 9, 2), PartPose.offsetAndRotation(0F, 0F, 0F, -0.2602503F, 0F, -0.2602503F));
        PartDefinition rh = head.addOrReplaceChild("rh", CubeListBuilder.create().texOffs(0, 100).addBox(-6F, -2F, 6F, 3, 3, 12), PartPose.offsetAndRotation(0F, 0F, 0F, 1.264073F, 0F, -0.2974289F));
        PartDefinition rht = head.addOrReplaceChild("rht", CubeListBuilder.create().texOffs(32, 100).addBox(-14F, -22F, 0F, 2, 9, 2), PartPose.offsetAndRotation(0F, 0F, 0F, -0.2602503F, 0F, 0.2602503F));
        PartDefinition body = mesh.getRoot().addOrReplaceChild("body", CubeListBuilder.create().texOffs(48, 48).addBox(-8F, 0F, -2F, 16, 12, 10), PartPose.offsetAndRotation(0F, -18F, 0F, 0.3346075F, 0F, 0F));
        PartDefinition abdomen = body.addOrReplaceChild("abdomen", CubeListBuilder.create().texOffs(48, 72).addBox(-5F, 9F, 2F, 10, 10, 6), PartPose.offsetAndRotation(0F, 0F, 0F, -0.3346075F, 0F, 0F));
        PartDefinition right_arm = mesh.getRoot().addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(40, 16).addBox(-6F, -2F, -2F, 6, 18, 8), PartPose.offsetAndRotation(-8F, -16F, 0F, 0.2115358F, 0F, 0.2111536F));
        PartDefinition rs = right_arm.addOrReplaceChild("rs", CubeListBuilder.create().texOffs(72, 0).addBox(-10F, -5F, -4F, 10, 10, 14), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition rf = right_arm.addOrReplaceChild("rf", CubeListBuilder.create().texOffs(72, 28).addBox(-5F, 9F, 10F, 5, 12, 4), PartPose.offsetAndRotation(0F, 0F, 0F, -0.7435722F, 0F, 0F));
        PartDefinition left_arm = mesh.getRoot().addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(40, 16).addBox(0F, -2F, -2F, 6, 18, 8), PartPose.offsetAndRotation(8F, -16F, 0F, 0.2115358F, 0F, -0.2111536F));
        PartDefinition ls = left_arm.addOrReplaceChild("ls", CubeListBuilder.create().texOffs(72, 0).addBox(0F, -5F, -4F, 10, 10, 14), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition lf = left_arm.addOrReplaceChild("lf", CubeListBuilder.create().texOffs(72, 28).addBox(0F, 9F, 10F, 5, 12, 4), PartPose.offsetAndRotation(0F, 0F, 0F, -0.7435722F, 0F, 0F));
        PartDefinition right_leg = mesh.getRoot().addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 32).addBox(-3F, 0F, -2F, 6, 12, 6), PartPose.offsetAndRotation(-3F, 2F, 5F, 0F, 0F, 0.1487144F));
        PartDefinition rsh = right_leg.addOrReplaceChild("rsh", CubeListBuilder.create().texOffs(0, 56).addBox(-3F, 12F, 0F, 4, 9, 4), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, -0.0743572F));
        PartDefinition rft = rsh.addOrReplaceChild("rft", CubeListBuilder.create().texOffs(0, 72).addBox(-5F, 20F, -5F, 5, 2, 8), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, -0.0748714F));
        PartDefinition left_leg = mesh.getRoot().addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 32).addBox(-2F, 0F, -2F, 6, 12, 6), PartPose.offsetAndRotation(3F, 2F, 5F, 0F, 0F, -0.1487144F));
        PartDefinition lsh = left_leg.addOrReplaceChild("lsh", CubeListBuilder.create().texOffs(0, 56).addBox(0F, 12F, 0F, 4, 9, 4), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.0743572F));
        PartDefinition lft = lsh.addOrReplaceChild("lft", CubeListBuilder.create().texOffs(0, 72).addBox(1F, 20F, -5F, 5, 2, 8), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.0748714F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    public static LayerDefinition clayLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition head = mesh.getRoot().addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 15).addBox(-3F, -4F, -3F, 6, 4, 4), PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, 0F));
        PartDefinition h0 = head.addOrReplaceChild("h0", CubeListBuilder.create().texOffs(0, 0).addBox(-1F, -3F, -4F, 2, 3, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition h1 = head.addOrReplaceChild("h1", CubeListBuilder.create().texOffs(0, 0).addBox(-5F, -6F, -3F, 10, 2, 2), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition h2 = head.addOrReplaceChild("h2", CubeListBuilder.create().texOffs(0, 0).addBox(-5F, -6F, -4F, 10, 1, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition h3 = head.addOrReplaceChild("h3", CubeListBuilder.create().texOffs(0, 0).addBox(-1F, -2F, -5F, 2, 2, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition h4 = head.addOrReplaceChild("h4", CubeListBuilder.create().texOffs(0, 0).addBox(-4F, -2F, -4F, 8, 1, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition h5 = head.addOrReplaceChild("h5", CubeListBuilder.create().texOffs(0, 0).addBox(-2F, -1F, -4F, 4, 2, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition h6 = head.addOrReplaceChild("h6", CubeListBuilder.create().texOffs(0, 0).addBox(-4F, -5F, -1F, 8, 1, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition h7 = head.addOrReplaceChild("h7", CubeListBuilder.create().texOffs(0, 0).addBox(-1F, -5F, 0F, 2, 1, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition h8 = head.addOrReplaceChild("h8", CubeListBuilder.create().texOffs(0, 0).addBox(-1F, -4F, 1F, 2, 4, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition h9 = head.addOrReplaceChild("h9", CubeListBuilder.create().texOffs(0, 0).addBox(-1F, -8F, -1F, 2, 3, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition h10 = head.addOrReplaceChild("h10", CubeListBuilder.create().texOffs(0, 0).addBox(-2F, -7F, -2F, 4, 1, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition h11 = head.addOrReplaceChild("h11", CubeListBuilder.create().texOffs(0, 0).addBox(3F, -2F, -3F, 1, 1, 4), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition h12 = head.addOrReplaceChild("h12", CubeListBuilder.create().texOffs(0, 0).addBox(-4F, -2F, -3F, 1, 1, 4), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition h13 = head.addOrReplaceChild("h13", CubeListBuilder.create().texOffs(0, 0).addBox(3F, -4F, 0F, 1, 2, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition h14 = head.addOrReplaceChild("h14", CubeListBuilder.create().texOffs(0, 0).addBox(-4F, -4F, 0F, 1, 2, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition h15 = head.addOrReplaceChild("h15", CubeListBuilder.create().texOffs(0, 0).addBox(-5F, -7F, -4F, 2, 1, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition h16 = head.addOrReplaceChild("h16", CubeListBuilder.create().texOffs(0, 0).addBox(3F, -7F, -4F, 2, 1, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition body = mesh.getRoot().addOrReplaceChild("body", CubeListBuilder.create().texOffs(10, 33).addBox(-7F, 0F, -1F, 14, 4, 4), PartPose.offsetAndRotation(0F, 4F, 0F, 0F, 0F, 0F));
        PartDefinition abdomen = body.addOrReplaceChild("abdomen", CubeListBuilder.create().texOffs(23, 11).addBox(-3F, 4F, 0F, 6, 5, 2), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition pelvis = body.addOrReplaceChild("pelvis", CubeListBuilder.create().texOffs(34, 0).addBox(-4F, 9F, -1F, 8, 2, 4), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b0 = body.addOrReplaceChild("b0", CubeListBuilder.create().texOffs(0, 0).addBox(-7F, 1F, -2F, 14, 1, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b1 = body.addOrReplaceChild("b1", CubeListBuilder.create().texOffs(0, 0).addBox(-5F, 2F, -2F, 4, 1, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b2 = body.addOrReplaceChild("b2", CubeListBuilder.create().texOffs(0, 0).addBox(1F, 2F, -2F, 4, 1, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b3 = body.addOrReplaceChild("b3", CubeListBuilder.create().texOffs(0, 0).addBox(-1F, 4F, -1F, 2, 5, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b4 = body.addOrReplaceChild("b4", CubeListBuilder.create().texOffs(0, 0).addBox(1F, 5F, -1F, 2, 1, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b5 = body.addOrReplaceChild("b5", CubeListBuilder.create().texOffs(0, 0).addBox(-3F, 5F, -1F, 2, 1, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b6 = body.addOrReplaceChild("b6", CubeListBuilder.create().texOffs(0, 0).addBox(-3F, 6F, -1F, 1, 3, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b7 = body.addOrReplaceChild("b7", CubeListBuilder.create().texOffs(0, 0).addBox(2F, 6F, -1F, 1, 3, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b8 = body.addOrReplaceChild("b8", CubeListBuilder.create().texOffs(0, 0).addBox(-5F, 1F, 3F, 4, 1, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b9 = body.addOrReplaceChild("b9", CubeListBuilder.create().texOffs(0, 0).addBox(1F, 1F, 3F, 4, 1, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b10 = body.addOrReplaceChild("b10", CubeListBuilder.create().texOffs(0, 0).addBox(1F, 2F, 3F, 1, 2, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b11 = body.addOrReplaceChild("b11", CubeListBuilder.create().texOffs(0, 0).addBox(-2F, 2F, 3F, 1, 2, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b12 = body.addOrReplaceChild("b12", CubeListBuilder.create().texOffs(0, 0).addBox(1F, 4F, 2F, 1, 2, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b13 = body.addOrReplaceChild("b13", CubeListBuilder.create().texOffs(0, 0).addBox(-2F, 4F, 2F, 1, 2, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b14 = body.addOrReplaceChild("b14", CubeListBuilder.create().texOffs(0, 0).addBox(-2F, 6F, 2F, 4, 1, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b15 = body.addOrReplaceChild("b15", CubeListBuilder.create().texOffs(0, 0).addBox(-5F, 0F, 3F, 1, 1, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b16 = body.addOrReplaceChild("b16", CubeListBuilder.create().texOffs(0, 0).addBox(4F, 0F, 3F, 1, 1, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b17 = body.addOrReplaceChild("b17", CubeListBuilder.create().texOffs(0, 0).addBox(-6F, -1F, 1F, 2, 1, 2), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b18 = body.addOrReplaceChild("b18", CubeListBuilder.create().texOffs(0, 0).addBox(4F, -1F, 1F, 2, 1, 2), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b19 = body.addOrReplaceChild("b19", CubeListBuilder.create().texOffs(0, 0).addBox(-8F, 1F, -1F, 1, 1, 3), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b20 = body.addOrReplaceChild("b20", CubeListBuilder.create().texOffs(0, 0).addBox(7F, 1F, -1F, 1, 1, 3), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b21 = body.addOrReplaceChild("b21", CubeListBuilder.create().texOffs(0, 0).addBox(-1F, 3F, 3F, 2, 1, 1), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition right_leg = mesh.getRoot().addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 30).addBox(-1F, 0F, -1F, 2, 9, 2), PartPose.offsetAndRotation(-3F, 15F, 1F, 0F, 0F, 0F));
        PartDefinition right_lega = right_leg.addOrReplaceChild("right_lega", CubeListBuilder.create().texOffs(0, 0).addBox(-2F, 2F, -2F, 4, 1, 4), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition right_legb = right_leg.addOrReplaceChild("right_legb", CubeListBuilder.create().texOffs(0, 0).addBox(-2F, 6F, -2F, 4, 1, 4), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition left_leg = mesh.getRoot().addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 43).addBox(-1F, 0F, -1F, 2, 9, 2), PartPose.offsetAndRotation(3F, 15F, 1F, 0F, 0F, 0F));
        PartDefinition left_lega = left_leg.addOrReplaceChild("left_lega", CubeListBuilder.create().texOffs(0, 0).addBox(-2F, 2F, -2F, 4, 1, 4), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition left_legb = left_leg.addOrReplaceChild("left_legb", CubeListBuilder.create().texOffs(0, 0).addBox(-2F, 6F, -2F, 4, 1, 4), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition left_arm = mesh.getRoot().addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(52, 10).addBox(0F, 0F, 0F, 1, 8, 1), PartPose.offsetAndRotation(5F, 8F, 0F, 0F, 0F, 0F));
        PartDefinition right_arm = mesh.getRoot().addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(46, 10).addBox(0F, 0F, 0F, 1, 8, 1), PartPose.offsetAndRotation(-6F, 8F, 0F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(BossBase e, float swing, float amount, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        head.yRot = yaw / 57.2958F;
        head.xRot = pitch / 57.2958F;
        float walk = Mth.cos(swing * 0.6F) * Math.min(1F, amount * 2F);
        leftLeg.xRot = -walk * 0.9F;
        rightLeg.xRot = walk * 0.9F;
        leftArm.xRot += walk * 0.6F;
        rightArm.xRot -= walk * 0.6F;
        // reposo: respiración
        float breath = Mth.sin(age * 0.08F);
        head.y += breath * 0.5F;
        body.y += breath * 0.3F;
        rightArm.zRot += breath * 0.05F;
        leftArm.zRot -= breath * 0.05F;

        if (e.attackTicks() > 0) {
            float t = 20 - e.attackTicks() + (age % 1F);
            float arm = t < 6 ? 0.9F * t / 6F : t < 10 ? 0.9F - 3F * (t - 6) / 4F : -2.1F * Math.max(0F, (20 - t) / 10F);
            rightArm.xRot = arm;
            body.yRot = arm * 0.15F;
        }
        if (e.action() == ShifterBase.CHARGE) {
            head.xRot = 0.6F;
            body.xRot += 0.35F;
            rightArm.xRot = leftArm.xRot = 0.9F;
            leftLeg.xRot = 0.65F;
            rightLeg.xRot = -0.65F;
        } else if (e.action() == ShifterBase.STOMP) {
            int t = e.actionTicks();
            float raise = t > 10 ? Math.min(1F, (40 - t) / 20F) : 0F;
            rightArm.xRot = leftArm.xRot = t > 10 ? -2.8F * raise : -0.3F;
            head.xRot = t > 10 ? -0.5F * raise : 0.5F;
            body.xRot += t > 10 ? -0.2F * raise : 0.35F;
            if (t > 10) rightLeg.xRot = -1.0F * raise;
        } else if (e.action() == ShifterBase.SHOOT) {
            rightArm.xRot = leftArm.xRot = -1.4F;
            head.xRot -= e.actionTicks() > 6 ? 0.4F : -0.2F;
        }
        if (e.isHyper()) {
            float shake = Mth.sin(age * 2.3F) * 0.2F;
            head.x += shake;
            body.x -= shake;
            rightArm.zRot += 0.2F;
            leftArm.zRot -= 0.2F;
        }
        if (e.deathTime > 0) {
            float d = Math.min(1F, e.deathTime / 160F) * 12F;
            head.y -= d;
            rightArm.x -= d;
            leftArm.x += d;
            rightLeg.y += d;
            leftLeg.y += d;
            rightLeg.x -= d * 0.5F;
            leftLeg.x += d * 0.5F;
            body.yRot = e.deathTime * e.deathTime * 0.0008F;
        }
    }

    @Override
    public void renderToBuffer(PoseStack pose, VertexConsumer buffer, int light, int overlay, float r, float g, float b, float a) {
        root.render(pose, buffer, light, overlay, r, g, b, a);
    }
}
