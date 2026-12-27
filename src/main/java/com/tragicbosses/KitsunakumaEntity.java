package com.tragicbosses;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.server.level.ServerLevel;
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

/** Kitsunakuma: energía oscura, teletransporte, latigazo de colas, mareo y espejismo. */
public class KitsunakumaEntity extends BossBase {
    public static final int ORBS = 1, WHIP = 2, DIZZY = 3, MIRAGE = 4;
    private int cooldown = 40, blinkCooldown = 60;
    private double angle;

    public KitsunakumaEntity(EntityType<? extends KitsunakumaEntity> type, Level level) {
        super(type, level, BossEvent.BossBarColor.YELLOW);
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 105).add(Attributes.ARMOR, 12)
                .add(Attributes.MOVEMENT_SPEED, 0.34).add(Attributes.ATTACK_DAMAGE, 15)
                .add(Attributes.FOLLOW_RANGE, 40).add(Attributes.KNOCKBACK_RESISTANCE, 0.6);
    }

    @Override protected net.minecraft.world.item.Item[] loot() {
        return new net.minecraft.world.item.Item[]{TragicBosses.KIT_HEART.get(), TragicBosses.KIT_HELMET.get(),
                TragicBosses.KIT_CHESTPLATE.get(), TragicBosses.KIT_LEGGINGS.get(), TragicBosses.KIT_BOOTS.get()};
    }

    private void burst(SimpleParticleType type, double x, double y, double z, int count) {
        if (level instanceof ServerLevel server) server.sendParticles(type, x, y, z, count, 0.6, 0.9, 0.6, 0.05);
    }

    /** Teletransporte con llamarada naranja. */
    private void blink(LivingEntity target) {
        double x = getX(), y = getY(), z = getZ();
        for (int i = 0; i < 16; i++) {
            double a = random.nextDouble() * Math.PI * 2, r = 4 + random.nextDouble() * 4;
            if (randomTeleport(target.getX() + Math.cos(a) * r, target.getY() + 1, target.getZ() + Math.sin(a) * r, false)) {
                burst(ParticleTypes.FLAME, x, y + 1.4, z, 60);
                burst(ParticleTypes.FLAME, getX(), getY() + 1.4, getZ(), 60);
                playSound(SoundEvents.BLAZE_SHOOT, 2F, 0.6F);
                blinkCooldown = isHyper() ? 60 : 100;
                return;
            }
        }
    }

    @Override protected void think(LivingEntity target, double distance) {
        if (cooldown > 0) cooldown--;
        if (blinkCooldown > 0) blinkCooldown--;
        getLookControl().setLookAt(target, 30F, 30F);

        int action = action();
        if (action != 0) {
            getNavigation().stop();
            int t = actionTicks();
            if (action == ORBS && (t == 20 || t == 12 || (isHyper() && t == 4))) throwOrb(target);
            if (action == WHIP && t == 10) whip();
            if (action == DIZZY && t == 10) dizzy(target);
            if (action == MIRAGE) mirage(target, t);
            return;
        }
        if (blinkCooldown == 0 && (distance > 14 || isInWater() || random.nextInt(60) == 0)) blink(target);
        if (cooldown > 0) return;

        if (distance < 4.5 && random.nextBoolean()) {
            startAction(WHIP, 20);
        } else if (random.nextInt(5) == 0 && distance < 14) {
            startAction(MIRAGE, 70);
            playSound(SoundEvents.ILLUSIONER_MIRROR_MOVE, 2F, 1.2F);
        } else if (random.nextInt(4) == 0 && distance < 16 && !target.hasEffect(MobEffects.CONFUSION)) {
            startAction(DIZZY, 30);
            playSound(SoundEvents.FOX_SCREECH, 2.5F, 0.8F);
        } else if (distance > 3 && hasLineOfSight(target)) {
            startAction(ORBS, 28);
        } else {
            return;
        }
        // Cuanta menos vida, más rápido ataca (más colas)
        cooldown = 35 + (int) (50 * getHealth() / getMaxHealth());
    }

    private void throwOrb(LivingEntity target) {
        DarkOrb orb = new DarkOrb(level, this);
        orb.setPos(getX(), getY() + 2.2, getZ());
        orb.shoot(target.getX() - getX(), target.getY(0.5) - orb.getY(), target.getZ() - getZ(), 0.9F, 1F);
        level.addFreshEntity(orb);
        playSound(SoundEvents.WITHER_SHOOT, 1F, 1.3F);
    }

    private void whip() {
        for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(3.5, 0.5, 3.5),
                e -> e != this)) {
            if (e.hurt(DamageSource.mobAttack(this), 13F)) knock(e, 1.4, 0.45);
        }
        if (level instanceof ServerLevel server) {
            for (int i = 0; i < 16; i++) {
                double a = i * Math.PI / 8;
                server.sendParticles(ParticleTypes.SWEEP_ATTACK, getX() + Math.cos(a) * 3, getY() + 1, getZ() + Math.sin(a) * 3,
                        1, 0, 0, 0, 0);
            }
        }
        playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 2F, 0.7F);
    }

    private void dizzy(LivingEntity target) {
        if (!hasLineOfSight(target)) return;
        target.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 160, 0));
        burst(ParticleTypes.WITCH, target.getX(), target.getY() + 1, target.getZ(), 40);
    }

    private void mirage(LivingEntity target, int t) {
        if (t > 14) {
            if (t == 69) angle = Math.atan2(getZ() - target.getZ(), getX() - target.getX());
            angle += 0.22;
            Vec3 goal = new Vec3(target.getX() + Math.cos(angle) * 5, getY(), target.getZ() + Math.sin(angle) * 5);
            Vec3 way = goal.subtract(position());
            if (way.length() > 1.2) way = way.normalize().scale(1.2);
            setDeltaMovement(way.x, getDeltaMovement().y, way.z);
            burst(ParticleTypes.SOUL_FIRE_FLAME, getX(), getY() + 0.6, getZ(), 3);
        } else if (t == 14) {
            Vec3 lunge = target.position().subtract(position()).normalize().scale(1.5);
            setDeltaMovement(lunge.x, 0.35, lunge.z);
        } else if (t == 5 && distanceTo(target) < 3.5F) {
            if (target.hurt(DamageSource.mobAttack(this), 15F)) knock(target, 0.8, 0.4);
        }
    }

    @Override protected void effects() {
        if (isHyper() && random.nextInt(3) == 0) {
            level.addParticle(ParticleTypes.SOUL_FIRE_FLAME, getRandomX(1.2), getRandomY(), getRandomZ(1.2), 0, 0.02, 0);
        }
    }

    @Override public boolean doHurtTarget(Entity target) {
        return action() == 0 && super.doHurtTarget(target);
    }

    @Override public boolean hurt(DamageSource source, float damage) {
        if (action() == MIRAGE && actionTicks() > 14) return false;
        return super.hurt(source, damage);
    }

    @Override protected SoundEvent getAmbientSound() { return SoundEvents.FOX_AMBIENT; }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.FOX_HURT; }
}
