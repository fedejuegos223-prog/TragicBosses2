package com.tragicbosses;

import java.util.ArrayDeque;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Time Controller: agujas giratorias, rebobinado, reloj de arena y envejecimiento. */
public class TimeEntity extends BossBase {
    public static final int HANDS = 1, REWIND = 2, BOMB = 3, STOP = 4;
    private int stopCooldown = 200;
    private int cooldown = 60;
    private final ArrayDeque<Vec3> past = new ArrayDeque<>();
    private LivingEntity tracked;

    public TimeEntity(EntityType<? extends TimeEntity> type, Level level) {
        super(type, level, BossEvent.BossBarColor.GREEN);
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 465).add(Attributes.ARMOR, 18)
                .add(Attributes.MOVEMENT_SPEED, 0.26).add(Attributes.ATTACK_DAMAGE, 18)
                .add(Attributes.FOLLOW_RANGE, 40).add(Attributes.KNOCKBACK_RESISTANCE, 1);
    }

    @Override protected net.minecraft.world.item.Item[] loot() {
        return new net.minecraft.world.item.Item[]{TimeRegistry.HEART, TimeRegistry.HELMET,
                TimeRegistry.CHESTPLATE, TimeRegistry.LEGGINGS, TimeRegistry.BOOTS};
    }

    @Override protected void think(LivingEntity target, double distance) {
        // memoria de dónde estuvo el objetivo en los últimos 4 segundos
        if (tracked != target) {
            tracked = target;
            past.clear();
        }
        past.addLast(target.position());
        if (past.size() > 80) past.removeFirst();

        if (cooldown > 0) cooldown--;
        if (stopCooldown > 0) stopCooldown--;
        int action = action(), t = actionTicks();
        if (action != 0) {
            getNavigation().stop();
            setDeltaMovement(0, Math.min(0, getDeltaMovement().y), 0);
            lookAt(target, 8F, 30F);
            if (action == REWIND && t == 5) rewind(target);
            return;
        }
        if (cooldown > 0) return;
        if (stopCooldown == 0 && distance <= 24 && hasLineOfSight(target)) {
            startAction(STOP, 30);
            TimeFx.stop(level, this, target);
            playSound(SoundEvents.BELL_BLOCK, 4F, 0.5F);
            stopCooldown = isHyper() ? 240 : 340;
            cooldown = 100; // sin otros poderes mientras estás congelado
            return;
        }
        if (distance <= 9 && random.nextBoolean()) {
            startAction(HANDS, 80);
            TimeFx.spawn(level, position(), TimeFx.HANDS, this);
            playSound(SoundEvents.BELL_RESONATE, 3F, 1.4F);
        } else if (past.size() >= 60 && past.peekFirst().distanceTo(target.position()) > 4 && random.nextInt(3) == 0) {
            startAction(REWIND, 30);
            // el reloj marca a dónde te va a devolver
            TimeFx.spawn(level, past.peekFirst(), TimeFx.MARK, this);
            playSound(SoundEvents.RESPAWN_ANCHOR_CHARGE, 3F, 0.5F);
        } else {
            startAction(BOMB, 24);
            TimeFx.spawn(level, target.position(), TimeFx.BOMB, this);
            playSound(SoundEvents.NOTE_BLOCK_HAT, 3F, 0.6F);
        }
        cooldown = isHyper() ? 45 : 80;
    }

    private void rewind(LivingEntity target) {
        Vec3 back = past.peekFirst();
        if (back == null || !hasLineOfSight(target)) return;
        TimeFx.spawn(level, target.position(), TimeFx.MARK, this);
        target.teleportTo(back.x, back.y, back.z);
        target.hurt(DamageSource.indirectMagic(this, this), 8F);
        playSound(SoundEvents.CHORUS_FRUIT_TELEPORT, 3F, 0.6F);
    }

    @Override public boolean doHurtTarget(Entity target) {
        if (action() != 0) return false;
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity victim) victim.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 80, 0), this);
        return hit;
    }

    @Override protected void effects() {
        if (random.nextInt(isHyper() ? 1 : 3) == 0) {
            level.addParticle(ParticleTypes.HAPPY_VILLAGER, getRandomX(1.2), getRandomY(), getRandomZ(1.2), 0, 0.02, 0);
        }
    }

    @Override protected SoundEvent getAmbientSound() { return SoundEvents.BEACON_AMBIENT; }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.ANVIL_LAND; }
}
