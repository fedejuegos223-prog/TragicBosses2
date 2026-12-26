package com.tragicbosses;

import java.util.function.Consumer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

public class BossArmorItem extends ArmorItem {
    private final String set;

    public BossArmorItem(String set, ArmorMaterial material, EquipmentSlot slot, Item.Properties properties) {
        super(material, slot, properties);
        this.set = set;
    }

    @Override public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
        return TragicBosses.ID + ":textures/models/armor/" + set + "_3d.png";
    }

    @Override public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            @Override
            public HumanoidModel<?> getHumanoidArmorModel(LivingEntity entity, ItemStack stack, EquipmentSlot armorSlot, HumanoidModel<?> original) {
                return ArmorShapes.get(set, armorSlot);
            }
        });
    }
}
