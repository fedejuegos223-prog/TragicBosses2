package com.tragicbosses.apis;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** Geometría convertida de ModelApis (TragicMC 2, por TragicNeko). */
public final class ApisGeometry {
    public static LayerDefinition create() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(0, 0).mirror(false).addBox(-5.0f, -9.0f, -6.0f, 10F, 9F, 10F),
            PartPose.offsetAndRotation(0.0f, -18.0f, 0.0f, 0.0F, 0.0F, 0.0F));
        p_head.addOrReplaceChild("snout", CubeListBuilder.create()
            .texOffs(0, 22).mirror(false).addBox(-2.0f, -4.0f, -11.0f, 4F, 4F, 5F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        p_head.addOrReplaceChild("leftHorn", CubeListBuilder.create()
            .texOffs(0, 100).mirror(false).addBox(3.0f, -2.0f, 6.0f, 3F, 3F, 12F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.264073f, 0.0F, 0.2974289f));
        p_head.addOrReplaceChild("leftHornTip", CubeListBuilder.create()
            .texOffs(32, 100).mirror(false).addBox(12.0f, -22.0f, 0.0f, 2F, 9F, 2F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2602503f, 0.0F, -0.2602503f));
        p_head.addOrReplaceChild("rightHorn", CubeListBuilder.create()
            .texOffs(0, 100).mirror(false).addBox(-6.0f, -2.0f, 6.0f, 3F, 3F, 12F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.264073f, 0.0F, -0.2974289f));
        p_head.addOrReplaceChild("rightHornTip", CubeListBuilder.create()
            .texOffs(32, 100).mirror(false).addBox(-14.0f, -22.0f, 0.0f, 2F, 9F, 2F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2602503f, 0.0F, 0.2602503f));
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(48, 48).mirror(false).addBox(-8.0f, 0.0f, -2.0f, 16F, 12F, 10F),
            PartPose.offsetAndRotation(0.0f, -18.0f, 0.0f, 0.3346075f, 0.0F, 0.0F));
        p_body.addOrReplaceChild("abdomen", CubeListBuilder.create()
            .texOffs(48, 72).mirror(false).addBox(-5.0f, 9.0f, 2.0f, 10F, 10F, 6F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3346075f, 0.0F, 0.0F));
        PartDefinition p_rightArm = root.addOrReplaceChild("rightArm", CubeListBuilder.create()
            .texOffs(40, 16).mirror(false).addBox(-6.0f, -2.0f, -2.0f, 6F, 18F, 8F),
            PartPose.offsetAndRotation(-8.0f, -16.0f, 0.0f, 0.2115358f, 0.0F, 0.21115358f));
        p_rightArm.addOrReplaceChild("rightShoulder", CubeListBuilder.create()
            .texOffs(72, 0).mirror(false).addBox(-10.0f, -5.0f, -4.0f, 10F, 10F, 14F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        p_rightArm.addOrReplaceChild("rightForearm", CubeListBuilder.create()
            .texOffs(72, 28).mirror(false).addBox(-5.0f, 9.0f, 10.0f, 5F, 12F, 4F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7435722f, 0.0F, 0.0F));
        PartDefinition p_leftArm = root.addOrReplaceChild("leftArm", CubeListBuilder.create()
            .texOffs(40, 16).mirror(false).addBox(0.0f, -2.0f, -2.0f, 6F, 18F, 8F),
            PartPose.offsetAndRotation(8.0f, -16.0f, 0.0f, 0.2115358f, 0.0F, -0.21115358f));
        p_leftArm.addOrReplaceChild("leftShoulder", CubeListBuilder.create()
            .texOffs(72, 0).mirror(false).addBox(0.0f, -5.0f, -4.0f, 10F, 10F, 14F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        p_leftArm.addOrReplaceChild("leftForearm", CubeListBuilder.create()
            .texOffs(72, 28).mirror(false).addBox(0.0f, 9.0f, 10.0f, 5F, 12F, 4F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7435722f, 0.0F, 0.0F));
        PartDefinition p_rightLeg = root.addOrReplaceChild("rightLeg", CubeListBuilder.create()
            .texOffs(0, 32).mirror(false).addBox(-3.0f, 0.0f, -2.0f, 6F, 12F, 6F),
            PartPose.offsetAndRotation(-3.0f, 2.0f, 5.0f, 0.0F, 0.0F, 0.1487144f));
        PartDefinition p_rightShin = p_rightLeg.addOrReplaceChild("rightShin", CubeListBuilder.create()
            .texOffs(0, 56).mirror(false).addBox(-3.0f, 12.0f, 0.0f, 4F, 9F, 4F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.0743572f));
        p_rightShin.addOrReplaceChild("rightFoot", CubeListBuilder.create()
            .texOffs(0, 72).mirror(false).addBox(-5.0f, 20.0f, -5.0f, 5F, 2F, 8F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.07487144f));
        PartDefinition p_leftLeg = root.addOrReplaceChild("leftLeg", CubeListBuilder.create()
            .texOffs(0, 32).mirror(false).addBox(-2.0f, 0.0f, -2.0f, 6F, 12F, 6F),
            PartPose.offsetAndRotation(3.0f, 2.0f, 5.0f, 0.0F, 0.0F, -0.1487144f));
        PartDefinition p_leftShin = p_leftLeg.addOrReplaceChild("leftShin", CubeListBuilder.create()
            .texOffs(0, 56).mirror(false).addBox(0.0f, 12.0f, 0.0f, 4F, 9F, 4F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0743572f));
        p_leftShin.addOrReplaceChild("leftFoot", CubeListBuilder.create()
            .texOffs(0, 72).mirror(false).addBox(1.0f, 20.0f, -5.0f, 5F, 2F, 8F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.07487144f));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
