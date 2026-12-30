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

/** Modelo original de TragicMC 2: cubos flotantes alrededor de un centro. */
public class TimeModel extends EntityModel<TimeEntity> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(new ResourceLocation(TragicBosses.ID, "time_controller"), "main");
    private static final float[][] CENTERS = {{0.0F, 0.0F, 0.0F}, {-10.0F, -8.0F, -11.0F}, {-12.0F, -17.0F, 7.0F}, {-9.0F, 11.0F, 0.0F}, {0.0F, -13.0F, 0.0F}, {0.0F, -7.0F, 14.0F}, {0.0F, 1.0F, -19.0F}, {0.0F, 0.0F, 0.0F}, {0.0F, 0.0F, 0.0F}, {0.0F, 0.0F, 2.0F}, {6.0F, 5.0F, -4.0F}, {0.0F, 0.0F, 0.0F}, {4.0F, 9.0F, 2.0F}, {3.0F, -27.0F, 3.0F}, {3.0F, 12.0F, -20.0F}, {-13.0F, 3.0F, 3.0F}, {15.0F, 3.0F, 3.0F}};
    private final ModelPart root, center;
    private final ModelPart[] cubes = new ModelPart[17];

    public TimeModel(ModelPart root) {
        this.root = root;
        center = root.getChild("center");
        for (int i = 0; i < cubes.length; i++) cubes[i] = center.getChild("cube" + i);
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition center = mesh.getRoot().addOrReplaceChild("center", CubeListBuilder.create(), PartPose.offset(0, -7, 0));
        center.addOrReplaceChild("cube0", CubeListBuilder.create().texOffs(0, 0).addBox(-3F, -3F, -3F, 6, 6, 6), PartPose.ZERO);
        center.addOrReplaceChild("cube1", CubeListBuilder.create().texOffs(0, 0).addBox(-14F, -12F, -15F, 8, 8, 8), PartPose.ZERO);
        center.addOrReplaceChild("cube2", CubeListBuilder.create().texOffs(0, 0).addBox(-15F, -20F, 4F, 6, 6, 6), PartPose.ZERO);
        center.addOrReplaceChild("cube3", CubeListBuilder.create().texOffs(0, 0).addBox(-12F, 8F, -3F, 6, 6, 6), PartPose.ZERO);
        center.addOrReplaceChild("cube4", CubeListBuilder.create().texOffs(0, 0).addBox(-3F, -16F, -3F, 6, 6, 6), PartPose.ZERO);
        center.addOrReplaceChild("cube5", CubeListBuilder.create().texOffs(0, 0).addBox(-2F, -12F, 12F, 4, 10, 4), PartPose.ZERO);
        center.addOrReplaceChild("cube6", CubeListBuilder.create().texOffs(0, 0).addBox(-2F, -7F, -21F, 4, 16, 4), PartPose.ZERO);
        center.addOrReplaceChild("cube7", CubeListBuilder.create().texOffs(0, 0).addBox(-2F, -5F, -2F, 4, 10, 4), PartPose.ZERO);
        center.addOrReplaceChild("cube8", CubeListBuilder.create().texOffs(0, 0).addBox(-2F, -8F, -2F, 4, 16, 4), PartPose.ZERO);
        center.addOrReplaceChild("cube9", CubeListBuilder.create().texOffs(0, 0).addBox(-3F, -3F, -1F, 6, 6, 6), PartPose.ZERO);
        center.addOrReplaceChild("cube10", CubeListBuilder.create().texOffs(0, 0).addBox(3F, 2F, -7F, 6, 6, 6), PartPose.ZERO);
        center.addOrReplaceChild("cube11", CubeListBuilder.create().texOffs(0, 0).addBox(-3F, -3F, -3F, 6, 6, 6), PartPose.ZERO);
        center.addOrReplaceChild("cube12", CubeListBuilder.create().texOffs(0, 0).addBox(1F, 6F, -1F, 6, 6, 6), PartPose.ZERO);
        center.addOrReplaceChild("cube13", CubeListBuilder.create().texOffs(0, 0).addBox(0F, -30F, 0F, 6, 6, 6), PartPose.ZERO);
        center.addOrReplaceChild("cube14", CubeListBuilder.create().texOffs(0, 0).addBox(0F, 9F, -23F, 6, 6, 6), PartPose.ZERO);
        center.addOrReplaceChild("cube15", CubeListBuilder.create().texOffs(0, 0).addBox(-16F, 0F, 0F, 6, 6, 6), PartPose.ZERO);
        center.addOrReplaceChild("cube16", CubeListBuilder.create().texOffs(0, 0).addBox(12F, 0F, 0F, 6, 6, 6), PartPose.ZERO);
        return LayerDefinition.create(mesh, 64, 32);
    }

    private static float wave(float value, float period) {
        return (Math.abs(value % period - period * 0.5F) - period * 0.25F) / (period * 0.25F);
    }

    @Override
    public void setupAnim(TimeEntity e, float swing, float amount, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        center.xRot = wave(age, 120) * 0.05F;
        center.yRot = wave(age + 72, 120) * 0.25F;
        center.zRot = wave(age + 35, 120) * 0.05F;
        // algunos cubos se desacomodan a cada rato
        for (int i = 0; i < cubes.length; i++) {
            float phase = age * 0.35F + i * 2.4F;
            float jump = Math.max(0F, Mth.sin(age * 0.11F + i * 1.7F)) * 3F;
            cubes[i].x += Mth.cos(phase) * jump;
            cubes[i].y += Mth.sin(phase * 1.3F) * jump;
            cubes[i].z += Mth.sin(phase * 0.7F) * jump;
        }
        if (e.action() == TimeEntity.REWIND) {
            center.yRot = Mth.sin((float) Math.PI * wave(age, 10));
            center.xRot = Mth.sin((float) Math.PI * wave(age + 6, 10));
            center.zRot = Mth.sin((float) Math.PI * wave(age + 2, 10));
        } else if (e.action() == TimeEntity.BOMB) {
            center.y += wave(age, 30) * 11F;
            center.x += wave(age, 40) * 11F;
        } else if (e.action() == TimeEntity.HANDS) {
            center.yRot = wave(age, 20) * (float) Math.PI;
        }
        if (e.deathTime > 0) {
            float spread = Math.min(1F, e.deathTime / 160F) * 1.2F;
            for (int i = 0; i < cubes.length; i++) {
                cubes[i].x += CENTERS[i][0] * spread;
                cubes[i].y += CENTERS[i][1] * spread;
                cubes[i].z += CENTERS[i][2] * spread;
            }
        }
    }

    @Override
    public void renderToBuffer(PoseStack pose, VertexConsumer buffer, int light, int overlay, float r, float g, float b, float a) {
        root.render(pose, buffer, light, overlay, r, g, b, a);
    }
}
