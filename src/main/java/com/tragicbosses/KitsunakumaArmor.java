package com.tragicbosses;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

public class KitsunakumaArmor implements ArmorMaterial {
    public static final KitsunakumaArmor INSTANCE = new KitsunakumaArmor();
    @Override public int getDurabilityForSlot(EquipmentSlot s) {
        return s == EquipmentSlot.HEAD ? 407 : s == EquipmentSlot.CHEST ? 592 : s == EquipmentSlot.LEGS ? 555 : 481;
    }
    @Override public int getDefenseForSlot(EquipmentSlot s) {
        return s == EquipmentSlot.CHEST ? 8 : s == EquipmentSlot.LEGS ? 6 : 3;
    }
    @Override public int getEnchantmentValue() { return 15; }
    @Override public SoundEvent getEquipSound() { return SoundEvents.ARMOR_EQUIP_NETHERITE; }
    @Override public Ingredient getRepairIngredient() { return Ingredient.of(Items.NETHERITE_INGOT); }
    @Override public String getName() { return "tragicbosses:kitsunakuma"; }
    @Override public float getToughness() { return 3.0F; }
    @Override public float getKnockbackResistance() { return 0.1F; }
}
