package com.tragicbosses;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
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
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Polaris, cazador nocturno. La ceguera es una excepción pedida por el autor a "no repetir". */
public class PolarisEntity extends BossBase {
    public static final int CAST = 1;
    private boolean clone;
    private int hideTicks, hideCooldown = 100, starCooldown = 60, warpCooldown;

    public PolarisEntity(EntityType<? extends PolarisEntity> type, Level level) {
        super(type, level, BossEvent.BossBarColor.PURPLE);
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 160).add(Attributes.ARMOR, 14)
                .add(Attributes.MOVEMENT_SPEED, 0.3).add(Attributes.ATTACK_DAMAGE, 18)
                .add(Attributes.FOLLOW_RANGE, 40).add(Attributes.KNOCKBACK_RESISTANCE, 0.6);
    }

    @Override protected net.minecraft.world.item.Item[] loot() {
        if (clone) return new net.minecraft.world.item.Item[0];
        return new net.minecraft.world.item.Item[]{TragicBosses.POL_HEART.get(), TragicBosses.POL_HELMET.get(),
                TragicBosses.POL_CHESTPLATE.get(), TragicBosses.POL_LEGGINGS.get(), TragicBosses.POL_BOOTS.get()};
    }

    private void flash(Vec3 at) {
        StarFx.spawn(level, at, StarFx.FLASH, this, null);
    }

    private boolean warp(LivingEntity around) {
        Vec3 from = position();
        for (int i = 0; i < 12; i++) {
            double a = random.nextDouble() * Math.PI * 2, r = 3 + random.nextDouble() * 4;
            if (!randomTeleport(around.getX() + Math.cos(a) * r, around.getY() + 1, around.getZ() + Math.sin(a) * r, false)) continue;
            flash(from);
            flash(position());
            playSound(SoundEvents.ENDERMAN_TELEPORT, 2F, 1.3F);
            if (!clone && getHealth() < getMaxHealth() / 2 && random.nextBoolean()) leaveClone(from);
            return true;
        }
        return false;
    }

    private void leaveClone(Vec3 at) {
        if (level.getEntitiesOfClass(PolarisEntity.class, getBoundingBox().inflate(32), p -> p.clone).size() >= 3) return;
        PolarisEntity copy = new PolarisEntity(TragicBosses.POLARIS.get(), level);
        copy.clone = true;
        copy.xpReward = 0;
        copy.bar.setVisible(false);
        copy.moveTo(at.x, at.y, at.z, getYRot(), 0);
        copy.setTarget(getTarget());
        level.addFreshEntity(copy);
    }

    @Override protected void think(LivingEntity target, double distance) {
        getAttribute(Attributes.ARMOR).setBaseValue(level.isDay() ? 0 : 14);
        if (clone) return;
        if (warpCooldown > 0) warpCooldown--;
        if (hideTicks > 0) hideTicks--;
        else if (--hideCooldown <= 0 && distance > 3 && distance < 16) {
            hideTicks = 70;
            hideCooldown = isHyper() ? 140 : 220;
            flash(position());
        }
        setInvisible(hideTicks > 0);
        if (hideTicks > 0 && tickCount % 4 == 0 && level instanceof ServerLevel server) {
            server.sendParticles(ParticleTypes.END_ROD, getX(), getY() + 0.3, getZ(), 3, 0.3, 0.2, 0.3, 0.01);
        }
        if (distance > 16 && warpCooldown == 0) {
            warp(target);
            warpCooldown = 60;
        }
        int t = actionTicks();
        if (action() == CAST) {
            getNavigation().stop();
            // tres estrellas como máximo, una detrás de otra
            if (t == 30 || t == 20 || (t == 10 && isHyper())) {
                StarFx.spawn(level, target.position(), StarFx.STAR, this, target);
                playSound(SoundEvents.AMETHYST_BLOCK_CHIME, 3F, 0.6F);
            }
        } else if (--starCooldown <= 0 && distance < 24 && hasLineOfSight(target)) {
            starCooldown = isHyper() ? 90 : 130;
            startAction(CAST, 34);
        }
    }

    @Override public boolean doHurtTarget(Entity target) {
        if (clone) return false;
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity victim) {
            hideTicks = 0;
            setInvisible(false);
            if (random.nextBoolean()) {
                victim.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 40, 0), this);
                flash(victim.position());
            }
            if (random.nextInt(3) == 0) warp(victim);
        }
        return hit;
    }

    @Override public boolean hurt(DamageSource source, float damage) {
        if (source.isBypassInvul()) return super.hurt(source, damage);
        if (level.isClientSide) return false;
        if (clone) {
            flash(position());
            discard();
            return true;
        }
        boolean result = super.hurt(source, damage);
        if (result && isAlive() && source.getEntity() instanceof LivingEntity attacker) {
            if (attacker instanceof Player player && source.getDirectEntity() == player && player.totalExperience > 0) {
                player.giveExperiencePoints(-Math.min(8, player.totalExperience));
                StarFx.spawn(level, player.position().add(0, 1, 0), StarFx.ORB, this, null);
            }
            if (warpCooldown == 0 && random.nextInt(3) == 0) {
                warp(attacker);
                warpCooldown = 50;
            }
        }
        return result;
    }

    @Override public void aiStep() {
        super.aiStep();
        if (!level.isClientSide && clone && tickCount > 200) {
            flash(position());
            discard();
        }
        if (!level.isClientSide && !isAlive()) setInvisible(false);
    }

    @Override protected void effects() {
        if (!isInvisible() && random.nextInt(3) == 0) {
            level.addParticle(ParticleTypes.END_ROD, getRandomX(1.4), getRandomY(), getRandomZ(1.4), 0, 0.01, 0);
        }
    }

    @Override public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        bar.setVisible(!clone);
    }

    @Override public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("clone", clone);
    }

    @Override public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        clone = tag.getBoolean("clone");
        if (clone) bar.setVisible(false);
    }

    @Override protected SoundEvent getAmbientSound() { return SoundEvents.AMETHYST_BLOCK_CHIME; }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.AMETHYST_BLOCK_BREAK; }
}
