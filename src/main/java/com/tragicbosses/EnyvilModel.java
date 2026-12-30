package com.tragicbosses;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Modelo original de Enyvil, animado. */
public class EnyvilModel extends EntityModel<EnyvilEntity> {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(new ResourceLocation(TragicBosses.ID, "enyvil"), "main");
    private static final String[] LEGS = {"legUR", "legMR", "legBR", "legUL", "legML", "legBL"};
    private final ModelPart root;

    public EnyvilModel(ModelPart root) {
        this.root = root;
    }

    @Override
    public void setupAnim(EnyvilEntity e, float swing, float amount, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        ModelPart shell = root.getChild("shell");
        shell.y += Mth.sin(age * 0.08F) * 1.5F;
        ModelPart eye = shell.getChild("eye");
        eye.yRot = yaw / 57.2958F * 0.5F;
        eye.xRot = pitch / 57.2958F * 0.5F;
        for (int i = 0; i < LEGS.length; i++) {
            shell.getChild(LEGS[i]).zRot += Mth.sin(age * 0.2F + i) * 0.12F;
        }
        float claw = Mth.sin(age * 0.1F) * 0.12F;
        if (e.attackTicks() > 0) claw = -Mth.sin((20 - e.attackTicks()) / 20F * (float) Math.PI);
        if (e.action() != 0) claw = -0.5F + Mth.sin(age * 0.6F) * 0.2F;
        shell.getChild("clawNobRight").xRot += claw;
        shell.getChild("clawNobLeft").xRot += claw;
        if (e.deathTime > 0) {
            float d = Math.min(1F, e.deathTime / 160F) * 12F;
            shell.getChild("shellTop").y -= d;
            shell.getChild("shellBottom").y += d;
            shell.getChild("shellBack").z += d;
            shell.getChild("shellLeftThickness").x += d;
            shell.getChild("shellRightThickness").x -= d;
            shell.getChild("clawNobRight").x -= d;
            shell.getChild("clawNobLeft").x += d;
        }
    }

    @Override
    public void renderToBuffer(PoseStack pose, VertexConsumer buffer, int light, int overlay, float r, float g, float b, float a) {
        root.render(pose, buffer, light, overlay, r, g, b, a);
    }
}
