package com.tragicbosses;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.tragicbosses.EmpariahEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class EmpariahModel
extends EntityModel<EmpariahEntity> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(new ResourceLocation("tragicbosses", "empariah"), "main");
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;

    public EmpariahModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition body = mesh.getRoot().addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        body.addOrReplaceChild("chest", CubeListBuilder.create().texOffs(0, 0).addBox(-13.0f, -22.0f, -8.0f, 26.0f, 18.0f, 18.0f), PartPose.ZERO);
        body.addOrReplaceChild("hump", CubeListBuilder.create().texOffs(88, 0).addBox(-11.0f, -28.0f, -2.0f, 22.0f, 6.0f, 14.0f), PartPose.ZERO);
        body.addOrReplaceChild("hips", CubeListBuilder.create().texOffs(160, 0).addBox(-8.0f, -4.0f, -5.0f, 16.0f, 10.0f, 12.0f), PartPose.ZERO);
        body.addOrReplaceChild("ice0", CubeListBuilder.create().texOffs(216, 0).addBox(-9.0f, -36.0f, 0.0f, 4.0f, 9.0f, 4.0f), PartPose.ZERO);
        body.addOrReplaceChild("ice1", CubeListBuilder.create().texOffs(232, 0).addBox(-2.0f, -40.0f, 3.0f, 4.0f, 12.0f, 4.0f), PartPose.ZERO);
        body.addOrReplaceChild("ice2", CubeListBuilder.create().texOffs(0, 36).addBox(5.0f, -36.0f, 1.0f, 4.0f, 9.0f, 4.0f), PartPose.ZERO);
        body.addOrReplaceChild("ice3", CubeListBuilder.create().texOffs(16, 36).addBox(-6.0f, -33.0f, 9.0f, 4.0f, 7.0f, 4.0f), PartPose.ZERO);
        body.addOrReplaceChild("ice4", CubeListBuilder.create().texOffs(32, 36).addBox(3.0f, -33.0f, 9.0f, 4.0f, 7.0f, 4.0f), PartPose.ZERO);
        PartDefinition head = mesh.getRoot().addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)-16.0f, (float)-10.0f));
        head.addOrReplaceChild("skull", CubeListBuilder.create().texOffs(48, 36).addBox(-6.0f, -8.0f, -8.0f, 12.0f, 12.0f, 10.0f), PartPose.ZERO);
        head.addOrReplaceChild("face", CubeListBuilder.create().texOffs(92, 36).addBox(-4.0f, -3.0f, -9.0f, 8.0f, 7.0f, 1.0f), PartPose.ZERO);
        head.addOrReplaceChild("horn_ar", CubeListBuilder.create().texOffs(110, 36).addBox(-11.0f, -6.0f, -4.0f, 5.0f, 3.0f, 3.0f), PartPose.ZERO);
        head.addOrReplaceChild("horn_br", CubeListBuilder.create().texOffs(126, 36).addBox(-12.0f, -13.0f, -4.0f, 3.0f, 7.0f, 3.0f), PartPose.ZERO);
        head.addOrReplaceChild("fangr", CubeListBuilder.create().texOffs(138, 36).addBox(-3.0f, 3.0f, -10.0f, 1.0f, 3.0f, 1.0f), PartPose.ZERO);
        head.addOrReplaceChild("horn_al", CubeListBuilder.create().texOffs(142, 36).addBox(6.0f, -6.0f, -4.0f, 5.0f, 3.0f, 3.0f), PartPose.ZERO);
        head.addOrReplaceChild("horn_bl", CubeListBuilder.create().texOffs(158, 36).addBox(9.0f, -13.0f, -4.0f, 3.0f, 7.0f, 3.0f), PartPose.ZERO);
        head.addOrReplaceChild("fangl", CubeListBuilder.create().texOffs(170, 36).addBox(2.0f, 3.0f, -10.0f, 1.0f, 3.0f, 1.0f), PartPose.ZERO);
        PartDefinition right_arm = mesh.getRoot().addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset((float)-18.0f, (float)-16.0f, (float)0.0f));
        right_arm.addOrReplaceChild("shoulder", CubeListBuilder.create().texOffs(174, 36).addBox(-6.0f, -6.0f, -6.0f, 11.0f, 9.0f, 12.0f), PartPose.ZERO);
        right_arm.addOrReplaceChild("crystal", CubeListBuilder.create().texOffs(220, 36).addBox(-3.0f, -13.0f, -2.0f, 3.0f, 7.0f, 3.0f), PartPose.ZERO);
        right_arm.addOrReplaceChild("upper", CubeListBuilder.create().texOffs(0, 58).addBox(-4.0f, 3.0f, -4.0f, 8.0f, 15.0f, 9.0f), PartPose.ZERO);
        right_arm.addOrReplaceChild("fore", CubeListBuilder.create().texOffs(34, 58).addBox(-5.0f, 18.0f, -6.0f, 9.0f, 13.0f, 10.0f), PartPose.ZERO);
        right_arm.addOrReplaceChild("fist", CubeListBuilder.create().texOffs(72, 58).addBox(-6.0f, 31.0f, -8.0f, 11.0f, 9.0f, 12.0f), PartPose.ZERO);
        right_arm.addOrReplaceChild("claw0", CubeListBuilder.create().texOffs(118, 58).addBox(2.0f, 37.0f, -11.0f, 2.0f, 3.0f, 3.0f), PartPose.ZERO);
        right_arm.addOrReplaceChild("claw1", CubeListBuilder.create().texOffs(128, 58).addBox(-2.0f, 37.0f, -11.0f, 2.0f, 3.0f, 3.0f), PartPose.ZERO);
        right_arm.addOrReplaceChild("claw2", CubeListBuilder.create().texOffs(138, 58).addBox(-6.0f, 37.0f, -11.0f, 2.0f, 3.0f, 3.0f), PartPose.ZERO);
        PartDefinition left_arm = mesh.getRoot().addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset((float)18.0f, (float)-16.0f, (float)0.0f));
        left_arm.addOrReplaceChild("shoulder", CubeListBuilder.create().texOffs(0, 82).addBox(-5.0f, -6.0f, -6.0f, 11.0f, 9.0f, 12.0f), PartPose.ZERO);
        left_arm.addOrReplaceChild("crystal", CubeListBuilder.create().texOffs(46, 82).addBox(0.0f, -13.0f, -2.0f, 3.0f, 7.0f, 3.0f), PartPose.ZERO);
        left_arm.addOrReplaceChild("upper", CubeListBuilder.create().texOffs(58, 82).addBox(-4.0f, 3.0f, -4.0f, 8.0f, 15.0f, 9.0f), PartPose.ZERO);
        left_arm.addOrReplaceChild("fore", CubeListBuilder.create().texOffs(92, 82).addBox(-4.0f, 18.0f, -6.0f, 9.0f, 13.0f, 10.0f), PartPose.ZERO);
        left_arm.addOrReplaceChild("fist", CubeListBuilder.create().texOffs(130, 82).addBox(-5.0f, 31.0f, -8.0f, 11.0f, 9.0f, 12.0f), PartPose.ZERO);
        left_arm.addOrReplaceChild("claw0", CubeListBuilder.create().texOffs(176, 82).addBox(-4.0f, 37.0f, -11.0f, 2.0f, 3.0f, 3.0f), PartPose.ZERO);
        left_arm.addOrReplaceChild("claw1", CubeListBuilder.create().texOffs(186, 82).addBox(0.0f, 37.0f, -11.0f, 2.0f, 3.0f, 3.0f), PartPose.ZERO);
        left_arm.addOrReplaceChild("claw2", CubeListBuilder.create().texOffs(196, 82).addBox(4.0f, 37.0f, -11.0f, 2.0f, 3.0f, 3.0f), PartPose.ZERO);
        PartDefinition right_leg = mesh.getRoot().addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.offset((float)-7.0f, (float)6.0f, (float)1.0f));
        right_leg.addOrReplaceChild("thigh", CubeListBuilder.create().texOffs(148, 58).addBox(-4.0f, 0.0f, -4.0f, 8.0f, 12.0f, 9.0f), PartPose.ZERO);
        right_leg.addOrReplaceChild("foot", CubeListBuilder.create().texOffs(182, 58).addBox(-5.0f, 12.0f, -7.0f, 10.0f, 6.0f, 12.0f), PartPose.ZERO);
        PartDefinition left_leg = mesh.getRoot().addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.offset((float)7.0f, (float)6.0f, (float)1.0f));
        left_leg.addOrReplaceChild("thigh", CubeListBuilder.create().texOffs(206, 82).addBox(-4.0f, 0.0f, -4.0f, 8.0f, 12.0f, 9.0f), PartPose.ZERO);
        left_leg.addOrReplaceChild("foot", CubeListBuilder.create().texOffs(0, 106).addBox(-5.0f, 12.0f, -7.0f, 10.0f, 6.0f, 12.0f), PartPose.ZERO);
        return LayerDefinition.create((MeshDefinition)mesh, (int)256, (int)256);
    }

    public void setupAnim(EmpariahEntity e, float swing, float amount, float age, float yaw, float pitch) {
        this.root.getAllParts().forEach(ModelPart::resetPose);
        this.head.yRot = yaw / 57.2958f;
        this.head.xRot = pitch / 57.2958f;
        float move = Math.min(1.0f, amount * 2.0f);
        float walk = Mth.cos((float)(swing * 0.5f)) * move;
        this.rightArm.xRot = walk * 0.55f;
        this.leftArm.xRot = -walk * 0.55f;
        this.rightLeg.xRot = -walk * 0.5f;
        this.leftLeg.xRot = walk * 0.5f;
        this.body.y += Math.abs(walk) * 1.2f;
        float breath = Mth.sin((float)(age * 0.07f));
        this.body.y += breath * 0.5f;
        this.head.y += breath * 0.9f;
        this.rightArm.zRot = 0.04f + breath * 0.03f;
        this.leftArm.zRot = -this.rightArm.zRot;
        if (e.attackTicks() > 0) {
            float arm;
            float t = (float)(20 - e.attackTicks()) / 20.0f;
            this.rightArm.xRot = this.leftArm.xRot = (arm = t < 0.4f ? -2.6f * t / 0.4f : (t < 0.6f ? -2.6f + 2.4f * (t - 0.4f) / 0.2f : -0.2f * (1.0f - t) / 0.4f));
        }
        int t = e.actionTicks();
        if (e.action() == 1) {
            this.head.xRot += 0.15f;
            this.head.z -= 3.0f;
            this.rightArm.zRot = 0.35f;
            this.leftArm.zRot = -0.35f;
        } else if (e.action() == 2) {
            this.leftArm.xRot = t > 20 ? -2.8f : -0.35f;
            this.rightArm.xRot = this.leftArm.xRot;
            this.head.xRot = t > 20 ? -0.3f : 0.4f;
        } else if (e.action() == 3) {
            this.leftArm.xRot = -3.0f + Mth.sin((float)age) * 0.1f;
            this.head.xRot = -0.5f;
        } else if (e.action() == 4) {
            this.head.xRot = -0.7f;
            this.rightArm.zRot = 1.1f + Mth.sin((float)(age * 2.0f)) * 0.1f;
            this.leftArm.zRot = -this.rightArm.zRot;
        }
        if (e.isHyper()) {
            this.head.x += Mth.sin((float)(age * 2.0f)) * 0.3f;
        }
        if (e.deathTime > 0) {
            float d = Math.min(1.0f, (float)e.deathTime / 160.0f) * 14.0f;
            this.head.y -= d;
            this.rightArm.x -= d;
            this.leftArm.x += d;
            this.rightLeg.y += d;
            this.leftLeg.y += d;
            this.body.yRot = (float)(e.deathTime * e.deathTime) * 8.0E-4f;
        }
    }

    public void renderToBuffer(PoseStack pose, VertexConsumer buffer, int light, int overlay, float r, float g, float b, float a) {
        this.root.render(pose, buffer, light, overlay, r, g, b, a);
    }
}
