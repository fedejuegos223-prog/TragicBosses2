package com.tragicbosses;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** Geometría convertida de ModelKitsune2 (TragicMC 2, por TragicNeko; 9 colas y llamas azules). */
public final class KitsuneGeometry {
    public static LayerDefinition create() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(0, 0).mirror(false).addBox(-2.5f, -6.0f, -4.0f, 5F, 5F, 5F),
            PartPose.offsetAndRotation(0.0f, 4.0f, -2.0f, 0.0F, 0.0F, 0.0F));
        p_head.addOrReplaceChild("leftEar", CubeListBuilder.create()
            .texOffs(44, 0).mirror(false).addBox(2.0f, -10.0f, -2.0f, 1F, 5F, 2F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.4089647f, 0.5205006f, 0.0F));
        p_head.addOrReplaceChild("rightEar", CubeListBuilder.create()
            .texOffs(36, 0).mirror(false).addBox(-3.0f, -10.0f, -2.0f, 1F, 5F, 2F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.4089647f, -0.5205006f, 0.0F));
        p_head.addOrReplaceChild("snout", CubeListBuilder.create()
            .texOffs(22, 0).mirror(false).addBox(-1.5f, -4.0f, -7.0f, 3F, 1F, 3F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        p_head.addOrReplaceChild("nose", CubeListBuilder.create()
            .texOffs(22, 10).mirror(false).addBox(-1.0f, -5.0f, -8.0f, 2F, 1F, 1F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        p_head.addOrReplaceChild("lowerMouth", CubeListBuilder.create()
            .texOffs(22, 6).mirror(false).addBox(-1.0f, -3.0f, -6.0f, 2F, 1F, 2F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        p_head.addOrReplaceChild("tongue", CubeListBuilder.create()
            .texOffs(30, 9).mirror(false).addBox(-0.5f, -3.5f, -5.5f, 1F, 1F, 2F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.075f, 0.0F, 0.0F));
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(26, 16).mirror(false).addBox(-4.5f, 0.0f, -2.0f, 9F, 5F, 5F),
            PartPose.offsetAndRotation(0.0f, 3.0f, -1.0f, 0.1487144f, 0.0F, 0.0F));
        p_body.addOrReplaceChild("mane", CubeListBuilder.create()
            .texOffs(16, 48).mirror(false).addBox(-3.5f, -2.0f, -2.0f, 7F, 5F, 3F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.0410011f, 0.0F, 0.0F));
        p_body.addOrReplaceChild("abdomen", CubeListBuilder.create()
            .texOffs(20, 32).mirror(false).addBox(-2.5f, 5.0f, -1.0f, 5F, 5F, 2F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1487144f, 0.0F, 0.0F));
        PartDefinition p_rightArm = root.addOrReplaceChild("rightArm", CubeListBuilder.create()
            .texOffs(38, 30).mirror(false).addBox(-3.0f, 0.0f, -1.0f, 2F, 6F, 2F),
            PartPose.offsetAndRotation(-3.0f, 4.0f, -1.0f, -0.1858931f, 0.0F, 0.3717861f));
        p_rightArm.addOrReplaceChild("rightForearm", CubeListBuilder.create()
            .texOffs(48, 30).mirror(false).addBox(4.0f, 0.0f, 1.0f, 2F, 6F, 2F),
            PartPose.offsetAndRotation(-7.0f, 8.0f, -2.0f, -0.2974288f, 0.0F, -0.5205005f));
        PartDefinition p_leftArm = root.addOrReplaceChild("leftArm", CubeListBuilder.create()
            .texOffs(38, 30).mirror(true).addBox(1.0f, 0.0f, -1.0f, 2F, 6F, 2F),
            PartPose.offsetAndRotation(3.0f, 4.0f, -1.0f, -0.1858931f, 0.0F, -0.3717861f));
        p_leftArm.addOrReplaceChild("leftForearm", CubeListBuilder.create()
            .texOffs(48, 30).mirror(true).addBox(-6.0f, 0.0f, 1.0f, 2F, 6F, 2F),
            PartPose.offsetAndRotation(7.0f, 8.0f, -2.0f, -0.2974288f, 0.0F, 0.5205005f));
        PartDefinition p_rightLeg = root.addOrReplaceChild("rightLeg", CubeListBuilder.create()
            .texOffs(0, 16).mirror(false).addBox(-1.0f, 0.0f, -1.0f, 2F, 6F, 2F),
            PartPose.offsetAndRotation(-2.0f, 13.0f, -1.0f, -0.1858931f, 0.0F, 0.1487144f));
        p_rightLeg.addOrReplaceChild("lowerRightLeg", CubeListBuilder.create()
            .texOffs(10, 16).mirror(false).addBox(3.5f, -11.0f, 2.5f, 3F, 6F, 3F),
            PartPose.offsetAndRotation(-3.0f, 18.0f, -2.0f, 0.1858931f, 0.0F, -0.1487144f));
        PartDefinition p_leftLeg = root.addOrReplaceChild("leftLeg", CubeListBuilder.create()
            .texOffs(0, 16).mirror(true).addBox(-1.0f, 0.0f, -1.0f, 2F, 6F, 2F),
            PartPose.offsetAndRotation(2.0f, 13.0f, -1.0f, -0.1858931f, 0.0F, -0.1487144f));
        p_leftLeg.addOrReplaceChild("lowerLeftLeg", CubeListBuilder.create()
            .texOffs(10, 16).mirror(true).addBox(-5.5f, -11.0f, 2.5f, 3F, 6F, 3F),
            PartPose.offsetAndRotation(3.0f, 18.0f, -2.0f, 0.1858931f, 0.0F, 0.1487144f));
        PartDefinition p_tailFR = root.addOrReplaceChild("tailFR", CubeListBuilder.create()
            .texOffs(0, 30).mirror(false).addBox(-7.0f, -9.0f, 0.0f, 4F, 8F, 4F),
            PartPose.offsetAndRotation(0.0f, 10.0f, 0.0f, -0.1115358f, 0.0F, -0.8922867f));
        p_tailFR.addOrReplaceChild("tailTipFR", CubeListBuilder.create()
            .texOffs(0, 48).mirror(false).addBox(-6.5f, -16.0f, 0.5f, 3F, 8F, 3F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_tailMR = root.addOrReplaceChild("tailMR", CubeListBuilder.create()
            .texOffs(0, 30).mirror(false).addBox(-5.0f, -8.0f, 0.0f, 4F, 8F, 4F),
            PartPose.offsetAndRotation(0.0f, 10.0f, 0.0f, -0.7435722f, 0.0F, -0.4833219f));
        p_tailMR.addOrReplaceChild("tailTipMR", CubeListBuilder.create()
            .texOffs(0, 48).mirror(false).addBox(-4.5f, -16.0f, 0.5f, 3F, 8F, 3F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_tailMid = root.addOrReplaceChild("tailMid", CubeListBuilder.create()
            .texOffs(0, 30).mirror(false).addBox(-2.0f, -8.0f, 1.0f, 4F, 8F, 4F),
            PartPose.offsetAndRotation(0.0f, 10.0f, 0.0f, -0.5576792f, 0.0F, 0.0F));
        p_tailMid.addOrReplaceChild("tailTipMid", CubeListBuilder.create()
            .texOffs(0, 48).mirror(false).addBox(-1.5f, -14.5f, 1.5f, 3F, 8F, 3F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_tailML = root.addOrReplaceChild("tailML", CubeListBuilder.create()
            .texOffs(0, 30).mirror(false).addBox(1.0f, -8.0f, 0.0f, 4F, 8F, 4F),
            PartPose.offsetAndRotation(0.0f, 10.0f, 0.0f, -0.7435722f, 0.0F, 0.4833219f));
        p_tailML.addOrReplaceChild("tailTipML", CubeListBuilder.create()
            .texOffs(0, 48).mirror(false).addBox(1.5f, -16.0f, 0.5f, 3F, 8F, 3F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_tailFL = root.addOrReplaceChild("tailFL", CubeListBuilder.create()
            .texOffs(0, 30).mirror(false).addBox(2.0f, -9.0f, 0.0f, 4F, 8F, 4F),
            PartPose.offsetAndRotation(0.0f, 10.0f, 0.0f, -0.1115358f, 0.0F, 0.8922867f));
        p_tailFL.addOrReplaceChild("tailTipFL", CubeListBuilder.create()
            .texOffs(0, 48).mirror(false).addBox(3.5f, -16.0f, 1.5f, 3F, 8F, 3F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        p_tailFR.addOrReplaceChild("flame", CubeListBuilder.create().texOffs(0, 60).addBox(-6F, -18F, 1F, 2, 2, 2), PartPose.ZERO);
        p_tailMR.addOrReplaceChild("flame", CubeListBuilder.create().texOffs(0, 60).addBox(-4F, -18F, 1F, 2, 2, 2), PartPose.ZERO);
        p_tailMid.addOrReplaceChild("flame", CubeListBuilder.create().texOffs(0, 60).addBox(-1F, -16.5F, 2F, 2, 2, 2), PartPose.ZERO);
        p_tailML.addOrReplaceChild("flame", CubeListBuilder.create().texOffs(0, 60).addBox(2F, -18F, 1F, 2, 2, 2), PartPose.ZERO);
        p_tailFL.addOrReplaceChild("flame", CubeListBuilder.create().texOffs(0, 60).addBox(4F, -18F, 2F, 2, 2, 2), PartPose.ZERO);
        PartDefinition p_tailX1 = root.addOrReplaceChild("tailX1", CubeListBuilder.create().texOffs(0, 30).addBox(-2F, -8F, 0F, 4, 8, 4),
            PartPose.offsetAndRotation(0F, 10F, 0F, -0.3F, 0F, -1.45F));
        p_tailX1.addOrReplaceChild("tip", CubeListBuilder.create().texOffs(0, 48).addBox(-1.5F, -15F, 0.5F, 3, 8, 3), PartPose.ZERO);
        p_tailX1.addOrReplaceChild("flame", CubeListBuilder.create().texOffs(0, 60).addBox(-1F, -17F, 1F, 2, 2, 2), PartPose.ZERO);
        PartDefinition p_tailX2 = root.addOrReplaceChild("tailX2", CubeListBuilder.create().texOffs(0, 30).addBox(-2F, -8F, 0F, 4, 8, 4),
            PartPose.offsetAndRotation(0F, 10F, 0F, -1.15F, 0F, -0.22F));
        p_tailX2.addOrReplaceChild("tip", CubeListBuilder.create().texOffs(0, 48).addBox(-1.5F, -15F, 0.5F, 3, 8, 3), PartPose.ZERO);
        p_tailX2.addOrReplaceChild("flame", CubeListBuilder.create().texOffs(0, 60).addBox(-1F, -17F, 1F, 2, 2, 2), PartPose.ZERO);
        PartDefinition p_tailX3 = root.addOrReplaceChild("tailX3", CubeListBuilder.create().texOffs(0, 30).addBox(-2F, -8F, 0F, 4, 8, 4),
            PartPose.offsetAndRotation(0F, 10F, 0F, -1.15F, 0F, 0.22F));
        p_tailX3.addOrReplaceChild("tip", CubeListBuilder.create().texOffs(0, 48).addBox(-1.5F, -15F, 0.5F, 3, 8, 3), PartPose.ZERO);
        p_tailX3.addOrReplaceChild("flame", CubeListBuilder.create().texOffs(0, 60).addBox(-1F, -17F, 1F, 2, 2, 2), PartPose.ZERO);
        PartDefinition p_tailX4 = root.addOrReplaceChild("tailX4", CubeListBuilder.create().texOffs(0, 30).addBox(-2F, -8F, 0F, 4, 8, 4),
            PartPose.offsetAndRotation(0F, 10F, 0F, -0.3F, 0F, 1.45F));
        p_tailX4.addOrReplaceChild("tip", CubeListBuilder.create().texOffs(0, 48).addBox(-1.5F, -15F, 0.5F, 3, 8, 3), PartPose.ZERO);
        p_tailX4.addOrReplaceChild("flame", CubeListBuilder.create().texOffs(0, 60).addBox(-1F, -17F, 1F, 2, 2, 2), PartPose.ZERO);
        return LayerDefinition.create(mesh, 64, 64);
    }
}
