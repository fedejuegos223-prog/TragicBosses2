package com.tragicbosses.apis;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent;

/** Registra a Apis por su cuenta, sin tocar el código de Aegar. */
@Mod.EventBusSubscriber(modid = ApisRegistry.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ApisRegistry {
    public static final String MODID = "tragicbosses";
    public static EntityType<ApisEntity> APIS;
    public static EntityType<SolarBomb> SOLAR_BOMB;

    public static Item HEART, HELMET, CHESTPLATE, LEGGINGS, BOOTS;

    private static Item.Properties epic(CreativeModeTab tab) {
        return new Item.Properties().tab(tab).rarity(Rarity.EPIC).fireResistant();
    }

    private static Item armor(EquipmentSlot slot) {
        return new com.tragicbosses.BossArmorItem("apis", ApisArmor.INSTANCE, slot, epic(CreativeModeTab.TAB_COMBAT));
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(MODID, path);
    }

    @SubscribeEvent
    public static void register(RegisterEvent event) {
        event.register(ForgeRegistries.Keys.ITEMS, helper -> helper.register(id("apis_spawn_egg"),
                new ForgeSpawnEggItem(() -> APIS, 0x6B1F0E, 0xF2A21C,
                        new Item.Properties().tab(CreativeModeTab.TAB_MISC))));
        event.register(ForgeRegistries.Keys.ITEMS, helper -> {
            HEART = new Item(epic(CreativeModeTab.TAB_MISC));
            HELMET = armor(EquipmentSlot.HEAD);
            CHESTPLATE = armor(EquipmentSlot.CHEST);
            LEGGINGS = armor(EquipmentSlot.LEGS);
            BOOTS = armor(EquipmentSlot.FEET);
            helper.register(id("apis_heart"), HEART);
            helper.register(id("apis_helmet"), HELMET);
            helper.register(id("apis_chestplate"), CHESTPLATE);
            helper.register(id("apis_leggings"), LEGGINGS);
            helper.register(id("apis_boots"), BOOTS);
        });
        event.register(ForgeRegistries.Keys.ENTITY_TYPES, helper -> {
            APIS = EntityType.Builder.of(ApisEntity::new, MobCategory.MONSTER)
                    .sized(1.385F, 3.325F).fireImmune().clientTrackingRange(10).build("apis");
            SOLAR_BOMB = EntityType.Builder.<SolarBomb>of(SolarBomb::new, MobCategory.MISC)
                    .sized(0.325F, 0.325F).fireImmune().clientTrackingRange(8).updateInterval(2).build("solar_bomb");
            helper.register(id("apis"), APIS);
            helper.register(id("solar_bomb"), SOLAR_BOMB);
        });
    }

    @SubscribeEvent
    public static void attributes(EntityAttributeCreationEvent event) {
        event.put(APIS, ApisEntity.attributes().build());
    }
}
