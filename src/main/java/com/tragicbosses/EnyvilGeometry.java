package com.tragicbosses;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** Geometría convertida de ModelEnyvil (TragicMC 2, por TragicNeko). */
public final class EnyvilGeometry {
    public static LayerDefinition create() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_shell = root.addOrReplaceChild("shell", CubeListBuilder.create()
            .texOffs(0, 0).mirror(false).addBox(0.0f, 0.0f, 0.0f, 0F, 0F, 0F),
            PartPose.offsetAndRotation(0.0f, -1.0f, 0.0f, 0.0F, 0.0F, 0.0F));
        p_shell.addOrReplaceChild("eye", CubeListBuilder.create()
            .texOffs(20, 7).mirror(false).addBox(-3.0f, -1.0f, -3.0f, 6F, 6F, 6F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        p_shell.addOrReplaceChild("shellTop", CubeListBuilder.create()
            .texOffs(60, 0).mirror(false).addBox(-9.0f, -9.0f, -7.0f, 18F, 3F, 16F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        p_shell.addOrReplaceChild("shellBottom", CubeListBuilder.create()
            .texOffs(64, 20).mirror(false).addBox(-8.0f, 10.0f, -5.0f, 16F, 2F, 14F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        p_shell.addOrReplaceChild("shellTopMid", CubeListBuilder.create()
            .texOffs(10, 40).mirror(false).addBox(-11.0f, -6.0f, -9.0f, 22F, 3F, 20F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        p_shell.addOrReplaceChild("shellBack", CubeListBuilder.create()
            .texOffs(0, 20).mirror(false).addBox(-12.0f, -3.0f, 8.0f, 24F, 10F, 5F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        p_shell.addOrReplaceChild("shellBottomMid", CubeListBuilder.create()
            .texOffs(10, 40).mirror(false).addBox(-11.0f, 7.0f, -9.0f, 22F, 3F, 20F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        p_shell.addOrReplaceChild("toothUR", CubeListBuilder.create()
            .texOffs(24, 0).mirror(false).addBox(-8.0f, -3.0f, -9.0f, 6F, 3F, 3F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        p_shell.addOrReplaceChild("toothUL", CubeListBuilder.create()
            .texOffs(24, 0).mirror(false).addBox(2.0f, -3.0f, -9.0f, 6F, 3F, 3F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        p_shell.addOrReplaceChild("toothLR", CubeListBuilder.create()
            .texOffs(24, 0).mirror(false).addBox(-10.0f, 4.0f, -9.0f, 6F, 3F, 3F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        p_shell.addOrReplaceChild("toothLL", CubeListBuilder.create()
            .texOffs(24, 0).mirror(false).addBox(3.0f, 4.0f, -9.0f, 6F, 3F, 3F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        p_shell.addOrReplaceChild("shellLeftThickness", CubeListBuilder.create()
            .texOffs(96, 40).mirror(false).addBox(10.0f, -3.0f, -2.0f, 4F, 10F, 10F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        p_shell.addOrReplaceChild("shellRightThickness", CubeListBuilder.create()
            .texOffs(96, 40).mirror(false).addBox(-14.0f, -3.0f, -2.0f, 4F, 10F, 10F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        p_shell.addOrReplaceChild("shellRightThin", CubeListBuilder.create()
            .texOffs(80, 40).mirror(false).addBox(-12.0f, -3.0f, -5.0f, 4F, 10F, 3F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        p_shell.addOrReplaceChild("shellLeftThin", CubeListBuilder.create()
            .texOffs(80, 40).mirror(false).addBox(8.0f, -3.0f, -5.0f, 4F, 10F, 3F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_clawNobRight = p_shell.addOrReplaceChild("clawNobRight", CubeListBuilder.create()
            .texOffs(0, 10).mirror(false).addBox(-13.0f, 12.0f, -5.0f, 4F, 4F, 4F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.5948578f, 0.0F, 0.0F));
        PartDefinition p_clawArmRight = p_clawNobRight.addOrReplaceChild("clawArmRight", CubeListBuilder.create()
            .texOffs(48, 0).mirror(false).addBox(-12.0f, 16.0f, -3.0f, 2F, 8F, 2F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        p_clawArmRight.addOrReplaceChild("clawRightUpper", CubeListBuilder.create()
            .texOffs(0, 38).mirror(false).addBox(-16.0f, 24.0f, -3.0f, 5F, 7F, 5F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        p_clawArmRight.addOrReplaceChild("clawRightLower", CubeListBuilder.create()
            .texOffs(0, 52).mirror(false).addBox(-10.0f, 24.0f, -3.0f, 1F, 5F, 4F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_clawNobLeft = p_shell.addOrReplaceChild("clawNobLeft", CubeListBuilder.create()
            .texOffs(0, 10).mirror(false).addBox(8.0f, 12.0f, -5.0f, 4F, 4F, 4F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.5948578f, 0.0F, 0.0F));
        PartDefinition p_clawArmLeft = p_clawNobLeft.addOrReplaceChild("clawArmLeft", CubeListBuilder.create()
            .texOffs(48, 0).mirror(false).addBox(9.0f, 16.0f, -3.0f, 2F, 8F, 2F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        p_clawArmLeft.addOrReplaceChild("clawLeftUpper", CubeListBuilder.create()
            .texOffs(0, 38).mirror(false).addBox(10.0f, 24.0f, -3.0f, 5F, 7F, 5F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        p_clawArmLeft.addOrReplaceChild("clawLeftLower", CubeListBuilder.create()
            .texOffs(0, 52).mirror(false).addBox(8.0f, 24.0f, -3.0f, 1F, 5F, 4F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_legMR = p_shell.addOrReplaceChild("legMR", CubeListBuilder.create()
            .texOffs(0, 0).mirror(false).addBox(-18.0f, 0.0f, 4.0f, 6F, 2F, 2F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.067f));
        p_legMR.addOrReplaceChild("legTipMR", CubeListBuilder.create()
            .texOffs(0, 0).mirror(false).addBox(-22.0f, 0.0f, 4.0f, 4F, 1F, 1F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_legML = p_shell.addOrReplaceChild("legML", CubeListBuilder.create()
            .texOffs(0, 0).mirror(false).addBox(12.0f, 0.0f, 4.0f, 6F, 2F, 2F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.067f));
        p_legML.addOrReplaceChild("legTipML", CubeListBuilder.create()
            .texOffs(0, 0).mirror(false).addBox(18.0f, 0.0f, 4.0f, 4F, 1F, 1F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_legBL = p_shell.addOrReplaceChild("legBL", CubeListBuilder.create()
            .texOffs(0, 0).mirror(false).addBox(14.0f, 0.0f, 1.0f, 6F, 2F, 2F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7346075f));
        p_legBL.addOrReplaceChild("legTipBL", CubeListBuilder.create()
            .texOffs(0, 0).mirror(false).addBox(20.0f, 0.0f, 1.0f, 4F, 1F, 1F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_legBR = p_shell.addOrReplaceChild("legBR", CubeListBuilder.create()
            .texOffs(0, 0).mirror(false).addBox(-20.0f, 0.0f, 1.0f, 6F, 2F, 2F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7346075f));
        p_legBR.addOrReplaceChild("legTipBR", CubeListBuilder.create()
            .texOffs(0, 0).mirror(false).addBox(-24.0f, 0.0f, 1.0f, 4F, 1F, 1F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_legUL = p_shell.addOrReplaceChild("legUL", CubeListBuilder.create()
            .texOffs(0, 0).mirror(false).addBox(11.0f, 0.0f, -1.0f, 6F, 2F, 2F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.2346075f));
        p_legUL.addOrReplaceChild("legTipUL", CubeListBuilder.create()
            .texOffs(0, 0).mirror(false).addBox(17.0f, 0.0f, -1.0f, 4F, 1F, 1F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        PartDefinition p_legUR = p_shell.addOrReplaceChild("legUR", CubeListBuilder.create()
            .texOffs(0, 0).mirror(false).addBox(-17.0f, 0.0f, -1.0f, 6F, 2F, 2F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.2346075f));
        p_legUR.addOrReplaceChild("legTipUR", CubeListBuilder.create()
            .texOffs(0, 0).mirror(false).addBox(-21.0f, 0.0f, -1.0f, 4F, 1F, 1F),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }
}
