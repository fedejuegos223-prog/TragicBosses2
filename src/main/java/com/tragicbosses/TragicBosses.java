package com.tragicbosses;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(TragicBosses.ID)
public class TragicBosses {
    public static final String ID = "tragicbosses";
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ID);
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, ID);

    public static final RegistryObject<EntityType<AegarEntity>> AEGAR = ENTITIES.register("aegar",
            () -> EntityType.Builder.of(AegarEntity::new, MobCategory.MONSTER)
                    .sized(2.2F, 4.75F).fireImmune().clientTrackingRange(10).build("aegar"));
    public static final RegistryObject<EntityType<CrystalMortar>> MORTAR = ENTITIES.register("crystal_mortar",
            () -> EntityType.Builder.<CrystalMortar>of(CrystalMortar::new, MobCategory.MISC)
                    .sized(1.0F, 1.0F).clientTrackingRange(8).updateInterval(2).build("crystal_mortar"));

    public static final RegistryObject<Item> AEGAR_HEART = ITEMS.register("aegar_heart",
            () -> new Item(new Item.Properties().tab(CreativeModeTab.TAB_MISC).rarity(Rarity.EPIC).fireResistant()));
    public static final RegistryObject<Item> AEGAR_EGG = ITEMS.register("aegar_spawn_egg",
            () -> new ForgeSpawnEggItem(AEGAR, 0x3A3A3A, 0x4CE070, new Item.Properties().tab(CreativeModeTab.TAB_MISC)));

    public static final RegistryObject<Item> HELMET = armor("aegar_helmet", EquipmentSlot.HEAD);
    public static final RegistryObject<Item> CHESTPLATE = armor("aegar_chestplate", EquipmentSlot.CHEST);
    public static final RegistryObject<Item> LEGGINGS = armor("aegar_leggings", EquipmentSlot.LEGS);
    public static final RegistryObject<Item> BOOTS = armor("aegar_boots", EquipmentSlot.FEET);

    private static RegistryObject<Item> armor(String name, EquipmentSlot slot) {
        return ITEMS.register(name, () -> new BossArmorItem("aegar", AegarArmor.INSTANCE, slot,
                new Item.Properties().tab(CreativeModeTab.TAB_COMBAT).rarity(Rarity.EPIC).fireResistant()));
    }

    public static final RegistryObject<EntityType<ClaymationEntity>> CLAYMATION = ENTITIES.register("claymation",
            () -> EntityType.Builder.of(ClaymationEntity::new, MobCategory.MONSTER)
                    .sized(1.9F, 3.3F).fireImmune().clientTrackingRange(10).build("claymation"));
    public static final RegistryObject<EntityType<MudBall>> MUD_BALL = ENTITIES.register("mud_ball",
            () -> EntityType.Builder.<MudBall>of(MudBall::new, MobCategory.MISC)
                    .sized(0.4F, 0.4F).clientTrackingRange(8).updateInterval(2).build("mud_ball"));
    public static final RegistryObject<Item> CLAY_EGG = ITEMS.register("claymation_spawn_egg",
            () -> new ForgeSpawnEggItem(CLAYMATION, 0x8A4B32, 0xE08A50, new Item.Properties().tab(CreativeModeTab.TAB_MISC)));
    public static final RegistryObject<Item> CLAY_HEART = ITEMS.register("claymation_heart",
            () -> new Item(new Item.Properties().tab(CreativeModeTab.TAB_MISC).rarity(Rarity.EPIC).fireResistant()));
    public static final RegistryObject<Item> CLAY_HELMET = clayArmor("claymation_helmet", EquipmentSlot.HEAD);
    public static final RegistryObject<Item> CLAY_CHESTPLATE = clayArmor("claymation_chestplate", EquipmentSlot.CHEST);
    public static final RegistryObject<Item> CLAY_LEGGINGS = clayArmor("claymation_leggings", EquipmentSlot.LEGS);
    public static final RegistryObject<Item> CLAY_BOOTS = clayArmor("claymation_boots", EquipmentSlot.FEET);

    private static RegistryObject<Item> clayArmor(String name, EquipmentSlot slot) {
        return ITEMS.register(name, () -> new BossArmorItem("claymation", ClayArmor.INSTANCE, slot,
                new Item.Properties().tab(CreativeModeTab.TAB_COMBAT).rarity(Rarity.EPIC).fireResistant()));
    }

    public static final RegistryObject<EntityType<EmpariahEntity>> EMPARIAH = ENTITIES.register("empariah",
            () -> EntityType.Builder.of(EmpariahEntity::new, MobCategory.MONSTER)
                    .sized(2.4F, 4.0F).fireImmune().clientTrackingRange(10).build("empariah"));
    public static final RegistryObject<Item> EMP_EGG = ITEMS.register("empariah_spawn_egg",
            () -> new ForgeSpawnEggItem(EMPARIAH, 0xE8F2FA, 0x5AC8F0, new Item.Properties().tab(CreativeModeTab.TAB_MISC)));
    public static final RegistryObject<Item> EMP_HEART = ITEMS.register("empariah_heart",
            () -> new Item(new Item.Properties().tab(CreativeModeTab.TAB_MISC).rarity(Rarity.EPIC).fireResistant()));
    public static final RegistryObject<Item> EMP_HELMET = empArmor("empariah_helmet", EquipmentSlot.HEAD);
    public static final RegistryObject<Item> EMP_CHESTPLATE = empArmor("empariah_chestplate", EquipmentSlot.CHEST);
    public static final RegistryObject<Item> EMP_LEGGINGS = empArmor("empariah_leggings", EquipmentSlot.LEGS);
    public static final RegistryObject<Item> EMP_BOOTS = empArmor("empariah_boots", EquipmentSlot.FEET);

    private static RegistryObject<Item> empArmor(String name, EquipmentSlot slot) {
        return ITEMS.register(name, () -> new BossArmorItem("empariah", EmpariahArmor.INSTANCE, slot,
                new Item.Properties().tab(CreativeModeTab.TAB_COMBAT).rarity(Rarity.EPIC).fireResistant()));
    }

    public static final RegistryObject<EntityType<IceShard>> ICE_SHARD = ENTITIES.register("ice_shard",
            () -> EntityType.Builder.<IceShard>of(IceShard::new, MobCategory.MISC)
                    .sized(0.8F, 2.4F).clientTrackingRange(8).updateInterval(20).noSave().build("ice_shard"));

    public static final RegistryObject<EntityType<PolarisEntity>> POLARIS = ENTITIES.register("polaris",
            () -> EntityType.Builder.of(PolarisEntity::new, MobCategory.MONSTER)
                    .sized(1.1F, 3.1F).fireImmune().clientTrackingRange(10).build("polaris"));
    public static final RegistryObject<EntityType<StarFx>> STAR_FX = ENTITIES.register("star_fx",
            () -> EntityType.Builder.<StarFx>of(StarFx::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F).clientTrackingRange(8).updateInterval(1).noSave().build("star_fx"));
    public static final RegistryObject<Item> POL_EGG = ITEMS.register("polaris_spawn_egg",
            () -> new ForgeSpawnEggItem(POLARIS, 0x14123A, 0x9A50F0, new Item.Properties().tab(CreativeModeTab.TAB_MISC)));
    public static final RegistryObject<Item> POL_HEART = ITEMS.register("polaris_heart",
            () -> new Item(new Item.Properties().tab(CreativeModeTab.TAB_MISC).rarity(Rarity.EPIC).fireResistant()));
    public static final RegistryObject<Item> POL_HELMET = polArmor("polaris_helmet", EquipmentSlot.HEAD);
    public static final RegistryObject<Item> POL_CHESTPLATE = polArmor("polaris_chestplate", EquipmentSlot.CHEST);
    public static final RegistryObject<Item> POL_LEGGINGS = polArmor("polaris_leggings", EquipmentSlot.LEGS);
    public static final RegistryObject<Item> POL_BOOTS = polArmor("polaris_boots", EquipmentSlot.FEET);

    private static RegistryObject<Item> polArmor(String name, EquipmentSlot slot) {
        return ITEMS.register(name, () -> new BossArmorItem("polaris", PolarisArmor.INSTANCE, slot,
                new Item.Properties().tab(CreativeModeTab.TAB_COMBAT).rarity(Rarity.EPIC).fireResistant()));
    }

    public static final RegistryObject<EntityType<KitsunakumaEntity>> KITSUNAKUMA = ENTITIES.register("kitsunakuma",
            () -> EntityType.Builder.of(KitsunakumaEntity::new, MobCategory.MONSTER)
                    .sized(1.4F, 2.8F).fireImmune().clientTrackingRange(10).build("kitsunakuma"));
    public static final RegistryObject<EntityType<DarkOrb>> DARK_ORB = ENTITIES.register("dark_orb",
            () -> EntityType.Builder.<DarkOrb>of(DarkOrb::new, MobCategory.MISC)
                    .sized(0.7F, 0.7F).clientTrackingRange(8).updateInterval(2).noSave().build("dark_orb"));
    public static final RegistryObject<Item> KIT_EGG = ITEMS.register("kitsunakuma_spawn_egg",
            () -> new ForgeSpawnEggItem(KITSUNAKUMA, 0xC42018, 0xF2E0B2, new Item.Properties().tab(CreativeModeTab.TAB_MISC)));
    public static final RegistryObject<Item> KIT_HEART = ITEMS.register("kitsunakuma_heart",
            () -> new Item(new Item.Properties().tab(CreativeModeTab.TAB_MISC).rarity(Rarity.EPIC).fireResistant()));
    public static final RegistryObject<Item> KIT_HELMET = kitArmor("kitsunakuma_helmet", EquipmentSlot.HEAD);
    public static final RegistryObject<Item> KIT_CHESTPLATE = kitArmor("kitsunakuma_chestplate", EquipmentSlot.CHEST);
    public static final RegistryObject<Item> KIT_LEGGINGS = kitArmor("kitsunakuma_leggings", EquipmentSlot.LEGS);
    public static final RegistryObject<Item> KIT_BOOTS = kitArmor("kitsunakuma_boots", EquipmentSlot.FEET);

    private static RegistryObject<Item> kitArmor(String name, EquipmentSlot slot) {
        return ITEMS.register(name, () -> new BossArmorItem("kitsunakuma", KitsunakumaArmor.INSTANCE, slot,
                new Item.Properties().tab(CreativeModeTab.TAB_COMBAT).rarity(Rarity.EPIC).fireResistant()));
    }

    public TragicBosses() {
        var bus = FMLJavaModLoadingContext.get().getModEventBus();
        ENTITIES.register(bus);
        ITEMS.register(bus);
        bus.addListener((EntityAttributeCreationEvent e) -> {
            e.put(AEGAR.get(), AegarEntity.attributes().build());
            e.put(CLAYMATION.get(), ClaymationEntity.attributes().build());
            e.put(EMPARIAH.get(), EmpariahEntity.attributes().build());
            e.put(POLARIS.get(), PolarisEntity.attributes().build());
            e.put(KITSUNAKUMA.get(), KitsunakumaEntity.attributes().build());
        });
    }
}
