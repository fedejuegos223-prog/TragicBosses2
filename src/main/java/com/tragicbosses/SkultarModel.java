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

public class SkultarModel extends EntityModel<SkultarEntity> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(new ResourceLocation(TragicBosses.ID, "skultar"), "main");
    private final ModelPart root, head, body, rightArm, leftArm, rightLeg, leftLeg, cape;

    public SkultarModel(ModelPart root) {
        this.root = root;
        head = root.getChild("head");
        body = root.getChild("body");
        rightArm = root.getChild("right_arm");
        leftArm = root.getChild("left_arm");
        rightLeg = root.getChild("right_leg");
        leftLeg = root.getChild("left_leg");
        cape = root.getChild("cape");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition body = mesh.getRoot().addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, -18F, 0F));
        body.addOrReplaceChild("spine", CubeListBuilder.create().texOffs(58, 0).addBox(-2F, 0F, 0F, 4, 24, 4), PartPose.ZERO);
        body.addOrReplaceChild("hips", CubeListBuilder.create().texOffs(64, 66).addBox(-8F, 19F, -4F, 16, 5, 8), PartPose.ZERO);
        body.addOrReplaceChild("rib0", CubeListBuilder.create().texOffs(162, 66).addBox(-9F, 0F, -5F, 18, 2, 10), PartPose.ZERO);
        body.addOrReplaceChild("rib1", CubeListBuilder.create().texOffs(0, 80).addBox(-8F, 4F, -5F, 16, 2, 10), PartPose.ZERO);
        body.addOrReplaceChild("rib2", CubeListBuilder.create().texOffs(52, 80).addBox(-7F, 8F, -5F, 14, 2, 10), PartPose.ZERO);
        body.addOrReplaceChild("rib3", CubeListBuilder.create().texOffs(100, 80).addBox(-6F, 12F, -5F, 12, 2, 10), PartPose.ZERO);
        body.addOrReplaceChild("core", CubeListBuilder.create().texOffs(236, 80).addBox(-3F, 3F, -4F, 6, 7, 3), PartPose.ZERO);
        PartDefinition head = mesh.getRoot().addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0F, -18F, 0F));
        head.addOrReplaceChild("skull", CubeListBuilder.create().texOffs(74, 0).addBox(-6F, -12F, -7F, 12, 11, 11), PartPose.ZERO);
        head.addOrReplaceChild("horn_br", CubeListBuilder.create().texOffs(144, 80).addBox(-12F, -18F, -2F, 3, 9, 3), PartPose.ZERO);
        head.addOrReplaceChild("horn_bl", CubeListBuilder.create().texOffs(156, 80).addBox(9F, -18F, -2F, 3, 9, 3), PartPose.ZERO);
        head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(0, 92).addBox(-4F, -1F, -7F, 8, 3, 7), PartPose.ZERO);
        head.addOrReplaceChild("crown_m", CubeListBuilder.create().texOffs(54, 92).addBox(-1F, -18F, -5F, 2, 6, 2), PartPose.ZERO);
        head.addOrReplaceChild("horn_ar", CubeListBuilder.create().texOffs(62, 92).addBox(-11F, -9F, -2F, 5, 3, 3), PartPose.ZERO);
        head.addOrReplaceChild("spiker", CubeListBuilder.create().texOffs(78, 92).addBox(-5F, -16F, -5F, 2, 4, 2), PartPose.ZERO);
        head.addOrReplaceChild("horn_al", CubeListBuilder.create().texOffs(86, 92).addBox(6F, -9F, -2F, 5, 3, 3), PartPose.ZERO);
        head.addOrReplaceChild("spikel", CubeListBuilder.create().texOffs(102, 92).addBox(3F, -16F, -5F, 2, 4, 2), PartPose.ZERO);
        head.addOrReplaceChild("horn_cr", CubeListBuilder.create().texOffs(126, 92).addBox(-10F, -21F, -2F, 2, 3, 2), PartPose.ZERO);
        head.addOrReplaceChild("horn_cl", CubeListBuilder.create().texOffs(134, 92).addBox(8F, -21F, -2F, 2, 3, 2), PartPose.ZERO);
        PartDefinition right_arm = mesh.getRoot().addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset(-12F, -15F, 0F));
        right_arm.addOrReplaceChild("pauldron", CubeListBuilder.create().texOffs(120, 0).addBox(-7F, -6F, -6F, 11, 8, 12), PartPose.ZERO);
        right_arm.addOrReplaceChild("fore", CubeListBuilder.create().texOffs(212, 0).addBox(-5F, 16F, -3F, 6, 13, 6), PartPose.ZERO);
        right_arm.addOrReplaceChild("upper", CubeListBuilder.create().texOffs(24, 47).addBox(-4F, 2F, -2F, 4, 14, 4), PartPose.ZERO);
        right_arm.addOrReplaceChild("rag", CubeListBuilder.create().texOffs(82, 47).addBox(-6F, 2F, -5F, 8, 6, 10), PartPose.ZERO);
        right_arm.addOrReplaceChild("hand", CubeListBuilder.create().texOffs(168, 80).addBox(-5F, 29F, -3F, 6, 5, 6), PartPose.ZERO);
        right_arm.addOrReplaceChild("sp1", CubeListBuilder.create().texOffs(30, 92).addBox(-5F, -12F, -4F, 3, 6, 3), PartPose.ZERO);
        right_arm.addOrReplaceChild("sp2", CubeListBuilder.create().texOffs(110, 92).addBox(-7F, -10F, 2F, 2, 4, 2), PartPose.ZERO);
        PartDefinition left_arm = mesh.getRoot().addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset(12F, -15F, 0F));
        left_arm.addOrReplaceChild("pauldron", CubeListBuilder.create().texOffs(166, 0).addBox(-4F, -6F, -6F, 11, 8, 12), PartPose.ZERO);
        left_arm.addOrReplaceChild("fore", CubeListBuilder.create().texOffs(0, 47).addBox(-1F, 16F, -3F, 6, 13, 6), PartPose.ZERO);
        left_arm.addOrReplaceChild("upper", CubeListBuilder.create().texOffs(40, 47).addBox(0F, 2F, -2F, 4, 14, 4), PartPose.ZERO);
        left_arm.addOrReplaceChild("rag", CubeListBuilder.create().texOffs(118, 47).addBox(-2F, 2F, -5F, 8, 6, 10), PartPose.ZERO);
        left_arm.addOrReplaceChild("hand", CubeListBuilder.create().texOffs(192, 80).addBox(-1F, 29F, -3F, 6, 5, 6), PartPose.ZERO);
        left_arm.addOrReplaceChild("sp1", CubeListBuilder.create().texOffs(42, 92).addBox(2F, -12F, -4F, 3, 6, 3), PartPose.ZERO);
        left_arm.addOrReplaceChild("sp2", CubeListBuilder.create().texOffs(118, 92).addBox(5F, -10F, 2F, 2, 4, 2), PartPose.ZERO);
        PartDefinition right_leg = mesh.getRoot().addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.offset(-5F, 6F, 0F));
        right_leg.addOrReplaceChild("shin", CubeListBuilder.create().texOffs(154, 47).addBox(-3F, 9F, -3F, 6, 9, 6), PartPose.ZERO);
        right_leg.addOrReplaceChild("foot", CubeListBuilder.create().texOffs(202, 47).addBox(-4F, 15F, -7F, 8, 3, 11), PartPose.ZERO);
        right_leg.addOrReplaceChild("thigh", CubeListBuilder.create().texOffs(112, 66).addBox(-2F, 0F, -2F, 4, 9, 4), PartPose.ZERO);
        PartDefinition left_leg = mesh.getRoot().addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.offset(5F, 6F, 0F));
        left_leg.addOrReplaceChild("shin", CubeListBuilder.create().texOffs(178, 47).addBox(-3F, 9F, -3F, 6, 9, 6), PartPose.ZERO);
        left_leg.addOrReplaceChild("foot", CubeListBuilder.create().texOffs(0, 66).addBox(-4F, 15F, -7F, 8, 3, 11), PartPose.ZERO);
        left_leg.addOrReplaceChild("thigh", CubeListBuilder.create().texOffs(128, 66).addBox(-2F, 0F, -2F, 4, 9, 4), PartPose.ZERO);
        PartDefinition cape = mesh.getRoot().addOrReplaceChild("cape", CubeListBuilder.create(), PartPose.offset(0F, -17F, 6F));
        cape.addOrReplaceChild("cloth", CubeListBuilder.create().texOffs(8, 0).addBox(-12F, 0F, 0F, 24, 38, 1), PartPose.ZERO);
        // guadaña: el palo atraviesa la mano y la hoja cae hacia afuera
        PartDefinition scythe = right_arm.addOrReplaceChild("scythe", CubeListBuilder.create().texOffs(0, 200).addBox(-1F, -36F, -1F, 2, 44, 2),
                PartPose.offsetAndRotation(-2F, 31F, 0F, -0.1F, 0F, -0.32F));
        scythe.addOrReplaceChild("knot", CubeListBuilder.create().texOffs(75, 200).addBox(-2F, -2F, -2F, 4, 4, 4), PartPose.offset(0F, -35F, 0F));
        PartDefinition blade = scythe.addOrReplaceChild("blade", CubeListBuilder.create().texOffs(10, 200).addBox(-18F, -2F, -0.5F, 18, 6, 1),
                PartPose.offsetAndRotation(0F, -35F, 0F, 0F, 0F, -0.45F));
        blade.addOrReplaceChild("point", CubeListBuilder.create().texOffs(50, 200).addBox(-10F, 0F, -0.5F, 10, 3, 1),
                PartPose.offsetAndRotation(-17F, 0F, 0F, 0F, 0F, -0.45F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public void setupAnim(SkultarEntity e, float swing, float amount, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        head.yRot = yaw / 57.2958F;
        head.xRot = pitch / 57.2958F;
        float move = Math.min(1F, amount * 2F);
        float walk = Mth.cos(swing * 0.5F) * move;
        rightLeg.xRot = walk * 0.6F;
        leftLeg.xRot = -walk * 0.6F;
        leftArm.xRot = walk * 0.5F;
        rightArm.xRot = -0.25F;
        float breath = Mth.sin(age * 0.07F);
        body.y += breath * 0.5F;
        head.y += breath * 0.9F;
        leftArm.zRot = -0.08F - breath * 0.04F;
        rightArm.zRot = 0.1F;
        cape.xRot = 0.12F + move * 0.55F + Mth.sin(age * 0.1F) * 0.06F;

        if (e.attackTicks() > 0) {
            float t = Mth.sin((20 - e.attackTicks()) / 20F * (float) Math.PI);
            rightArm.xRot = -0.25F - 1.8F * t;
            body.yRot = 0.35F * t;
        }
        int t = e.actionTicks();
        if (e.action() == SkultarEntity.THROW) {
            rightArm.xRot = t > 12 ? -2.9F : -0.8F;
            body.yRot = t > 12 ? -0.4F : 0.35F;
        } else if (e.action() == SkultarEntity.REAP) {
            float p = t > 10 ? 1F : t / 10F;
            rightArm.xRot = -1.5F;
            rightArm.yRot = -1.4F + 2.8F * (1F - p);
            body.yRot = -0.6F + 1.2F * (1F - p);
        } else if (e.action() == SkultarEntity.SUMMON) {
            rightArm.xRot = leftArm.xRot = -2.7F;
            rightArm.zRot = 0.5F;
            leftArm.zRot = -0.5F;
            head.xRot = -0.5F;
        } else if (e.action() == SkultarEntity.DOOM) {
            leftArm.xRot = -1.55F;
            head.xRot += 0.15F;
        }
        if (e.isHyper()) {
            head.x += Mth.sin(age * 2F) * 0.25F;
            cape.xRot += 0.25F;
        }
        if (e.deathTime > 0) {
            float d = Math.min(1F, e.deathTime / 160F) * 14F;
            head.y -= d;
            rightArm.x -= d;
            leftArm.x += d;
            rightLeg.y += d;
            leftLeg.y += d;
            cape.z += d;
            body.yRot = e.deathTime * e.deathTime * 0.0008F;
        }
    }

    @Override
    public void renderToBuffer(PoseStack pose, VertexConsumer buffer, int light, int overlay, float r, float g, float b, float a) {
        root.render(pose, buffer, light, overlay, r, g, b, a);
    }
}
