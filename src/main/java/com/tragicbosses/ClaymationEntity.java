package com.tragicbosses;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Cambiaformas: alterna entre su cuerpo de arcilla y la forma de Apis. */
public class ClaymationEntity extends ShifterBase {
    private static final EntityDataAccessor<Boolean> AS_APIS = SynchedEntityData.defineId(ClaymationEntity.class, EntityDataSerializers.BOOLEAN);
    private int formTicks;

    public ClaymationEntity(EntityType<? extends ClaymationEntity> type, Level level) {
        super(type, level, BossEvent.BossBarColor.PINK);
    }

    public static AttributeSupplier.Builder attributes() {
        return ShifterBase.attributes().add(Attributes.MAX_HEALTH, 200).add(Attributes.ARMOR, 18).add(Attributes.FOLLOW_RANGE, 32);
    }

    @Override protected net.minecraft.world.item.Item[] loot() {
        return new net.minecraft.world.item.Item[]{TragicBosses.CLAY_HEART.get(), TragicBosses.CLAY_HELMET.get(),
                TragicBosses.CLAY_CHESTPLATE.get(), TragicBosses.CLAY_LEGGINGS.get(), TragicBosses.CLAY_BOOTS.get()};
    }

    @Override protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(AS_APIS, false);
    }

    @Override public boolean apisForm() { return entityData.get(AS_APIS); }

    @Override public EntityDimensions getDimensions(Pose pose) {
        return apisForm() ? EntityDimensions.scalable(1.6F, 3.3F) : EntityDimensions.scalable(1.375F, 2.575F);
    }

    @Override public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        super.onSyncedDataUpdated(key);
        if (AS_APIS.equals(key)) refreshDimensions();
    }

    private void morph() {
        entityData.set(AS_APIS, !apisForm());
        formTicks = 0;
        startAction(0, 0);
        playSound(SoundEvents.SLIME_SQUISH, 3.0F, 0.5F);
        if (level instanceof net.minecraft.server.level.ServerLevel server) {
            server.sendParticles(ParticleTypes.LARGE_SMOKE, getX(), getY() + 1.5, getZ(), 60, 0.8, 1.2, 0.8, 0.02);
        }
        if (!apisForm()) heal(12);
    }

    @Override protected void think(LivingEntity target, double distance) {
        if (++formTicks >= (apisForm() ? 300 : isHyper() ? 200 : 300)) morph();
        if (apisForm()) {
            super.think(target, distance);
            return;
        }
        if (action() == CHARGE && distance <= 2.5 && tickCount % 5 == 0) doHurtTarget(target);
        if (action() == 0 && onGround && distance >= 2 && distance <= 8 && random.nextInt(isHyper() ? 16 : 32) == 0 && hasLineOfSight(target)) {
            startAction(CHARGE, 12);
            Vec3 d = target.position().subtract(position()).normalize().scale(1.5);
            setDeltaMovement(d.x, 0.3, d.z);
            hurtMarked = true;
            playSound(SoundEvents.SLIME_ATTACK, 2.0F, 0.6F);
        }
    }

    @Override protected void effects() {
        if (apisForm()) {
            super.effects();
            return;
        }
        level.addParticle(ParticleTypes.FALLING_LAVA, getRandomX(1), getRandomY(), getRandomZ(1), 0, 0, 0);
        if (action() == CHARGE) {
            for (int i = 0; i < 6; i++) level.addParticle(ParticleTypes.LAVA, getX(), getY() + 0.2, getZ(), 0, 0, 0);
        }
    }

    @Override public boolean doHurtTarget(Entity target) {
        boolean hit = super.doHurtTarget(target);
        if (hit && !apisForm() && random.nextInt(4) == 0) target.setSecondsOnFire(8 + random.nextInt(4));
        return hit;
    }

    @Override public boolean hurt(DamageSource source, float damage) {
        if (!apisForm() && source.isProjectile()) return false;
        return super.hurt(source, damage);
    }

    // Devuelve al enemigo los efectos dañinos que reciba
    @Override public boolean canBeAffected(MobEffectInstance effect) {
        if (effect.getEffect().getCategory() != MobEffectCategory.HARMFUL) return super.canBeAffected(effect);
        LivingEntity target = getTarget();
        if (target != null) target.addEffect(new MobEffectInstance(effect.getEffect(), effect.getDuration() * 2, effect.getAmplifier()));
        return false;
    }

    @Override public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("apisForm", apisForm());
    }

    @Override public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        entityData.set(AS_APIS, tag.getBoolean("apisForm"));
    }

    @Override protected SoundEvent getAmbientSound() { return SoundEvents.SLIME_SQUISH; }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.MUD_BREAK; }
}
