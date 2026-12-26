package com.tragicbosses.apis;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;

/** Animaciones portadas de ModelApis. */
public class ApisModel extends HierarchicalModel<ApisEntity> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ApisRegistry.id("apis"), "main");
    private final ModelPart root, head, rightArm, leftArm, rightLeg, leftLeg;

    public ApisModel(ModelPart root) {
        this.root = root;
        head = root.getChild("head");
        rightArm = root.getChild("rightArm");
        leftArm = root.getChild("leftArm");
        rightLeg = root.getChild("rightLeg");
        leftLeg = root.getChild("leftLeg");
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(ApisEntity apis, float swing, float amount, float age, float yaw, float pitch) {
        head.resetPose();
        rightArm.resetPose();
        leftArm.resetPose();
        rightLeg.resetPose();
        leftLeg.resetPose();
        head.yRot = yaw * ((float) Math.PI / 180F);
        rightLeg.y -= 1.6F;
        leftLeg.y -= 1.6F;

        int stomp = apis.stompTicks();
        if (stomp > 0) {
            float w = wave(stomp, 40F);
            head.xRot = 0.435F * w;
            rightArm.xRot = leftArm.xRot = 0.645F * w + 0.2115F;
            rightArm.zRot = -0.325F * w + 0.2112F;
            leftArm.zRot = 0.325F * w - 0.2112F;
            if (stomp >= 2 && stomp <= 22) {
                // Levanta la pierna izquierda antes del pisotón
                leftLeg.y += 1.6F + (0.125F * w - 0.2F) * 16F;
            }
        } else if (apis.attackAnim() > 0) {
            float w = wave(apis.attackAnim(), 10F);
            rightArm.xRot = 0.745F * w - 0.745F;
            rightArm.zRot = -0.425F * w + 0.425F;
        } else if (apis.chargeTicks() > 0) {
            rightArm.xRot = -0.556F;
            leftArm.xRot = -0.446F;
            head.xRot = 0.336F;
            rightArm.zRot = -0.246F;
            leftArm.zRot = 0.246F;
            leftLeg.xRot = 0.656F;
            rightLeg.xRot = -0.656F;
        } else {
            float walk = wave(swing, 13F) * amount;
            head.xRot = pitch * ((float) Math.PI / 180F);
            leftLeg.xRot = -1.5F * walk;
            rightLeg.xRot = 1.5F * walk;
            leftArm.xRot = 0.55F * walk;
            rightArm.xRot = -0.55F * walk;
            rightArm.zRot = 0.2112F;
            leftArm.zRot = -0.2112F;
            if (apis.hurtAnim() > 0) {
                float w = wave(apis.hurtAnim(), 10F);
                head.xRot = 0.135F * w - 0.135F;
                rightArm.xRot = leftArm.xRot = 0.145F * w - 0.145F;
                rightArm.zRot = -0.125F * w + 0.125F;
                leftArm.zRot = 0.125F * w - 0.125F;
            }
        }
        if (apis.deathTime > 0) {
            float d = Math.min(1F, apis.deathTime / 160F) * 12F;
            head.y -= d;
            rightArm.x -= d;
            leftArm.x += d;
            rightLeg.x -= d * 0.5F;
            leftLeg.x += d * 0.5F;
            rightLeg.y += d;
            leftLeg.y += d;
        }
    }

    /** Onda triangular entre -1 y 1. */
    private static float wave(float value, float period) {
        return (Math.abs(value % period - period * 0.5F) - period * 0.25F) / (period * 0.25F);
    }
}
