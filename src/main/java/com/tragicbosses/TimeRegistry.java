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

/** Registro propio de Time Controller: no toca las clases de los otros jefes. */
@Mod.EventBusSubscriber(modid = TragicBosses.ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class TimeRegistry {
    public static EntityType<TimeEntity> BOSS;
    public static EntityType<TimeFx> FX;
    public static Item HEART, HELMET, CHESTPLATE, LEGGINGS, BOOTS, EGG;

    private static ResourceLocation id(String name) { return new ResourceLocation(TragicBosses.ID, name); }

    private static Item armor(EquipmentSlot slot) {
        return new BossArmorItem("time_controller", TimeArmor.INSTANCE, slot,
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
            EGG = new ForgeSpawnEggItem(() -> BOSS, 0x2F7A48, 0x9CFF20, new Item.Properties().tab(CreativeModeTab.TAB_MISC));
            helper.register(id("time_controller_heart"), HEART);
            helper.register(id("time_controller_helmet"), HELMET);
            helper.register(id("time_controller_chestplate"), CHESTPLATE);
            helper.register(id("time_controller_leggings"), LEGGINGS);
            helper.register(id("time_controller_boots"), BOOTS);
            helper.register(id("time_controller_spawn_egg"), EGG);
        });
        event.register(ForgeRegistries.Keys.ENTITY_TYPES, helper -> {
            BOSS = EntityType.Builder.of(TimeEntity::new, MobCategory.MONSTER)
                    .sized(2.0F, 3.8F).fireImmune().clientTrackingRange(10).build("time_controller");
            FX = EntityType.Builder.<TimeFx>of(TimeFx::new, MobCategory.MISC)
                    .sized(0.8F, 0.8F).clientTrackingRange(8).updateInterval(1).noSave().build("time_fx");
            helper.register(id("time_controller"), BOSS);
            helper.register(id("time_fx"), FX);
        });
    }

    @SubscribeEvent
    public static void attributes(EntityAttributeCreationEvent event) {
        event.put(BOSS, TimeEntity.attributes().build());
    }
}
