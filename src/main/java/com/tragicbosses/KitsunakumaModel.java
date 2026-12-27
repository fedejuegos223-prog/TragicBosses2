package com.tragicbosses;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Zorro original con 4 colas; en furia despliega las 9. */
public class KitsunakumaModel extends EntityModel<KitsunakumaEntity> {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(new ResourceLocation(TragicBosses.ID, "kitsunakuma"), "main");
    private static final String[] BASE = {"tailFR", "tailMR", "tailML", "tailFL"};
    private static final String[] FURY = {"tailMid", "tailX1", "tailX2", "tailX3", "tailX4"};
    private final ModelPart root;

    public KitsunakumaModel(ModelPart root) {
        this.root = root;
    }

    private ModelPart part(String name) {
        return root.getChild(name);
    }

    @Override
    public void setupAnim(KitsunakumaEntity e, float swing, float amount, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        ModelPart head = part("head");
        head.yRot = yaw / 57.2958F;
        head.xRot = pitch / 57.2958F;
        float walk = Mth.cos(swing * 0.7F) * Math.min(1F, amount * 1.5F);
        part("leftLeg").xRot += -walk * 0.8F;
        part("rightLeg").xRot += walk * 0.8F;
        part("leftArm").xRot += walk * 0.6F;
        part("rightArm").xRot += -walk * 0.6F;

        int i = 0;
        for (String[] group : new String[][]{BASE, FURY}) {
            for (String name : group) {
                ModelPart tail = part(name);
                tail.visible = group == BASE || e.isHyper();
                tail.xRot += Mth.sin(age * 0.12F + i) * 0.12F;
                tail.zRot += Mth.cos(age * 0.1F + i * 1.7F) * 0.1F;
                tail.getChild("flame").visible = e.isHyper();
                i++;
            }
        }
        if (e.attackTicks() > 0) {
            part("rightArm").xRot = -2.2F * Mth.sin((20 - e.attackTicks()) / 20F * (float) Math.PI);
        }
        if (e.action() == KitsunakumaEntity.ORBS) {
            part("rightArm").xRot = -1.5F;
            part("leftArm").xRot = -1.5F;
        } else if (e.action() == KitsunakumaEntity.DIZZY) {
            head.xRot = -0.6F;
            head.zRot = Mth.sin(age * 0.8F) * 0.3F;
        }
        if (e.deathTime > 0) {
            float d = Math.min(1F, e.deathTime / 160F) * 10F;
            head.y -= d;
            part("leftLeg").x += d * 0.6F;
            part("rightLeg").x -= d * 0.6F;
            part("leftArm").x += d;
            part("rightArm").x -= d;
            for (String name : BASE) part(name).z += d;
            for (String name : FURY) part(name).y -= d * 0.5F;
        }
    }

    @Override
    public void renderToBuffer(PoseStack pose, VertexConsumer buffer, int light, int overlay, float r, float g, float b, float a) {
        root.render(pose, buffer, light, overlay, r, g, b, a);
    }
}
