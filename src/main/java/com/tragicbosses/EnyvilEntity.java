package com.tragicbosses;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;

/** Enyvil: rayos oscuros, rayo tractor, mirada del terror y cristales protectores. */
public class EnyvilEntity extends BossBase {
    public static final int BOLTS = 1, BEAM = 2, FEAR = 3, CRYSTALS = 4;
    private int cooldown = 60, crystalCooldown = 100;
    private EnyvilFx crystals;

    public EnyvilEntity(EntityType<? extends EnyvilEntity> type, Level level) {
        super(type, level, BossEvent.BossBarColor.PURPLE);
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 600).add(Attributes.ARMOR, 20)
                .add(Attributes.MOVEMENT_SPEED, 0.24).add(Attributes.ATTACK_DAMAGE, 22)
                .add(Attributes.FOLLOW_RANGE, 48).add(Attributes.KNOCKBACK_RESISTANCE, 1);
    }

    @Override protected net.minecraft.world.item.Item[] loot() {
        return new net.minecraft.world.item.Item[]{EnyvilRegistry.HEART, EnyvilRegistry.HELMET,
                EnyvilRegistry.CHESTPLATE, EnyvilRegistry.LEGGINGS, EnyvilRegistry.BOOTS};
    }

    @Override protected void think(LivingEntity target, double distance) {
        if (cooldown > 0) cooldown--;
        if (crystalCooldown > 0) crystalCooldown--;
        getLookControl().setLookAt(target, 20F, 40F);
        int action = action(), t = actionTicks();
        if (action != 0) {
            getNavigation().stop();
            // Tormenta: tandas de rayos donde está el objetivo
            if (action == BOLTS && t % 10 == 0) {
                EnyvilFx.spawn(level, target.position(), EnyvilFx.BOLT, this, target);
                if (isHyper()) {
                    EnyvilFx.spawn(level, target.position().add(random.nextInt(9) - 4, 0, random.nextInt(9) - 4),
                            EnyvilFx.BOLT, this, target);
                }
            }
            return;
        }
        if (cooldown > 0) return;
        if (crystalCooldown == 0 && (crystals == null || !crystals.isAlive())) {
            startAction(CRYSTALS, 30);
            crystals = EnyvilFx.spawn(level, position(), EnyvilFx.SHIELD, this, target);
            crystalCooldown = 600;
            playSound(SoundEvents.AMETHYST_BLOCK_CHIME, 4F, 0.5F);
        } else if (distance > 7 && random.nextInt(3) == 0 && hasLineOfSight(target)) {
            startAction(BEAM, 60);
            EnyvilFx.spawn(level, position(), EnyvilFx.BEAM, this, target);
            playSound(SoundEvents.GUARDIAN_ATTACK, 4F, 0.5F);
        } else if (random.nextInt(4) == 0 && distance < 24) {
            startAction(FEAR, 45);
            EnyvilFx.spawn(level, target.position(), EnyvilFx.FEAR, this, target);
            playSound(SoundEvents.WARDEN_SONIC_CHARGE, 3F, 0.6F);
        } else {
            startAction(BOLTS, isHyper() ? 50 : 31);
            playSound(SoundEvents.TRIDENT_THUNDER, 3F, 0.6F);
        }
        cooldown = isHyper() ? 70 : 100;
    }

    @Override public boolean hurt(DamageSource source, float damage) {
        if (!level.isClientSide && crystals != null && crystals.isAlive() && source.getEntity() != null) {
            damage *= 0.25F;
            boolean hit = super.hurt(source, damage);
            if (hit) {
                crystals.breakCrystal();
                playSound(SoundEvents.GLASS_BREAK, 3F, 0.6F);
            }
            return hit;
        }
        return super.hurt(source, damage);
    }

    @Override public boolean doHurtTarget(Entity target) {
        if (action() != 0) return false;
        return super.doHurtTarget(target);
    }

    @Override protected void effects() {
        for (int i = 0; i < (isHyper() ? 3 : 1); i++) {
            level.addParticle(ParticleTypes.PORTAL, getRandomX(0.8), getRandomY(), getRandomZ(0.8), 0, -0.2, 0);
        }
    }

    @Override protected SoundEvent getAmbientSound() { return SoundEvents.ELDER_GUARDIAN_AMBIENT; }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.ELDER_GUARDIAN_HURT; }
}
