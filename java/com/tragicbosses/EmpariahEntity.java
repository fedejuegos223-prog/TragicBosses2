package com.tragicbosses;

import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/** Empariah, el Yeti: poderes de hielo que ningún otro jefe usa. */
public class EmpariahEntity extends BossBase {
    public static final int BREATH = 1, SPIKES = 2, ICICLES = 3, ROAR = 4;
    private int cooldown = 60, roarCooldown;
    private Vec3 line = Vec3.ZERO, start = Vec3.ZERO;
    private final Vec3[] marks = new Vec3[3];
    private boolean hitOnce;

    public EmpariahEntity(EntityType<? extends EmpariahEntity> type, Level level) {
        super(type, level, BossEvent.BossBarColor.BLUE);
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 185).add(Attributes.ARMOR, 22)
                .add(Attributes.MOVEMENT_SPEED, 0.25).add(Attributes.ATTACK_DAMAGE, 16)
                .add(Attributes.FOLLOW_RANGE, 32).add(Attributes.KNOCKBACK_RESISTANCE, 1);
    }

    @Override protected net.minecraft.world.item.Item[] loot() {
        return new net.minecraft.world.item.Item[]{TragicBosses.EMP_HEART.get(), TragicBosses.EMP_HELMET.get(),
                TragicBosses.EMP_CHESTPLATE.get(), TragicBosses.EMP_LEGGINGS.get(), TragicBosses.EMP_BOOTS.get()};
    }

    private void send(ParticleOptions p, Vec3 at, int count, double spread, double speed) {
        if (level instanceof ServerLevel server) server.sendParticles(p, at.x, at.y, at.z, count, spread, spread, spread, speed);
    }

    @Override protected void think(LivingEntity target, double distance) {
        if (cooldown > 0) cooldown--;
        if (roarCooldown > 0) roarCooldown--;
        int action = action(), t = actionTicks();
        if (action != 0) {
            getNavigation().stop();
            setDeltaMovement(0, Math.min(0, getDeltaMovement().y), 0);
            if (action == BREATH) breathe(target, t);
            if (action == SPIKES && t <= 20) spike(t);
            if (action == ICICLES) icicles(t);
            if (action == ROAR && t == 15) roar();
            return;
        }
        if (cooldown > 0) return;
        if (getHealth() < getMaxHealth() / 2 && roarCooldown == 0 && distance < 9) {
            startAction(ROAR, 30);
            roarCooldown = 240;
            playSound(SoundEvents.POLAR_BEAR_WARNING, 4F, 0.5F);
        } else if (distance <= 9 && random.nextBoolean() && hasLineOfSight(target)) {
            lookAt(target, 180F, 30F);
            startAction(BREATH, 60);
        } else if (distance <= 18 && random.nextBoolean()) {
            start = position();
            line = new Vec3(target.getX() - getX(), 0, target.getZ() - getZ()).normalize();
            hitOnce = false;
            startAction(SPIKES, 32);
            playSound(SoundEvents.GLASS_PLACE, 3F, 0.5F);
        } else {
            for (int i = 0; i < marks.length; i++) {
                double spread = i == 0 ? 0 : 4;
                marks[i] = target.position().add(random.nextGaussian() * spread, 0, random.nextGaussian() * spread);
            }
            hitOnce = false;
            startAction(ICICLES, 40);
            playSound(SoundEvents.PLAYER_HURT_FREEZE, 3F, 0.5F);
        }
        cooldown = action() == ROAR ? 50 : isHyper() ? 60 : 90;
    }

    private void breathe(LivingEntity target, int t) {
        lookAt(target, 6F, 30F);
        Vec3 mouth = position().add(0, 2.6, 0);
        Vec3 aim = target.position().add(0, 1, 0).subtract(mouth).normalize();
        for (int i = 1; i <= 8; i++) send(ParticleTypes.SNOWFLAKE, mouth.add(aim.scale(i)), 3, i * 0.07, 0.02);
        Vec3 to = target.position().add(0, 1, 0).subtract(mouth);
        if (to.length() <= 9 && to.normalize().dot(aim) > 0.9 && hasLineOfSight(target)
                && new Vec3(to.x, 0, to.z).normalize().dot(Vec3.directionFromRotation(0, getYRot())) > 0.75) {
            target.setTicksFrozen(Math.min(target.getTicksRequiredToFreeze() + 40, target.getTicksFrozen() + 7));
            if (t % 20 == 0) target.hurt(DamageSource.FREEZE, 2F);
        }
        if (t % 10 == 0) playSound(SoundEvents.SNOW_BREAK, 2F, 0.5F);
    }

    // Picos que avanzan en línea recta: se esquivan moviéndose a un costado
    private void spike(int t) {
        Vec3 at = start.add(line.scale(2 + (20 - t) * 0.85));
        BlockParticleOption ice = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.PACKED_ICE.defaultBlockState());
        for (int h = 0; h < 6; h++) send(ice, at.add(0, h * 0.35, 0), 8 - h, 0.25 - h * 0.035, 0);
        if (t % 3 == 0) playSound(SoundEvents.GLASS_BREAK, 1.5F, 0.7F);
        if (hitOnce) return;
        for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, new AABB(at, at).inflate(1, 2, 1), e -> e != this)) {
            if (e.hurt(DamageSource.mobAttack(this), 12F)) {
                hitOnce = true;
                e.setDeltaMovement(e.getDeltaMovement().add(0, 0.5, 0));
                e.hurtMarked = true;
            }
        }
    }

    // Primero marcas en el suelo (1 segundo) y después caen
    private void icicles(int t) {
        BlockParticleOption ice = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.BLUE_ICE.defaultBlockState());
        for (Vec3 mark : marks) {
            if (mark == null) continue;
            if (t > 14) {
                for (int i = 0; i < 12; i++) {
                    double a = i * Math.PI / 6;
                    send(ParticleTypes.SNOWFLAKE, mark.add(Math.cos(a) * 1.3, 0.2, Math.sin(a) * 1.3), 1, 0, 0);
                }
            }
            if (t <= 20 && t > 8) {
                double height = (t - 8) * 0.6;
                for (int h = 0; h < 4; h++) send(ice, mark.add(0, height + h * 0.35, 0), 6, 0.1, 0);
            }
            if (t == 8) {
                send(ice, mark.add(0, 0.4, 0), 50, 0.7, 0.1);
                playSound(SoundEvents.GLASS_BREAK, 2F, 0.5F);
                if (!hitOnce) {
                    for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, new AABB(mark, mark).inflate(1.3, 2, 1.3), e -> e != this)) {
                        if (e.hurt(DamageSource.mobAttack(this), 8F)) hitOnce = true;
                    }
                }
            }
        }
    }

    private void roar() {
        playSound(SoundEvents.RAVAGER_ROAR, 4F, 0.4F);
        send(ParticleTypes.SNOWFLAKE, position().add(0, 2, 0), 250, 2.5, 0.35);
        for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(7), e -> e != this)) {
            e.hurt(DamageSource.mobAttack(this), 4F);
            knock(e, 1.8, 0.5);
        }
    }

    @Override protected void effects() {
        if (random.nextInt(isHyper() ? 1 : 3) == 0) {
            level.addParticle(ParticleTypes.SNOWFLAKE, getRandomX(1), getRandomY(), getRandomZ(1), 0, -0.02, 0);
        }
    }

    @Override public boolean doHurtTarget(net.minecraft.world.entity.Entity target) {
        return action() == 0 && super.doHurtTarget(target);
    }

    @Override public boolean canFreeze() { return false; }
    @Override protected SoundEvent getAmbientSound() { return SoundEvents.POLAR_BEAR_AMBIENT; }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.POLAR_BEAR_HURT; }
}
