package com.tragicbosses;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent;

/** Registro propio de Skultar: no toca las clases de los otros jefes. */
@Mod.EventBusSubscriber(modid = TragicBosses.ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class SkultarRegistry {
    public static EntityType<SkultarEntity> SKULTAR;
    public static EntityType<SkultarFx> FX;
    public static Item HEART, HELMET, CHESTPLATE, LEGGINGS, BOOTS, EGG;

    private static ResourceLocation id(String name) { return new ResourceLocation(TragicBosses.ID, name); }

    private static Item armor(EquipmentSlot slot) {
        return new BossArmorItem("skultar", SkultarArmor.INSTANCE, slot,
                new Item.Properties().tab(CreativeModeTab.TAB_COMBAT).rarity(Rarity.EPIC).fireResistant());
    }

    @SubscribeEvent
    public static void register(RegisterEvent event) {
        event.register(ForgeRegistries.Keys.ITEMS, helper -> {
            HEART = new Item(new Item.Properties().tab(CreativeModeTab.TAB_MISC).rarity(Rarity.EPIC).fireResistant());
            HELMET = armor(EquipmentSlot.HEAD);
            CHESTPLATE = armor(EquipmentSlot.CHEST);
            LEGGINGS = armor(EquipmentSlot.LEGS);
            BOOTS = armor(EquipmentSlot.FEET);
            EGG = new ForgeSpawnEggItem(() -> SKULTAR, 0xD8D0B8, 0x9A1018, new Item.Properties().tab(CreativeModeTab.TAB_MISC));
            helper.register(id("skultar_heart"), HEART);
            helper.register(id("skultar_helmet"), HELMET);
            helper.register(id("skultar_chestplate"), CHESTPLATE);
            helper.register(id("skultar_leggings"), LEGGINGS);
            helper.register(id("skultar_boots"), BOOTS);
            helper.register(id("skultar_spawn_egg"), EGG);
        });
        event.register(ForgeRegistries.Keys.ENTITY_TYPES, helper -> {
            SKULTAR = EntityType.Builder.of(SkultarEntity::new, MobCategory.MONSTER)
                    .sized(1.6F, 3.6F).fireImmune().clientTrackingRange(10).build("skultar");
            FX = EntityType.Builder.<SkultarFx>of(SkultarFx::new, MobCategory.MISC)
                    .sized(0.8F, 0.8F).clientTrackingRange(8).updateInterval(1).noSave().build("skultar_fx");
            helper.register(id("skultar"), SKULTAR);
            helper.register(id("skultar_fx"), FX);
        });
    }

    @SubscribeEvent
    public static void attributes(EntityAttributeCreationEvent event) {
        event.put(SKULTAR, SkultarEntity.attributes().build());
    }
}
