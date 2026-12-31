package com.tragicbosses;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.level.ExplosionEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

/** Ajuste de dificultad de The Overlord: menos daño y más espera entre poderes. */
@Mod.EventBusSubscriber(modid = TragicBosses.ID)
public class OverlordBalance {
    private static boolean is(Entity e, String name) {
        if (e == null) return false;
        ResourceLocation id = ForgeRegistries.ENTITY_TYPES.getKey(e.getType());
        return id != null && id.getNamespace().equals(TragicBosses.ID) && id.getPath().equals(name);
    }

    private static int call(Entity e, String method) {
        for (Class<?> c = e.getClass(); c != null; c = c.getSuperclass()) {
            try {
                Method m = c.getDeclaredMethod(method);
                m.setAccessible(true);
                return (int) m.invoke(e);
            } catch (NoSuchMethodException ignored) {
                // se busca en la clase padre
            } catch (ReflectiveOperationException ex) {
                break;
            }
        }
        return -1;
    }

    @SubscribeEvent
    public static void damage(LivingHurtEvent event) {
        Entity direct = event.getSource().getDirectEntity();
        float factor = 1F;
        if (is(direct, "overlord_fx")) {
            int mode = call(direct, "mode");
            if (mode == 3) factor = 10F / 14F;      // mortero 14 -> 10
            else if (mode == 1) factor = 5F / 7F;   // anomalía 7 -> 5
        } else if (is(direct, "overlord") && event.getSource().getMsgId().equals("mob")) {
            int action = call(direct, "action");
            Difficulty d = event.getEntity().level.getDifficulty();
            float meleeFrom = d == Difficulty.HARD ? 33F : d == Difficulty.EASY ? 12F : 22F;
            if (action == 4) factor = 5F / 8F;                           // garfio 8 -> 5
            else if (action == 3 || event.getAmount() < meleeFrom) factor = 10F / 16F; // pulso 16 -> 10
            else factor = 18F / 28F;                                     // golpe 28 -> 18
        }
        if (factor != 1F) event.setAmount(event.getAmount() * factor);
    }

    /** La explosión del pulso queda solo como efecto visual. */
    @SubscribeEvent
    public static void explosion(ExplosionEvent.Detonate event) {
        if (is(event.getExplosion().getSourceMob(), "overlord")) {
            event.getAffectedEntities().clear();
            event.getAffectedBlocks().clear();
        }
    }

    /** Espera entre poderes: 3,5 s -> 5 s (en furia 2,3 s -> 3,5 s). */
    @SubscribeEvent
    public static void slower(LivingEvent.LivingTickEvent event) {
        LivingEntity e = event.getEntity();
        if (e.level.isClientSide || !is(e, "overlord")) return;
        try {
            Field field = e.getClass().getDeclaredField("cooldown");
            field.setAccessible(true);
            int now = field.getInt(e);
            int before = e.getPersistentData().getInt("tbCooldown");
            if (now > before && now == 70) now = 100;
            else if (now > before && now == 45) now = 70;
            field.setInt(e, now);
            e.getPersistentData().putInt("tbCooldown", now);
        } catch (ReflectiveOperationException ignored) {
            // si cambia el nombre del campo, queda la espera original
        }
    }
}
