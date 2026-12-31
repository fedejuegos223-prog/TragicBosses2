package com.tragicbosses;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.PlayLevelSoundEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.util.ObfuscationReflectionHelper;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent;

/** Voces originales de los jefes: reemplazan las de vanilla sin tocar sus clases. */
@Mod.EventBusSubscriber(modid = TragicBosses.ID)
public class BossVoices {
    private static final Map<String, SoundEvent> SOUNDS = new HashMap<>();
    private static final String[] NAMES = {"boss.aegar.living", "boss.aegar.fury_living", "boss.aegar.hurt", "boss.aegar.fury_hurt", "boss.aegar.death", "boss.apis.living", "boss.apis.death", "boss.claymation.living", "boss.claymation.hurt", "boss.empariah.living", "boss.empariah.hurt", "boss.empariah.death", "boss.polaris.living", "boss.polaris.death", "boss.kitsune.living", "boss.kitsune.hurt", "boss.kitsune.death", "boss.skultar.living", "boss.timecontroller.living", "boss.timecontroller.hurt", "boss.timecontroller.death", "boss.enyvil.living", "boss.enyvil.hurt", "boss.enyvil.death", "boss.overlordcocoon.living", "boss.overlordcocoon.hurt", "boss.overlordcocoon.death", "boss.overlordcombat.living", "boss.overlordcombat.hurt", "boss.overlordcombat.death", "boss.overlordcore.living", "boss.overlordcore.hurt", "boss.overlordcore.death"};

    private static final Method AMBIENT = ObfuscationReflectionHelper.findMethod(Mob.class, "m_7515_");
    private static final Method HURT = ObfuscationReflectionHelper.findMethod(LivingEntity.class, "m_7975_", DamageSource.class);
    private static final Method DEATH = ObfuscationReflectionHelper.findMethod(LivingEntity.class, "m_5592_");

    @Mod.EventBusSubscriber(modid = TragicBosses.ID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class Registration {
        @SubscribeEvent
        public static void register(RegisterEvent event) {
            event.register(ForgeRegistries.Keys.SOUND_EVENTS, helper -> {
                for (String name : NAMES) {
                    ResourceLocation id = new ResourceLocation(TragicBosses.ID, name);
                    SoundEvent sound = new SoundEvent(id);
                    SOUNDS.put(name, sound);
                    helper.register(id, sound);
                }
            });
        }
    }

    /** Nombre del jefe en sounds.json, o null si no es un jefe. */
    private static String boss(LivingEntity e) {
        ResourceLocation id = ForgeRegistries.ENTITY_TYPES.getKey(e.getType());
        if (!(e instanceof Mob) || id == null || !id.getNamespace().equals(TragicBosses.ID)) return null;
        return switch (id.getPath()) {
            case "aegar", "apis", "claymation", "empariah", "polaris", "skultar", "enyvil" -> id.getPath();
            case "kitsunakuma" -> "kitsune";
            case "time_controller" -> "timecontroller";
            case "overlord" -> "overlord" + switch (phase(e)) {
                case 0 -> "cocoon";
                case 1 -> "combat";
                default -> "core";
            };
            default -> null;
        };
    }

    private static int phase(LivingEntity e) {
        try {
            return (int) e.getClass().getMethod("phase").invoke(e);
        } catch (ReflectiveOperationException ex) {
            return 1;
        }
    }

    private static SoundEvent voice(LivingEntity e, String boss, String kind) {
        boolean fury = e.getHealth() <= e.getMaxHealth() / 2F;
        if (boss.equals("aegar") && fury && kind.equals("living")) kind = "fury_living";
        if (boss.equals("aegar") && fury && kind.equals("hurt")) kind = "fury_hurt";
        return SOUNDS.get("boss." + boss + "." + kind);
    }

    @SubscribeEvent
    public static void replace(PlayLevelSoundEvent.AtPosition event) {
        if (event.getSound() == null) return;
        Vec3 p = event.getPosition();
        for (LivingEntity e : event.getLevel().getEntitiesOfClass(LivingEntity.class, new AABB(p, p).inflate(0.1),
                e -> e.position().distanceToSqr(p) < 0.01)) {
            String boss = boss(e);
            if (boss == null) continue;
            String kind;
            try {
                if (event.getSound() == DEATH.invoke(e)) kind = "death";
                else if (event.getSound() == HURT.invoke(e, DamageSource.GENERIC)) kind = "hurt";
                else if (event.getSound() == AMBIENT.invoke(e)) kind = "living";
                else continue;
            } catch (ReflectiveOperationException ex) {
                continue;
            }
            SoundEvent mine = voice(e, boss, kind);
            if (mine != null) event.setSound(mine);
            return;
        }
    }

    /** Para los jefes que no tenían gruñido propio. */
    @SubscribeEvent
    public static void idle(LivingEvent.LivingTickEvent event) {
        LivingEntity e = event.getEntity();
        if (e.level.isClientSide || !e.isAlive() || e.tickCount % 200 != 100) return;
        String boss = boss(e);
        if (boss == null) return;
        try {
            if (AMBIENT.invoke(e) != null) return;
        } catch (ReflectiveOperationException ex) {
            return;
        }
        SoundEvent mine = voice(e, boss, "living");
        if (mine != null) e.level.playSound(null, e.getX(), e.getY(), e.getZ(), mine, SoundSource.HOSTILE, 2F, 1F);
    }
}
