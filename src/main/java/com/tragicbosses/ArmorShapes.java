package com.tragicbosses;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.EquipmentSlot;

/** Formas de las armaduras: coronas, cuernos, hombreras y aletas. Solo cliente. */
public final class ArmorShapes {
    private static final Map<String, HumanoidModel<net.minecraft.world.entity.LivingEntity>> CACHE = new HashMap<>();

    public static HumanoidModel<?> get(String set, EquipmentSlot slot) {
        return CACHE.computeIfAbsent(set + slot.getName(), k -> set.equals("polaris") ? new PolarisArmorModel(build(set, slot)) : new HumanoidModel<>(build(set, slot)));
    }

    private static void box(PartDefinition part, String name, float x, float y, float z, int w, int h, int d) {
        part.addOrReplaceChild(name, CubeListBuilder.create().texOffs(0, 40).addBox(x, y, z, w, h, d), PartPose.ZERO);
    }

    private static net.minecraft.client.model.geom.ModelPart build(String set, EquipmentSlot slot) {
        MeshDefinition mesh = HumanoidModel.createMesh(new CubeDeformation(slot == EquipmentSlot.LEGS ? 0.5F : 1.0F), 0.0F);
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);
        boolean apis = set.equals("apis"), aegar = set.equals("aegar"), frost = set.equals("empariah") || set.equals("polaris");
        boolean star = set.equals("polaris"), fox = set.equals("kitsunakuma");
        if (set.equals("time_controller")) {
            if (slot == EquipmentSlot.HEAD) {
                PartDefinition head = root.getChild("head");
                for (int i = -1; i <= 1; i++) box(head, "crown" + i, i * 3 - 1, -12, -5, 2, i == 0 ? 4 : 3, 2);
                box(head, "bit_a", -8, -11, 0, 2, 2, 2);
                box(head, "bit_b", 6, -12, 0, 2, 2, 2);
            }
            if (slot == EquipmentSlot.CHEST) {
                for (int s : new int[]{-1, 1}) {
                    PartDefinition arm = root.getChild(s < 0 ? "right_arm" : "left_arm");
                    box(arm, "shard", s < 0 ? -7 : 5, -6, -1, 2, 3, 2);
                    box(arm, "bit", s < 0 ? -9 : 7, -1, 0, 2, 2, 2);
                }
            }
        }
        if (set.equals("overlord")) {
            if (slot == EquipmentSlot.HEAD) {
                PartDefinition head = root.getChild("head");
                for (int i = -2; i <= 2; i++) box(head, "crest" + i, i * 2, -11 - (i % 2 == 0 ? 2 : 0), -2 + Math.abs(i), 1, 3, 1);
            }
            if (slot == EquipmentSlot.CHEST) {
                for (int s : new int[]{-1, 1}) {
                    PartDefinition arm = root.getChild(s < 0 ? "right_arm" : "left_arm");
                    for (int i = 0; i < 3; i++) box(arm, "spine" + i, s < 0 ? -7 : 5, -6 + i * 3, -2 + i, 2, 1, 1);
                }
            }
            if (slot == EquipmentSlot.LEGS || slot == EquipmentSlot.FEET) {
                for (int s : new int[]{-1, 1}) {
                    PartDefinition leg = root.getChild(s < 0 ? "right_leg" : "left_leg");
                    for (int i = 0; i < 2; i++) {
                        box(leg, "quill" + slot.getName() + i, s < 0 ? -4 : 3, (slot == EquipmentSlot.LEGS ? 1 : 7) + i * 3, 0, 1, 1, 2);
                    }
                }
            }
        }
        if (set.equals("enyvil")) {
            if (slot == EquipmentSlot.HEAD) {
                PartDefinition head = root.getChild("head");
                for (int s : new int[]{-1, 1}) {
                    box(head, "thorn_a" + s, s < 0 ? -7 : 5, -10, -2, 2, 4, 2);
                    box(head, "thorn_b" + s, s < 0 ? -4 : 2, -12, 1, 2, 3, 2);
                }
            }
            if (slot == EquipmentSlot.CHEST) {
                for (int s : new int[]{-1, 1}) {
                    PartDefinition arm = root.getChild(s < 0 ? "right_arm" : "left_arm");
                    box(arm, "thorn", s < 0 ? -7 : 5, -6, -1, 2, 4, 2);
                    box(arm, "thorn2", s < 0 ? -8 : 6, -1, -1, 2, 2, 2);
                }
            }
            if (slot == EquipmentSlot.FEET) {
                for (int s : new int[]{-1, 1}) {
                    PartDefinition leg = root.getChild(s < 0 ? "right_leg" : "left_leg");
                    for (int c = -2; c <= 1; c += 3) box(leg, "claw" + c, c, 11, -5, 1, 1, 2);
                }
            }
        }
        if (set.equals("skultar")) {
            if (slot == EquipmentSlot.HEAD) {
                PartDefinition head = root.getChild("head");
                for (int s : new int[]{-1, 1}) {
                    box(head, "horn_a" + s, s < 0 ? -8 : 5, -8, -2, 3, 2, 2);
                    box(head, "horn_b" + s, s < 0 ? -9 : 7, -13, -2, 2, 6, 2);
                    box(head, "crown" + s, s < 0 ? -4 : 3, -12, -4, 1, 3, 1);
                }
            }
            if (slot == EquipmentSlot.CHEST) {
                for (int s : new int[]{-1, 1}) {
                    PartDefinition arm = root.getChild(s < 0 ? "right_arm" : "left_arm");
                    box(arm, "bone_tip", s < 0 ? -7 : 5, -6, -1, 2, 4, 2);
                }
            }
            if (slot == EquipmentSlot.FEET) {
                for (int s : new int[]{-1, 1}) {
                    PartDefinition leg = root.getChild(s < 0 ? "right_leg" : "left_leg");
                    for (int c = -2; c <= 1; c += 3) box(leg, "claw" + c, c, 11, -5, 1, 1, 2);
                }
            }
        }
        if (fox && slot == EquipmentSlot.HEAD) {
            PartDefinition head = root.getChild("head");
            for (int s : new int[]{-1, 1}) {
                box(head, "ear_a" + s, s < 0 ? -5 : 2, -12, -2, 3, 3, 2);
                box(head, "ear_b" + s, s < 0 ? -5 : 3, -14, -2, 2, 2, 2);
            }
            box(head, "snout", -2, -3, -7, 4, 2, 2);
        } else if (slot == EquipmentSlot.HEAD) {
            PartDefinition head = root.getChild("head");
            if (apis) {
                for (int s : new int[]{-1, 1}) {
                    box(head, "horn_a" + s, s < 0 ? -8 : 5, -7, -2, 3, 2, 2);
                    box(head, "horn_b" + s, s < 0 ? -9 : 7, -11, -2, 2, 5, 2);
                    box(head, "horn_c" + s, s < 0 ? -8 : 7, -13, -2, 1, 2, 2);
                }
                box(head, "snout", -3, -3, -6, 6, 3, 1);
            } else {
                int tall = aegar || frost ? 4 : 2;
                box(head, "crest", -1, -10 - tall, -4, 2, tall + 1, 2);
                for (int s : new int[]{-1, 1}) {
                    box(head, "spike_a" + s, s < 0 ? -4 : 2, -9 - tall, -3, 2, tall, 2);
                    box(head, "spike_b" + s, s < 0 ? -6 : 4, -8 - tall, 0, 2, tall, 2);
                    box(head, "side" + s, s < 0 ? -7 : 5, -7, -3, 2, 3, 2);
                }
            }
        }
        if (slot == EquipmentSlot.CHEST) {
            for (int s : new int[]{-1, 1}) {
                PartDefinition arm = root.getChild(s < 0 ? "right_arm" : "left_arm");
                float x = s < 0 ? -5 : -1;
                box(arm, "pad", x, -4, -3, 6, 4, 6);
                if (apis || aegar || frost || fox) {
                    box(arm, "tip", s < 0 ? -6 : 4, -7, -1, 2, 4, 2);
                    box(arm, "tip2", s < 0 ? -3 : 1, -6, -1, 2, 2, 2);
                }
            }
        }
        if (slot == EquipmentSlot.FEET) {
            for (int s : new int[]{-1, 1}) {
                PartDefinition leg = root.getChild(s < 0 ? "right_leg" : "left_leg");
                box(leg, "cuff", s < 0 ? -4 : 2, 5, -1, 2, 3, 2);
                if (apis || aegar || frost) box(leg, "fin", s < 0 ? -5 : 4, 3, -1, 1, 3, 2);
                if (frost) {
                    box(leg, "toe_a", -2, 10, -5, 1, 2, 2);
                    box(leg, "toe_b", 1, 10, -5, 1, 2, 2);
                }
            }
        }
        if (fox && slot == EquipmentSlot.CHEST) {
            PartDefinition body = root.getChild("body");
            PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 40).addBox(-1.5F, -1, 0, 3, 10, 3),
                    PartPose.offsetAndRotation(0, 9, 3, 0.7F, 0, 0));
            box(tail, "tip", -2, 8, -0.5F, 4, 4, 4);
        }
        if (fox && slot == EquipmentSlot.FEET) {
            for (int s : new int[]{-1, 1}) {
                PartDefinition leg = root.getChild(s < 0 ? "right_leg" : "left_leg");
                for (int c = -2; c <= 1; c += 2) box(leg, "claw" + c, c, 11, -4, 1, 1, 2);
            }
        }
        PartDefinition halo = root.getChild("head").addOrReplaceChild("halo", CubeListBuilder.create(), PartPose.offset(0, -5, 7));
        if (star && slot == EquipmentSlot.HEAD) {
            box(halo, "up", -0.5F, -8, 0, 1, 3, 1);
            box(halo, "down", -0.5F, 5, 0, 1, 3, 1);
            box(halo, "left", 5, -0.5F, 0, 3, 1, 1);
            box(halo, "right", -8, -0.5F, 0, 3, 1, 1);
            for (int sx : new int[]{-1, 1}) {
                for (int sy : new int[]{-1, 1}) box(halo, "dot" + sx + sy, sx * 4 - 0.5F, sy * 4 - 0.5F, 0, 1, 1, 1);
            }
        }
        PartDefinition orbit = root.getChild("body").addOrReplaceChild("orbit", CubeListBuilder.create(), PartPose.ZERO);
        if (star && slot == EquipmentSlot.CHEST) {
            box(orbit, "a", -10, -3, 0, 1, 2, 1);
            box(orbit, "b", 9, -1, 0, 1, 2, 1);
            box(orbit, "c", 0, -2, 8, 1, 2, 1);
        }
        return LayerDefinition.create(mesh, 64, 64).bakeRoot();
    }
}
