package com.tragicbosses.apis;

import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PowerableMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.LargeFireball;
import net.minecraft.world.entity.projectile.SmallFireball;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.ForgeEventFactory;

/** Apis, portado de EntityApis (TragicMC 2). */
public class ApisEntity extends Monster implements PowerableMob {
    private static final EntityDataAccessor<Integer> CHARGE = data();
    private static final EntityDataAccessor<Integer> REFLECT = data();
    private static final EntityDataAccessor<Integer> STOMP = data();
    private static final EntityDataAccessor<Integer> ATTACK = data();
    private static final EntityDataAccessor<Integer> HURT = data();
    private static final float DAMAGE_CAP = 25F;

    private final ServerBossEvent bar = new ServerBossEvent(getDisplayName(),
            BossEvent.BossBarColor.YELLOW, BossEvent.BossBarOverlay.PROGRESS);
    private int reflectionBuffer;

    private static EntityDataAccessor<Integer> data() {
        return SynchedEntityData.defineId(ApisEntity.class, EntityDataSerializers.INT);
    }

    public ApisEntity(EntityType<? extends ApisEntity> type, Level level) {
        super(type, level);
        maxUpStep = 2.0F;
        xpReward = 550;
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 215.0).add(Attributes.MOVEMENT_SPEED, 0.375)
                .add(Attributes.ATTACK_DAMAGE, 12.0).add(Attributes.FOLLOW_RANGE, 32.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0).add(Attributes.ARMOR, 16.0);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.0, true));
        goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.75));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 48F));
        targetSelector.addGoal(2, new HurtByTargetGoal(this));
        targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(CHARGE, 0);
        entityData.define(REFLECT, 0);
        entityData.define(STOMP, 0);
        entityData.define(ATTACK, 0);
        entityData.define(HURT, 0);
    }

    public int chargeTicks() { return entityData.get(CHARGE); }
    public int stompTicks() { return entityData.get(STOMP); }
    public int attackAnim() { return entityData.get(ATTACK); }
    public int hurtAnim() { return entityData.get(HURT); }
    public boolean isCharging() { return chargeTicks() > 0; }
    public boolean isStomping() { return stompTicks() > 0; }
    public boolean isReflecting() { return entityData.get(REFLECT) > 0; }

    @Override
    public boolean isPowered() {
        return isReflecting() && isAlive();
    }

    private void countDown(EntityDataAccessor<Integer> key) {
        int v = entityData.get(key);
        if (v > 0) entityData.set(key, v - 1);
    }

    @Override
    public void aiStep() {
        if (isStomping()) {
            getNavigation().stop();
            setDeltaMovement(0, -0.2, 0);
            fallDistance = 0F;
        }
        super.aiStep();
        if (!level.isClientSide) return;
        if (isStomping()) {
            int count = stompTicks() <= 2 ? 38 : 2;
            for (int i = 0; i < count; i++) {
                level.addParticle(ParticleTypes.FLAME, getRandomX(1.0), getY() + random.nextDouble() * 0.15,
                        getRandomZ(1.0), random.nextDouble() - random.nextDouble(), random.nextDouble() * 0.25,
                        random.nextDouble() - random.nextDouble());
            }
        } else if (isCharging()) {
            level.addParticle(ParticleTypes.CRIT, getRandomX(1.0), getY() + 0.45 + random.nextDouble() * 0.75,
                    getRandomZ(1.0), 0, 0, 0);
        }
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        bar.setProgress(getHealth() / getMaxHealth());

        if (isStomping()) {
            countDown(STOMP);
            entityData.set(CHARGE, 0);
            entityData.set(ATTACK, 0);
        }
        countDown(CHARGE);
        countDown(ATTACK);
        countDown(HURT);
        if (isReflecting()) {
            reflectionBuffer = 160;
            countDown(REFLECT);
            if (onGround && tickCount % 2 == 0 && random.nextInt(4) == 0 && level.isDay()
                    && getHealth() <= getMaxHealth() / 4F) {
                spreadFire();
            }
        } else if (reflectionBuffer > 0) {
            reflectionBuffer--;
        }

        if (stompTicks() == 1) stompImpact();

        LivingEntity target = getTarget();
        if (target == null) return;
        float distance = distanceTo(target);

        if (onGround && !isCharging() && !isStomping()) {
            boolean near = distance >= 2F && distance <= 8F && random.nextInt(32) == 0 && hasLineOfSight(target);
            boolean mid = distance >= 6F && distance <= 12F && random.nextInt(48) == 0;
            if (near || mid) {
                charge(target, 1.5, 0.4, random.nextFloat() * (near ? 0.5F : 1F), false);
            } else if (distance >= 12F && random.nextInt(48) == 0) {
                charge(target, 2.8, 0.6, random.nextFloat() + 0.5F, true);
            }
        }
        if (tickCount % 3 == 0 && onGround && distance <= 6F && !isCharging() && !isStomping()
                && random.nextInt(48) == 0) {
            playSound(SoundEvents.RAVAGER_ROAR, 1.8F, 1.0F);
            entityData.set(STOMP, 40);
        }
        if (distance >= 10F && random.nextInt(8) == 0 && !isCharging() && !isStomping()) {
            shoot(target, distance);
        }
        if (reflectionBuffer == 0 && tickCount % 20 == 0 && !isReflecting()) {
            entityData.set(REFLECT, 160);
        }
    }

    private void charge(LivingEntity target, double speed, double keep, float blast, boolean leap) {
        if (random.nextInt(3) == 0) {
            level.explode(this, getX(), getY(), getZ(), blast, Explosion.BlockInteraction.NONE);
        }
        double dx = target.getX() - getX();
        double dy = target.getY() - getY();
        double dz = target.getZ() - getZ();
        double length = Math.max(0.001, Math.sqrt(dx * dx + dz * dz + (leap ? 0 : dy * dy)));
        Vec3 old = getDeltaMovement();
        double vy = leap ? 0.45 : dy / length * 0.22 + old.y * 0.2;
        setDeltaMovement(dx / length * speed + old.x * keep, vy, dz / length * speed + old.z * keep);
        setYRot(-((float) Math.atan2(dx, dz)) * 180F / (float) Math.PI);
        hasImpulse = true;
        entityData.set(CHARGE, 10);
    }

    private void stompImpact() {
        for (Entity e : level.getEntities(this, getBoundingBox().inflate(6))) {
            float damage = 8F - distanceTo(e);
            if (damage > 0F) e.hurt(DamageSource.mobAttack(this), damage);
        }
        boolean grief = ForgeEventFactory.getMobGriefingEvent(level, this);
        level.explode(this, getX(), getY(), getZ(), 4.0F + random.nextFloat() * 1.225F,
                grief ? Explosion.BlockInteraction.BREAK : Explosion.BlockInteraction.NONE);
    }

    private void spreadFire() {
        if (!ForgeEventFactory.getMobGriefingEvent(level, this)) return;
        for (BlockPos pos : BlockPos.betweenClosed(blockPosition().offset(-1, 0, -1), blockPosition().offset(1, 0, 1))) {
            if (level.isEmptyBlock(pos) && BaseFireBlock.getState(level, pos).canSurvive(level, pos)) {
                level.setBlockAndUpdate(pos, BaseFireBlock.getState(level, pos));
            }
        }
    }

    private void shoot(LivingEntity target, float distance) {
        double spread = Math.sqrt(distance) * 0.95;
        double dx = target.getX() - getX() + random.nextGaussian() * spread;
        double dy = target.getY(0.33) - getY(1.0);
        double dz = target.getZ() - getZ() + random.nextGaussian() * spread;
        int type = random.nextInt(6);
        if (type == 0) {
            LargeFireball ball = new LargeFireball(level, this, dx, dy, dz, 1);
            ball.setPos(getX(), getY(1.0), getZ());
            level.addFreshEntity(ball);
        } else if (type <= 2) {
            SolarBomb bomb = new SolarBomb(level, this);
            bomb.setPos(getX(), getY(1.0), getZ());
            bomb.shoot(dx, dy, dz, 0.9F, 0F);
            level.addFreshEntity(bomb);
        } else {
            for (int i = 0; i < 3; i++) {
                SmallFireball ball = new SmallFireball(level, this, dx + random.nextGaussian() * spread, dy,
                        dz + random.nextGaussian() * spread);
                ball.setPos(getX(), getY(1.0), getZ());
                level.addFreshEntity(ball);
            }
        }
        playSound(SoundEvents.BLAZE_SHOOT, 1F, 0.8F);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (level.isClientSide || source.isExplosion()) return false;
        Entity attacker = source.getEntity();
        if (isReflecting() && attacker != null && !(attacker instanceof ApisEntity)) {
            if (amount > 3F) attacker.hurt(DamageSource.thorns(this), amount / 2F + 1F);
            playSound(SoundEvents.SHIELD_BLOCK, 1F, 1F);
            return false;
        }
        if (attacker instanceof Player player) {
            ItemStack held = player.getMainHandItem();
            if (!held.isEmpty()) {
                if (!(held.getItem() instanceof BowItem)) {
                    held.hurtAndBreak(random.nextInt(2) + 1, player,
                            p -> p.broadcastBreakEvent(net.minecraft.world.InteractionHand.MAIN_HAND));
                }
            } else if (getHealth() <= getMaxHealth() / 2F) {
                player.hurt(DamageSource.mobAttack(this), 5F);
                player.setSecondsOnFire(random.nextInt(8) + 4);
            } else {
                player.hurt(DamageSource.mobAttack(this), 3F);
            }
        }
        if (!source.isProjectile()) amount *= 0.425F;
        if (attacker instanceof Player) amount = Math.min(amount, DAMAGE_CAP);
        if (hurtAnim() == 0 && !isCharging() && !isStomping()) entityData.set(HURT, 10);
        return super.hurt(source, amount);
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        if (isStomping()) return false;
        boolean hit = super.doHurtTarget(target);
        if (hit) {
            if (getHealth() <= getMaxHealth() / 2F) target.setSecondsOnFire(8 + random.nextInt(12));
            if (isCharging()) {
                Vec3 m = target.getDeltaMovement();
                target.setDeltaMovement(m.x * 2.2, m.y + 0.56, m.z * 2.2);
                target.hurtMarked = true;
            } else if (attackAnim() == 0) {
                entityData.set(ATTACK, 10);
            }
        }
        return hit;
    }

    @Override
    protected void doPush(Entity entity) {
        super.doPush(entity);
        if (!level.isClientSide && isReflecting() && tickCount % 10 == 0 && entity instanceof LivingEntity) {
            entity.hurt(DamageSource.mobAttack(this), 1F);
        }
    }

    @Override
    protected void dropAllDeathLoot(DamageSource source) {}

    /** Muerte igual a la de Aegar: se eleva, estalla y suelta el botín a los 8 segundos. */
    @Override
    protected void tickDeath() {
        deathTime++;
        setNoGravity(true);
        setDeltaMovement(Vec3.ZERO);
        setPos(getX(), getY() + 0.02, getZ());
        if (level.isClientSide) {
            if (deathTime % 4 == 0) level.addParticle(ParticleTypes.EXPLOSION, true,
                    getRandomX(1), getRandomY(), getRandomZ(1), 0, 0, 0);
            if (deathTime >= 158) level.addParticle(ParticleTypes.EXPLOSION_EMITTER, true,
                    getX(), getY() + 1.5, getZ(), 0, 0, 0);
            return;
        }
        bar.setProgress(0);
        if (deathTime % 20 == 0) playSound(SoundEvents.GENERIC_EXPLODE, 1.5F, 1.2F);
        if (deathTime >= 160 && !isRemoved()) {
            for (Item item : new Item[] {ApisRegistry.HEART, ApisRegistry.HELMET, ApisRegistry.CHESTPLATE,
                    ApisRegistry.LEGGINGS, ApisRegistry.BOOTS}) {
                ItemEntity drop = spawnAtLocation(item);
                if (drop != null) drop.setExtendedLifetime();
            }
            net.minecraft.world.entity.ExperienceOrb.award(
                    (net.minecraft.server.level.ServerLevel) level, position(), xpReward);
            remove(Entity.RemovalReason.KILLED);
        }
    }

    /** De noche pierde la mitad de la armadura. */
    @Override
    public int getArmorValue() {
        int armor = super.getArmorValue();
        return level.isDay() ? armor : armor / 2;
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source) {
        return false;
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return false;
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        bar.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        bar.removePlayer(player);
    }

    @Override
    public void setCustomName(Component name) {
        super.setCustomName(name);
        bar.setName(getDisplayName());
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("reflectionTicks", entityData.get(REFLECT));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        entityData.set(REFLECT, tag.getInt("reflectionTicks"));
        if (hasCustomName()) bar.setName(getDisplayName());
    }

    @Override
    protected SoundEvent getAmbientSound() { return SoundEvents.RAVAGER_AMBIENT; }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.RAVAGER_HURT; }

    @Override
    protected SoundEvent getDeathSound() { return SoundEvents.ENDER_DRAGON_DEATH; }

    @Override
    public int getAmbientSoundInterval() { return 120; }
}
