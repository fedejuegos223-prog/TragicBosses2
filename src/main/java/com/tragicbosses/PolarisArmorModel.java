package com.tragicbosses;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.LivingEntity;

/** Hace girar la aureola del casco y los cristales de la pechera. */
public class PolarisArmorModel extends HumanoidModel<LivingEntity> {
    public PolarisArmorModel(ModelPart root) {
        super(root);
    }

    @Override
    public void renderToBuffer(PoseStack pose, VertexConsumer buffer, int light, int overlay, float r, float g, float b, float a) {
        float time = (System.currentTimeMillis() % 100000L) / 1000F;
        head.getChild("halo").zRot = time * 0.8F;
        body.getChild("orbit").yRot = time * 1.2F;
        super.renderToBuffer(pose, buffer, light, overlay, r, g, b, a);
    }
}
