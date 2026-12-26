package com.tragicbosses;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Lo común a los jefes: barra, furia, muerte estilo dragón y experiencia. */
public abstract class BossBase extends Monster {
    private static final EntityDataAccessor<Boolean> HYPER = SynchedEntityData.defineId(BossBase.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> ACTION = SynchedEntityData.defineId(BossBase.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> TICKS = SynchedEntityData.defineId(BossBase.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> ATTACK = SynchedEntityData.defineId(BossBase.class, EntityDataSerializers.INT);
    protected final ServerBossEvent bar;

    protected BossBase(EntityType<? extends BossBase> type, Level level, BossEvent.BossBarColor color) {
        super(type, level);
        this.bar = new ServerBossEvent(getDisplayName(), color, BossEvent.BossBarOverlay.PROGRESS);
        this.xpReward = 500;
        this.maxUpStep = 2.0F;
    }

    @Override protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.0, true));
        goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 0.8));
        goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 32.0F));
        targetSelector.addGoal(2, new HurtByTargetGoal(this));
        targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(HYPER, false);
        entityData.define(ACTION, 0);
        entityData.define(TICKS, 0);
        entityData.define(ATTACK, 0);
    }

    public boolean isHyper() { return entityData.get(HYPER); }
    public int action() { return entityData.get(TICKS) > 0 ? entityData.get(ACTION) : 0; }
    public int actionTicks() { return entityData.get(TICKS); }
    public int attackTicks() { return entityData.get(ATTACK); }

    protected void startAction(int action, int ticks) {
        entityData.set(ACTION, action);
        entityData.set(TICKS, ticks);
    }

    protected abstract void think(LivingEntity target, double distance);
    protected abstract void effects();
    protected abstract net.minecraft.world.item.Item[] loot();

    @Override public void aiStep() {
        super.aiStep();
        if (!isAlive()) return;
        if (level.isClientSide) {
            effects();
            return;
        }
        if (entityData.get(TICKS) > 0) entityData.set(TICKS, entityData.get(TICKS) - 1);
        if (entityData.get(ATTACK) > 0) entityData.set(ATTACK, entityData.get(ATTACK) - 1);
        if (!isHyper() && getHealth() <= getMaxHealth() / 2) {
            entityData.set(HYPER, true);
            setHealth(Math.min(getMaxHealth(), getHealth() + 20));
            bar.setColor(BossEvent.BossBarColor.RED);
            playSound(SoundEvents.WITHER_SPAWN, 1.0F, 1.4F);
        }
        bar.setProgress(getHealth() / getMaxHealth());
        LivingEntity target = getTarget();
        if (target != null && target.isAlive()) think(target, distanceTo(target));
    }

    @Override public boolean doHurtTarget(Entity target) {
        if (attackTicks() > 0 || distanceTo(target) > 3.8F) return false;
        entityData.set(ATTACK, 20);
        return super.doHurtTarget(target);
    }

    protected void knock(Entity target, double force, double up) {
        Vec3 away = target.position().subtract(position()).normalize().scale(force);
        target.setDeltaMovement(target.getDeltaMovement().add(away.x, up, away.z));
        target.hurtMarked = true;
    }

    @Override protected void dropAllDeathLoot(DamageSource source) {}

    @Override protected void tickDeath() {
        deathTime++;
        setNoGravity(true);
        setDeltaMovement(Vec3.ZERO);
        setPos(getX(), getY() + 0.02, getZ());
        if (level.isClientSide) {
            if (deathTime % 4 == 0) level.addParticle(ParticleTypes.EXPLOSION, true, getRandomX(1), getRandomY(), getRandomZ(1), 0, 0, 0);
            if (deathTime >= 158) level.addParticle(ParticleTypes.EXPLOSION_EMITTER, true, getX(), getY() + 1.5, getZ(), 0, 0, 0);
            return;
        }
        bar.setProgress(0);
        if (deathTime % 20 == 0) playSound(SoundEvents.GENERIC_EXPLODE, 1.5F, 1.2F);
        if (deathTime >= 160 && !isRemoved()) {
            for (var item : loot()) {
                var drop = spawnAtLocation(item);
                if (drop != null) drop.setExtendedLifetime();
            }
            ExperienceOrb.award((ServerLevel) level, position(), xpReward);
            remove(Entity.RemovalReason.KILLED);
        }
    }

    @Override public boolean causeFallDamage(float distance, float multiplier, DamageSource source) { return false; }
    @Override public void thunderHit(ServerLevel level, LightningBolt bolt) {}
    @Override public boolean removeWhenFarAway(double distance) { return false; }
    @Override protected SoundEvent getDeathSound() { return SoundEvents.ENDER_DRAGON_DEATH; }

    @Override public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        bar.addPlayer(player);
    }

    @Override public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        bar.removePlayer(player);
    }

    @Override public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("hypermode", isHyper());
    }

    @Override public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        entityData.set(HYPER, tag.getBoolean("hypermode"));
        if (isHyper()) bar.setColor(BossEvent.BossBarColor.RED);
        if (hasCustomName()) bar.setName(getDisplayName());
    }
}
