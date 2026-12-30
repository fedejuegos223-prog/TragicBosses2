package com.tragicbosses;

import net.minecraft.core.NonNullList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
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

/** Registro propio de The Overlord: no toca las clases de los otros jefes. */
@Mod.EventBusSubscriber(modid = TragicBosses.ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class OverlordRegistry {
    public static EntityType<OverlordEntity> BOSS;
    public static EntityType<OverlordFx> FX;
    public static Item HEART, HELMET, CHESTPLATE, LEGGINGS, BOOTS, EGG;

    /** Pestaña exclusiva del mod: reúne todos sus objetos. */
    public static final CreativeModeTab TAB = new CreativeModeTab(TragicBosses.ID) {
        @Override public ItemStack makeIcon() { return new ItemStack(HEART); }

        @Override public void fillItemList(NonNullList<ItemStack> list) {
            ForgeRegistries.ITEMS.getKeys().stream()
                    .filter(key -> key.getNamespace().equals(TragicBosses.ID))
                    .sorted((a, b) -> order(a.getPath()).compareTo(order(b.getPath())))
                    .forEach(key -> list.add(new ItemStack(ForgeRegistries.ITEMS.getValue(key))));
        }
    };

    // primero los huevos, después los corazones y al final las armaduras por jefe
    private static String order(String name) {
        return (name.endsWith("_spawn_egg") ? "0" : name.endsWith("_heart") ? "1" : "2") + name;
    }

    private static ResourceLocation id(String name) { return new ResourceLocation(TragicBosses.ID, name); }

    private static Item armor(EquipmentSlot slot) {
        return new BossArmorItem("overlord", OverlordArmor.INSTANCE, slot,
                new Item.Properties().tab(TAB).rarity(Rarity.EPIC).fireResistant());
    }

    @SubscribeEvent
    public static void register(RegisterEvent event) {
        event.register(ForgeRegistries.Keys.ITEMS, helper -> {
            HEART = new Item(new Item.Properties().tab(TAB).rarity(Rarity.EPIC).fireResistant());
            HELMET = armor(EquipmentSlot.HEAD);
            CHESTPLATE = armor(EquipmentSlot.CHEST);
            LEGGINGS = armor(EquipmentSlot.LEGS);
            BOOTS = armor(EquipmentSlot.FEET);
            EGG = new ForgeSpawnEggItem(() -> BOSS, 0x0C0C12, 0x28C8E8, new Item.Properties().tab(TAB));
            helper.register(id("overlord_heart"), HEART);
            helper.register(id("overlord_helmet"), HELMET);
            helper.register(id("overlord_chestplate"), CHESTPLATE);
            helper.register(id("overlord_leggings"), LEGGINGS);
            helper.register(id("overlord_boots"), BOOTS);
            helper.register(id("overlord_spawn_egg"), EGG);
        });
        event.register(ForgeRegistries.Keys.ENTITY_TYPES, helper -> {
            BOSS = EntityType.Builder.of(OverlordEntity::new, MobCategory.MONSTER)
                    .sized(5.0F, 9.0F).fireImmune().clientTrackingRange(10).build("overlord");
            FX = EntityType.Builder.<OverlordFx>of(OverlordFx::new, MobCategory.MISC)
                    .sized(0.8F, 0.8F).clientTrackingRange(8).updateInterval(1).noSave().build("overlord_fx");
            helper.register(id("overlord"), BOSS);
            helper.register(id("overlord_fx"), FX);
        });
    }

    @SubscribeEvent
    public static void attributes(EntityAttributeCreationEvent event) {
        event.put(BOSS, OverlordEntity.attributes().build());
    }
}
