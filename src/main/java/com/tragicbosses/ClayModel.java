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

/** Claymation como golem de arcilla: 3.3 bloques. */
public class ClayModel extends EntityModel<ClaymationEntity> {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(new ResourceLocation(TragicBosses.ID, "claymation"), "main");
    private final ModelPart root, head, body, rightArm, leftArm, rightLeg, leftLeg;

    public ClayModel(ModelPart root) {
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
        PartDefinition p_head = mesh.getRoot().addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6F, -8F, -7F, 12, 10, 10),
                PartPose.offsetAndRotation(0F, -18F, -5F, 0F, 0F, 0F));
        PartDefinition p_crown = p_head.addOrReplaceChild("crown", CubeListBuilder.create()
                .texOffs(44, 0).addBox(-6F, -11F, -5F, 2, 3, 2)
                .texOffs(52, 0).addBox(-1F, -12F, -5F, 2, 4, 2)
                .texOffs(60, 0).addBox(4F, -11F, -5F, 2, 3, 2),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition p_body = mesh.getRoot().addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-9F, -10F, -6F, 18, 10, 12),
                PartPose.offsetAndRotation(0F, 10F, 0F, 0F, 0F, 0F));
        PartDefinition p_chest = p_body.addOrReplaceChild("chest", CubeListBuilder.create()
                .texOffs(128, 0).addBox(-15F, -28F, -9F, 30, 18, 18),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition p_core = p_body.addOrReplaceChild("core", CubeListBuilder.create()
                .texOffs(224, 0).addBox(-4F, -23F, -10F, 8, 8, 1),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition p_right_arm = mesh.getRoot().addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-7F, -2F, -4F, 8, 18, 8)
                .texOffs(32, 36).addBox(-10F, 16F, -7F, 13, 15, 14),
                PartPose.offsetAndRotation(-16F, -14F, 0F, 0F, 0F, 0.06F));
        PartDefinition p_right_shoulder = p_right_arm.addOrReplaceChild("right_shoulder", CubeListBuilder.create()
                .texOffs(86, 36).addBox(-11F, -8F, -8F, 14, 11, 16),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition p_right_spike = p_right_shoulder.addOrReplaceChild("right_spike", CubeListBuilder.create()
                .texOffs(146, 36).addBox(-10F, -12F, -5F, 3, 4, 3)
                .texOffs(158, 36).addBox(-5F, -14F, 1F, 3, 6, 3),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition p_left_arm = mesh.getRoot().addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(170, 36).addBox(-1F, -2F, -4F, 8, 18, 8)
                .texOffs(202, 36).addBox(-3F, 16F, -7F, 13, 15, 14),
                PartPose.offsetAndRotation(16F, -14F, 0F, 0F, 0F, -0.06F));
        PartDefinition p_left_shoulder = p_left_arm.addOrReplaceChild("left_shoulder", CubeListBuilder.create()
                .texOffs(0, 65).addBox(-3F, -8F, -8F, 14, 11, 16),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition p_left_spike = p_left_shoulder.addOrReplaceChild("left_spike", CubeListBuilder.create()
                .texOffs(60, 65).addBox(7F, -12F, -5F, 3, 4, 3)
                .texOffs(72, 65).addBox(2F, -14F, 1F, 3, 6, 3),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition p_right_leg = mesh.getRoot().addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(84, 65).addBox(-5F, 0F, -5F, 10, 14, 10),
                PartPose.offsetAndRotation(-7F, 10F, 0F, 0F, 0F, 0F));
        PartDefinition p_left_leg = mesh.getRoot().addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(124, 65).addBox(-5F, 0F, -5F, 10, 14, 10),
                PartPose.offsetAndRotation(7F, 10F, 0F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public void setupAnim(ClaymationEntity e, float swing, float amount, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        head.yRot = yaw / 57.2958F;
        head.xRot = pitch / 57.2958F;
        float walk = Mth.cos(swing * 0.5F) * Math.min(1F, amount * 2F);
        leftLeg.xRot = -walk * 0.6F;
        rightLeg.xRot = walk * 0.6F;
        leftArm.xRot = walk * 0.45F;
        rightArm.xRot = -walk * 0.45F;
        float breath = Mth.sin(age * 0.06F);
        head.y += breath * 0.6F;
        rightArm.y += breath * 0.5F;
        leftArm.y += breath * 0.5F;

        if (e.attackTicks() > 0) {
            rightArm.xRot = -2.0F * Mth.sin((20 - e.attackTicks()) / 20F * (float) Math.PI);
        }
        if (e.action() == ClaymationEntity.MUD) {
            float t = (24 - e.actionTicks()) / 24F;
            rightArm.xRot = t < 0.5F ? 1.2F * t * 2F : 1.2F - 3.4F * (t - 0.5F) * 2F;
        } else if (e.action() == ClaymationEntity.TRAP) {
            rightArm.xRot = leftArm.xRot = -1.3F;
            rightArm.yRot = -0.35F;
            leftArm.yRot = 0.35F;
            head.xRot = 0.3F;
        } else if (e.action() == ClaymationEntity.REMOLD) {
            float shake = Mth.sin(age * 1.8F) * 0.06F;
            rightArm.xRot = leftArm.xRot = -0.9F;
            rightArm.zRot = -0.35F + shake;
            leftArm.zRot = 0.35F - shake;
            head.xRot = 0.5F;
        }
        if (e.deathTime > 0) {
            float d = Math.min(1F, e.deathTime / 160F) * 12F;
            head.y -= d;
            rightArm.x -= d;
            leftArm.x += d;
            rightLeg.x -= d * 0.5F;
            leftLeg.x += d * 0.5F;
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
