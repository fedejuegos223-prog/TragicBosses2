package com.tragicbosses;

import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

/** Claymation: poderes propios de arcilla, que ningún otro jefe usa. */
public class ClaymationEntity extends BossBase {
    public static final int MUD = 1, SINK = 2, TRAP = 3, REMOLD = 4;
    private static final int SINK_TIME = 70;
    private int cooldown = 60, remoldCooldown = 200;
    private LivingEntity trapped;
    private int trapTime;

    public ClaymationEntity(EntityType<? extends ClaymationEntity> type, Level level) {
        super(type, level, BossEvent.BossBarColor.YELLOW);
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 200).add(Attributes.ARMOR, 18)
                .add(Attributes.MOVEMENT_SPEED, 0.27).add(Attributes.ATTACK_DAMAGE, 14)
                .add(Attributes.FOLLOW_RANGE, 32).add(Attributes.KNOCKBACK_RESISTANCE, 1);
    }

    @Override protected net.minecraft.world.item.Item[] loot() {
        return new net.minecraft.world.item.Item[]{TragicBosses.CLAY_HEART.get(), TragicBosses.CLAY_HELMET.get(),
                TragicBosses.CLAY_CHESTPLATE.get(), TragicBosses.CLAY_LEGGINGS.get(), TragicBosses.CLAY_BOOTS.get()};
    }

    /** 0 = de pie, 1 = convertido en charco. */
    public float melt(float partial) {
        if (action() != SINK || deathTime > 0) return 0F;
        float passed = SINK_TIME - actionTicks() + partial;
        if (passed < 15F) return passed / 15F;
        if (passed > SINK_TIME - 12F) return Math.max(0F, (SINK_TIME - passed) / 12F);
        return 1F;
    }

    private boolean isPuddle() {
        return action() == SINK && actionTicks() <= SINK_TIME - 15 && actionTicks() > 12;
    }

    private void clayBurst(double x, double y, double z, int count, double spread) {
        if (level instanceof ServerLevel server) {
            server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.CLAY.defaultBlockState()),
                    x, y, z, count, spread, 0.2, spread, 0.05);
            server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.TERRACOTTA.defaultBlockState()),
                    x, y, z, count, spread, 0.2, spread, 0.05);
        }
    }

    @Override protected void think(LivingEntity target, double distance) {
        if (cooldown > 0) cooldown--;
        if (remoldCooldown > 0) remoldCooldown--;
        holdTrapped();

        int action = action();
        if (action != 0) {
            getNavigation().stop();
            if (action == MUD && actionTicks() == 10) throwMud(target);
            if (action == TRAP && actionTicks() == 12) trap(target);
            if (action == REMOLD) {
                if (tickCount % 3 == 0) heal(1F);
                clayBurst(getX(), getY() + 1.5, getZ(), 2, 0.8);
            }
            if (action == SINK) sink(target);
            return;
        }
        if (cooldown > 0) return;

        int pause = isHyper() ? 30 : 55;
        if (remoldCooldown == 0 && getHealth() < getMaxHealth() * 0.8F && random.nextInt(3) == 0) {
            startAction(REMOLD, 60);
            remoldCooldown = 400;
            playSound(SoundEvents.MUD_PLACE, 3F, 0.5F);
        } else if (distance > 7 && random.nextBoolean()) {
            startAction(SINK, SINK_TIME);
            playSound(SoundEvents.SLIME_SQUISH, 3F, 0.5F);
        } else if (distance <= 16 && target.isOnGround() && random.nextInt(3) == 0) {
            startAction(TRAP, 30);
            playSound(SoundEvents.MUD_STEP, 3F, 0.5F);
        } else if (distance > 4 && hasLineOfSight(target)) {
            startAction(MUD, 24);
        } else {
            return;
        }
        cooldown = pause + 30;
    }

    private void throwMud(LivingEntity target) {
        int count = isHyper() ? 5 : 3;
        for (int i = 0; i < count; i++) {
            MudBall ball = new MudBall(level, this);
            ball.setPos(getX(), getY() + 2.4, getZ());
            double x = target.getX() - getX(), z = target.getZ() - getZ();
            double y = target.getY(0.5) - ball.getY() + Math.sqrt(x * x + z * z) * 0.12;
            ball.shoot(x, y, z, 1.3F, i == 0 ? 0F : 9F);
            level.addFreshEntity(ball);
        }
        playSound(SoundEvents.MUD_BREAK, 2F, 0.7F);
    }

    private void sink(LivingEntity target) {
        if (isPuddle()) {
            Vec3 way = target.position().subtract(position());
            Vec3 flat = new Vec3(way.x, 0, way.z);
            if (flat.length() > 0.5) {
                Vec3 step = flat.normalize().scale(Math.min(0.55, flat.length()));
                setDeltaMovement(step.x, getDeltaMovement().y, step.z);
            }
            clayBurst(getX(), getY() + 0.1, getZ(), 6, 0.9);
        } else {
            setDeltaMovement(0, getDeltaMovement().y, 0);
        }
        if (actionTicks() == 12) {
            clayBurst(getX(), getY() + 0.5, getZ(), 50, 1.4);
            playSound(SoundEvents.SLIME_JUMP, 3F, 0.5F);
            if (distanceTo(target) < 3.5F && target.hurt(DamageSource.mobAttack(this), 10F)) {
                target.setDeltaMovement(target.getDeltaMovement().add(0, 0.55, 0));
                target.hurtMarked = true;
            }
        }
    }

    private void trap(LivingEntity target) {
        if (!target.isOnGround() || distanceTo(target) > 18F) return;
        trapped = target;
        trapTime = 50;
        playSound(SoundEvents.MUD_PLACE, 3F, 0.7F);
    }

    private void holdTrapped() {
        if (trapTime <= 0 || trapped == null || !trapped.isAlive()) return;
        trapTime--;
        trapped.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 5, 9));
        Vec3 m = trapped.getDeltaMovement();
        trapped.setDeltaMovement(0, Math.min(m.y, 0), 0);
        trapped.hurtMarked = true;
        clayBurst(trapped.getX(), trapped.getY() + 0.2, trapped.getZ(), 4, 0.3);
    }

    @Override protected void effects() {
        if (random.nextInt(4) == 0) {
            level.addParticle(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.TERRACOTTA.defaultBlockState()),
                    getRandomX(0.8), getRandomY(), getRandomZ(0.8), 0, 0, 0);
        }
    }

    // Mientras es un charco no puede golpear cuerpo a cuerpo ni recibir daño
    @Override public boolean doHurtTarget(net.minecraft.world.entity.Entity target) {
        return action() == 0 && super.doHurtTarget(target);
    }

    @Override public boolean hurt(DamageSource source, float damage) {
        if (source.isProjectile() || isPuddle()) return false;
        boolean hit = super.hurt(source, damage);
        if (hit && !level.isClientSide && action() == REMOLD && damage >= 8F) {
            startAction(0, 0);
            playSound(SoundEvents.MUD_BREAK, 3F, 0.5F);
            clayBurst(getX(), getY() + 1.5, getZ(), 40, 1.0);
        }
        return hit;
    }

    // Devuelve al enemigo los efectos dañinos que reciba
    @Override public boolean canBeAffected(MobEffectInstance effect) {
        if (effect.getEffect().getCategory() != MobEffectCategory.HARMFUL) return super.canBeAffected(effect);
        LivingEntity target = getTarget();
        if (target != null) target.addEffect(new MobEffectInstance(effect.getEffect(), effect.getDuration(), effect.getAmplifier()));
        return false;
    }

    @Override protected SoundEvent getAmbientSound() { return SoundEvents.SLIME_SQUISH; }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.MUD_BREAK; }
}
