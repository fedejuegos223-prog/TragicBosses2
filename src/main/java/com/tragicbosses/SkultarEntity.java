package com.tragicbosses;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Skeleton;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Skultar, la parca: guadaña voladora, siega que roba vida, huesos alzados y sentencia de muerte. */
public class SkultarEntity extends BossBase {
    public static final int THROW = 1, REAP = 2, SUMMON = 3, DOOM = 4;
    private int cooldown = 50, summonCooldown = 100;
    private float doomDamage;

    public SkultarEntity(EntityType<? extends SkultarEntity> type, Level level) {
        super(type, level, BossEvent.BossBarColor.WHITE);
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 295).add(Attributes.ARMOR, 20)
                .add(Attributes.MOVEMENT_SPEED, 0.27).add(Attributes.ATTACK_DAMAGE, 20)
                .add(Attributes.FOLLOW_RANGE, 36).add(Attributes.KNOCKBACK_RESISTANCE, 1);
    }

    @Override protected net.minecraft.world.item.Item[] loot() {
        return new net.minecraft.world.item.Item[]{SkultarRegistry.HEART, SkultarRegistry.HELMET,
                SkultarRegistry.CHESTPLATE, SkultarRegistry.LEGGINGS, SkultarRegistry.BOOTS};
    }

    @Override protected void think(LivingEntity target, double distance) {
        if (cooldown > 0) cooldown--;
        if (summonCooldown > 0) summonCooldown--;
        int action = action(), t = actionTicks();
        if (action != 0) {
            getNavigation().stop();
            setDeltaMovement(0, Math.min(0, getDeltaMovement().y), 0);
            lookAt(target, 12F, 30F);
            if (action == THROW && t == 12) {
                SkultarFx.spawn(level, position().add(0, 2, 0), SkultarFx.SCYTHE, this, target);
                playSound(SoundEvents.TRIDENT_THROW, 3F, 0.5F);
            }
            if (action == REAP && t == 10) reap();
            if (action == SUMMON && t == 15) summon(target);
            if (action == DOOM && t == 1 && target.isAlive() && hasLineOfSight(target)) {
                target.hurt(DamageSource.indirectMagic(this, this), 18F);
                playSound(SoundEvents.WITHER_BREAK_BLOCK, 2F, 0.6F);
            }
            return;
        }
        if (cooldown > 0) return;
        if (distance <= 5.5) {
            startAction(REAP, 24);
            playSound(SoundEvents.TRIDENT_RIPTIDE_1, 2F, 0.5F);
        } else if (summonCooldown == 0) {
            startAction(SUMMON, 30);
            summonCooldown = 400;
            playSound(SoundEvents.EVOKER_PREPARE_SUMMON, 3F, 0.6F);
        } else if (random.nextInt(3) == 0 && hasLineOfSight(target)) {
            // sentencia: 3 segundos para golpearlo o esconderse
            startAction(DOOM, 60);
            doomDamage = 0;
            SkultarFx.spawn(level, target.position(), SkultarFx.DOOM, this, target);
            playSound(SoundEvents.BELL_BLOCK, 4F, 0.5F);
        } else {
            startAction(THROW, 24);
        }
        cooldown = isHyper() ? 50 : 80;
    }

    private void reap() {
        SkultarFx.spawn(level, position().add(0, 1.2, 0), SkultarFx.SLASH, this, null);
        playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 3F, 0.5F);
        Vec3 look = Vec3.directionFromRotation(0, getYRot());
        for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(4.5), e -> e != this && !(e instanceof Skeleton))) {
            Vec3 to = new Vec3(e.getX() - getX(), 0, e.getZ() - getZ());
            if (to.length() > 5.5 || to.normalize().dot(look) < 0.1) continue;
            if (e.hurt(DamageSource.mobAttack(this), 16F)) {
                heal(8F);
                knock(e, 1.1, 0.3);
            }
        }
    }

    private void summon(LivingEntity target) {
        int alive = level.getEntitiesOfClass(Skeleton.class, getBoundingBox().inflate(24), s -> s.getTags().contains("skultar")).size();
        for (int i = alive; i < 3; i++) {
            Skeleton minion = new Skeleton(EntityType.SKELETON, level);
            double a = i * Math.PI * 2 / 3;
            minion.moveTo(getX() + Math.cos(a) * 2.5, getY(), getZ() + Math.sin(a) * 2.5, getYRot(), 0);
            minion.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.IRON_SWORD));
            minion.setItemSlot(EquipmentSlot.HEAD, new ItemStack(Items.LEATHER_HELMET));
            minion.setDropChance(EquipmentSlot.MAINHAND, 0F);
            minion.setDropChance(EquipmentSlot.HEAD, 0F);
            minion.addTag("skultar");
            minion.setTarget(target);
            level.addFreshEntity(minion);
            SkultarFx.spawn(level, minion.position(), SkultarFx.RISE, this, null);
        }
    }

    @Override public boolean hurt(DamageSource source, float damage) {
        if (!source.isBypassInvul() && source.getEntity() instanceof Skeleton) return false;
        boolean result = super.hurt(source, damage);
        // golpearlo lo suficiente rompe la sentencia
        if (result && !level.isClientSide && action() == DOOM && (doomDamage += damage) >= 10F) {
            startAction(0, 0);
            playSound(SoundEvents.GLASS_BREAK, 3F, 0.5F);
        }
        return result;
    }

    @Override public boolean doHurtTarget(Entity target) {
        if (action() != 0) return false;
        boolean hit = super.doHurtTarget(target);
        if (hit && target instanceof LivingEntity victim) victim.addEffect(new MobEffectInstance(MobEffects.WITHER, 60, 0), this);
        return hit;
    }

    @Override protected void effects() {
        if (random.nextInt(isHyper() ? 1 : 3) == 0) {
            level.addParticle(ParticleTypes.SOUL, getRandomX(1), getRandomY(), getRandomZ(1), 0, 0.02, 0);
        }
    }

    @Override protected SoundEvent getAmbientSound() { return SoundEvents.WITHER_SKELETON_AMBIENT; }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.WITHER_SKELETON_HURT; }
}
