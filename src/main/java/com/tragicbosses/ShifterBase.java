package com.tragicbosses;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.BossEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.LargeFireball;
import net.minecraft.world.entity.projectile.SmallFireball;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.ForgeEventFactory;

public abstract class ShifterBase extends BossBase {
    public static final int CHARGE = 1, STOMP = 2, SHOOT = 3;
    private int shield, shieldCooldown = 100;
    private boolean chargeHit;

    protected ShifterBase(EntityType<? extends ShifterBase> type, Level level, BossEvent.BossBarColor color) {
        super(type, level, color);
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 215).add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.ATTACK_DAMAGE, 12).add(Attributes.FOLLOW_RANGE, 48)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.ARMOR, 16);
    }

    public boolean apisForm() { return true; }

    @Override protected void think(LivingEntity target, double distance) {
        getAttribute(Attributes.ARMOR).setBaseValue(level.isDay() ? 16 : 8);
        if (shield > 0) {
            shield--;
            if (tickCount % 4 == 0 && level instanceof net.minecraft.server.level.ServerLevel server) {
                for (int i = 0; i < 12; i++) {
                    double a = i * Math.PI / 6 + tickCount * 0.1;
                    server.sendParticles(ParticleTypes.FLAME, getX() + Math.cos(a) * 1.6, getY() + 1.6, getZ() + Math.sin(a) * 1.6, 1, 0, 0, 0, 0);
                }
            }
            if (shield == 0) shieldCooldown = 160;
        } else if (--shieldCooldown <= 0) {
            shield = 160;
            playSound(SoundEvents.BEACON_ACTIVATE, 2.0F, 1.4F);
        }

        if (action() == CHARGE && !chargeHit && distance <= 2.8) {
            chargeHit = true;
            if (target.hurt(DamageSource.mobAttack(this), 12.0F)) knock(target, 1.6, 0.5);
        }
        if (action() == STOMP) {
            getNavigation().stop();
            setDeltaMovement(0, -0.2, 0);
            if (actionTicks() == 8) stomp();
        }
        if (action() == SHOOT && actionTicks() == 6) shoot(target);
        if (action() != 0 || !hasLineOfSight(target)) return;

        int rage = isHyper() ? 2 : 1;
        if (onGround && distance <= 6 && random.nextInt(60 / rage) == 0) {
            startAction(STOMP, 40);
            playSound(SoundEvents.RAVAGER_ROAR, 2.0F, 0.9F);
        } else if (onGround && distance > 3 && random.nextInt(60 / rage) == 0) {
            startAction(CHARGE, 14);
            chargeHit = false;
            Vec3 d = target.position().subtract(position()).normalize().scale(distance >= 12 ? 2.4 : 1.6);
            setDeltaMovement(d.x, 0.35, d.z);
            hurtMarked = true;
            playSound(SoundEvents.RAVAGER_ATTACK, 2.0F, 0.8F);
        } else if (distance >= 10 && random.nextInt(30 / rage) == 0) {
            startAction(SHOOT, 20);
        }
    }

    private void stomp() {
        for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(6), e -> e != this)) {
            float damage = 8.0F - distanceTo(e);
            if (damage > 0) e.hurt(DamageSource.mobAttack(this), damage);
            knock(e, 1.0, 0.6);
        }
        level.explode(this, getX(), getY(), getZ(), 4.0F + random.nextFloat() * 1.2F,
                ForgeEventFactory.getMobGriefingEvent(level, this) ? Explosion.BlockInteraction.DESTROY : Explosion.BlockInteraction.NONE);
    }

    private void shoot(LivingEntity target) {
        double x = target.getX() - getX(), y = target.getY(0.33) - getY(0.8), z = target.getZ() - getZ();
        double spread = Math.sqrt(distanceTo(target)) * 0.6;
        boolean large = random.nextInt(3) == 0;
        for (int i = 0; i < (large ? 1 : 3); i++) {
            double dx = x + random.nextGaussian() * spread, dz = z + random.nextGaussian() * spread;
            var ball = large ? new LargeFireball(level, this, dx, y, dz, 2) : new SmallFireball(level, this, dx, y, dz);
            ball.setPos(getX(), getY() + getBbHeight() * 0.8, getZ());
            level.addFreshEntity(ball);
        }
        playSound(SoundEvents.BLAZE_SHOOT, 2.0F, 0.8F);
    }

    @Override protected void effects() {
        if (random.nextInt(3) == 0) level.addParticle(ParticleTypes.FLAME, getRandomX(1), getRandomY(), getRandomZ(1), 0, 0.02, 0);
        if (action() == CHARGE) {
            for (int i = 0; i < 6; i++) level.addParticle(ParticleTypes.CRIT, getRandomX(1), getRandomY(), getRandomZ(1), 0, 0, 0);
        }
        if (action() == STOMP && actionTicks() <= 8) {
            double radius = (9 - actionTicks()) * 0.8;
            for (int i = 0; i < 40; i++) {
                double a = i * Math.PI / 20;
                level.addParticle(ParticleTypes.FLAME, true, getX() + Math.cos(a) * radius, getY() + 0.2, getZ() + Math.sin(a) * radius, 0, 0.12, 0);
            }
        }
    }

    @Override public boolean doHurtTarget(Entity target) {
        boolean hit = super.doHurtTarget(target);
        if (hit && isHyper()) target.setSecondsOnFire(8);
        return hit;
    }

    @Override public boolean hurt(DamageSource source, float damage) {
        if (level.isClientSide || source.isExplosion() || source.isFire()) return false;
        Entity attacker = source.getEntity();
        if (shield > 0 && attacker != null && attacker != this) {
            if (damage > 3) attacker.hurt(DamageSource.thorns(this), damage / 2 + 1);
            playSound(SoundEvents.SHIELD_BLOCK, 1.5F, 0.8F);
            return false;
        }
        if (attacker instanceof Player player && !source.isProjectile()) {
            var held = player.getMainHandItem();
            if (held.isEmpty()) player.hurt(DamageSource.thorns(this), isHyper() ? 5 : 3);
            else if (!(held.getItem() instanceof BowItem)) {
                held.hurtAndBreak(1 + random.nextInt(2), player, p -> p.broadcastBreakEvent(InteractionHand.MAIN_HAND));
            }
            damage *= 0.65F;
        }
        return super.hurt(source, damage);
    }

    @Override protected SoundEvent getAmbientSound() { return SoundEvents.RAVAGER_AMBIENT; }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.RAVAGER_HURT; }
}
