package com.tragicbosses;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** "Detener el tiempo": el objetivo queda clavado y no puede atacar ni usar objetos. */
@Mod.EventBusSubscriber(modid = TragicBosses.ID)
public class TimeStop {
    private record Frozen(Vec3 pos, long until) {}
    private static final Map<UUID, Frozen> FROZEN = new HashMap<>();

    public static void freeze(LivingEntity target, int ticks) {
        FROZEN.put(target.getUUID(), new Frozen(target.position(), target.level.getGameTime() + ticks));
        if (target instanceof Player player) {
            player.displayClientMessage(Component.translatable("message.tragicbosses.time_stop"), true);
        }
    }

    private static boolean isFrozen(Entity e) {
        if (e.level.isClientSide) return false;
        Frozen f = FROZEN.get(e.getUUID());
        if (f == null) return false;
        long left = f.until() - e.level.getGameTime();
        if (left <= 0 || left > 200 || !e.isAlive()) {
            FROZEN.remove(e.getUUID());
            return false;
        }
        return true;
    }

    @SubscribeEvent
    public static void tick(LivingEvent.LivingTickEvent event) {
        LivingEntity e = event.getEntity();
        if (!isFrozen(e)) return;
        Vec3 pos = FROZEN.get(e.getUUID()).pos();
        e.setDeltaMovement(Vec3.ZERO);
        e.fallDistance = 0F;
        if (e.position().distanceToSqr(pos) > 0.01) e.teleportTo(pos.x, pos.y, pos.z);
        e.hurtMarked = true;
    }

    @SubscribeEvent
    public static void attack(AttackEntityEvent event) {
        if (isFrozen(event.getEntity())) event.setCanceled(true);
    }

    @SubscribeEvent
    public static void useItem(PlayerInteractEvent.RightClickItem event) {
        if (isFrozen(event.getEntity())) event.setCanceled(true);
    }

    @SubscribeEvent
    public static void useBlock(PlayerInteractEvent.RightClickBlock event) {
        if (isFrozen(event.getEntity())) event.setCanceled(true);
    }

    @SubscribeEvent
    public static void hitBlock(PlayerInteractEvent.LeftClickBlock event) {
        if (isFrozen(event.getEntity())) event.setCanceled(true);
    }
}
