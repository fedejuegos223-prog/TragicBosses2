package com.tragicbosses.apis;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

public enum ApisArmor implements ArmorMaterial {
    INSTANCE;

    @Override
    public int getDurabilityForSlot(EquipmentSlot slot) {
        return switch (slot) {
            case HEAD -> 407;
            case CHEST -> 592;
            case LEGS -> 555;
            default -> 481;
        };
    }

    @Override
    public int getDefenseForSlot(EquipmentSlot slot) {
        return switch (slot) {
            case CHEST -> 8;
            case LEGS -> 6;
            default -> 3;
        };
    }

    @Override
    public int getEnchantmentValue() { return 18; }

    @Override
    public SoundEvent getEquipSound() { return SoundEvents.ARMOR_EQUIP_NETHERITE; }

    @Override
    public Ingredient getRepairIngredient() { return Ingredient.of(Items.GOLD_INGOT); }

    @Override
    public String getName() { return "tragicbosses:apis"; }

    @Override
    public float getToughness() { return 2.0F; }

    @Override
    public float getKnockbackResistance() { return 0.05F; }
}
