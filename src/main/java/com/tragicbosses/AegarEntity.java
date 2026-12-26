package com.tragicbosses;

import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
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
import net.minecraft.world.damagesource.EntityDamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.AbstractGolem;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.entity.PartEntity;
import net.minecraftforge.event.ForgeEventFactory;

public class AegarEntity extends Monster {
    private static final EntityDataAccessor<Boolean> HYPER = SynchedEntityData.defineId(AegarEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> STUN = intData(), SHOCK = intData(), ATTACK = intData(),
            HURT = intData(), BEAM = intData(), RING = intData(), LASER = intData(), MORTAR = intData(), AUTO = intData(), TARGET = intData();
    private static final EntityDataAccessor<Boolean> BROKEN = SynchedEntityData.defineId(AegarEntity.class, EntityDataSerializers.BOOLEAN);
    private static final AttributeModifier SPEED = new AttributeModifier(
            UUID.fromString("8771eb81-724e-4d6b-91a4-d7e2cd17f82c"), "aegarSpeedBuff", 0.156, AttributeModifier.Operation.ADDITION);

    private final AegarPart body = new AegarPart(this, 0.6F, 1.1F);
    private final AegarPart crystal = new AegarPart(this, 0.95F, 0.95F);
    private final AegarPart head = new AegarPart(this, 0.6F, 0.7F);
    private final AegarPart claw = new AegarPart(this, 0.9F, 3.0F);
    private final AegarPart cannon = new AegarPart(this, 0.9F, 3.0F);
    private final AegarPart[] parts = {crystal, body, head, claw, cannon};
    private final ServerBossEvent bar = new ServerBossEvent(getDisplayName(), BossEvent.BossBarColor.GREEN, BossEvent.BossBarOverlay.PROGRESS);
    private float crystalHealth = 100;

    private static EntityDataAccessor<Integer> intData() {
        return SynchedEntityData.defineId(AegarEntity.class, EntityDataSerializers.INT);
    }

    public AegarEntity(EntityType<? extends AegarEntity> type, Level level) {
        super(type, level);
        this.maxUpStep = 2.0F;
        this.xpReward = 500;
        this.setId(ENTITY_COUNTER.getAndAdd(parts.length + 1) + 1);
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 200).add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.ATTACK_DAMAGE, 26).add(Attributes.FOLLOW_RANGE, 32)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.ARMOR, 24);
    }

    @Override protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.0, true));
        goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 1.0));
        goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 32.0F));
        targetSelector.addGoal(2, new HurtByTargetGoal(this));
        targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Player.class, true));
        targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, AbstractGolem.class, true));
    }

    @Override protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(HYPER, false);
        entityData.define(BROKEN, false);
        for (var d : new EntityDataAccessor[]{STUN, SHOCK, ATTACK, HURT, BEAM, RING, LASER, MORTAR, AUTO, TARGET}) {
            @SuppressWarnings("unchecked") EntityDataAccessor<Integer> data = d;
            entityData.define(data, 0);
        }
    }

    public boolean isHyper() { return entityData.get(HYPER); }
    public boolean isCrystalBroken() { return entityData.get(BROKEN); }
    public int beamTicks() { return entityData.get(BEAM); }
    public Entity beamTarget() { return level.getEntity(entityData.get(TARGET)); }
    public int stunTicks() { return entityData.get(STUN); }
    public int shockTicks() { return entityData.get(SHOCK); }
    public int attackTicks() { return entityData.get(ATTACK); }
    public int hurtTicks() { return entityData.get(HURT); }
    public int laserTicks() { return entityData.get(LASER); }
    public int mortarTicks() { return entityData.get(MORTAR); }
    public int autoTicks() { return entityData.get(AUTO); }

    private void countDown(EntityDataAccessor<Integer> d) {
        if (entityData.get(d) > 0) entityData.set(d, entityData.get(d) - 1);
    }

    private void stopAbilities() {
        entityData.set(SHOCK, 0);
        entityData.set(LASER, 0);
        entityData.set(MORTAR, 0);
        entityData.set(AUTO, 0);
    }

    private boolean canUseAbility() {
        return stunTicks() == 0 && shockTicks() == 0 && laserTicks() == 0 && mortarTicks() == 0 && autoTicks() == 0;
    }

    @Override public void aiStep() {
        if (stunTicks() > 0 || shockTicks() > 0 || laserTicks() > 0 || mortarTicks() > 20) {
            getNavigation().stop();
            setDeltaMovement(0, stunTicks() > 0 ? -0.1 : 0, 0);
        }
        super.aiStep();
        moveParts();
        if (!isAlive()) return;
        if (level.isClientSide) {
            spawnParticles();
            return;
        }
        for (var d : new EntityDataAccessor[]{STUN, SHOCK, ATTACK, HURT, BEAM, RING, LASER, MORTAR, AUTO}) {
            @SuppressWarnings("unchecked") EntityDataAccessor<Integer> data = d;
            countDown(data);
        }
        bar.setProgress(getHealth() / getMaxHealth());

        if (!isHyper() && isAlive() && getHealth() <= getMaxHealth() / 2) {
            enterFury();
        }

        var speed = getAttribute(Attributes.MOVEMENT_SPEED);
        if (isHyper() && !speed.hasModifier(SPEED)) speed.addTransientModifier(SPEED);

        LivingEntity target = getTarget();
        if (target == null || !target.isAlive() || stunTicks() > 0) {
            stopAbilities();
            entityData.set(TARGET, 0);
            return;
        }
        entityData.set(TARGET, target.getId());
        float dist = distanceTo(target);

        if (canUseAbility() && dist >= 8 && random.nextInt(64) == 0) entityData.set(LASER, 40);
        if (canUseAbility() && isHyper() && dist >= 4 && random.nextInt(128) == 0) entityData.set(AUTO, 100 + random.nextInt(80));
        if ((laserTicks() == 5 || (autoTicks() > 20 && autoTicks() % 5 == 0)) && hasLineOfSight(target)) fireLaser(target, autoTicks() > 20);
        if (laserTicks() > 0 && !hasLineOfSight(target)) entityData.set(LASER, 0);

        if (canUseAbility() && dist <= 6 && onGround && random.nextInt(isHyper() ? 48 : 128) == 0) {
            playSound(SoundEvents.WARDEN_SONIC_CHARGE, 1.0F, 1.0F);
            entityData.set(SHOCK, 60);
        }
        if (shockTicks() == 5) shockwave();

        if (canUseAbility() && isHyper() && dist > 12 && random.nextInt(128) == 0) entityData.set(MORTAR, 100);
        if (mortarTicks() > 20 && mortarTicks() % 20 == 0) fireMortar(target);
    }

    private void enterFury() {
        if (isHyper() || !isAlive()) return;
        entityData.set(HYPER, true);
        setHealth(Math.min(getMaxHealth(), getHealth() + 20));
        bar.setColor(BossEvent.BossBarColor.RED);
        playSound(SoundEvents.WITHER_SPAWN, 1.0F, 1.4F);
    }

    // Muerte al estilo del dragón: se eleva, estalla en luz y recién entonces suelta el botín
    @Override protected void dropAllDeathLoot(DamageSource source) {}

    @Override protected void tickDeath() {
        deathTime++;
        setNoGravity(true);
        setDeltaMovement(Vec3.ZERO);
        setPos(getX(), getY() + 0.02, getZ());
        if (level.isClientSide) {
            if (deathTime % 4 == 0) level.addParticle(ParticleTypes.EXPLOSION, true, getRandomX(1), getRandomY(), getRandomZ(1), 0, 0, 0);
            if (deathTime >= 158) level.addParticle(ParticleTypes.EXPLOSION_EMITTER, true, getX(), getY() + 2.5, getZ(), 0, 0, 0);
            return;
        }
        bar.setProgress(0);
        if (deathTime % 20 == 0) playSound(SoundEvents.GENERIC_EXPLODE, 1.5F, 1.2F);
        if (deathTime >= 160 && !isRemoved()) {
            for (var item : new net.minecraft.world.item.Item[]{TragicBosses.AEGAR_HEART.get(), TragicBosses.HELMET.get(),
                    TragicBosses.CHESTPLATE.get(), TragicBosses.LEGGINGS.get(), TragicBosses.BOOTS.get()}) {
                var drop = spawnAtLocation(item);
                if (drop != null) drop.setExtendedLifetime();
            }
            net.minecraft.world.entity.ExperienceOrb.award((ServerLevel) level, position(), xpReward);
            remove(Entity.RemovalReason.KILLED);
        }
    }

    private void moveParts() {
        float yaw = yBodyRot * ((float) Math.PI / 180F);
        double sin = Math.sin(yaw), cos = Math.cos(yaw);
        movePart(head, sin * 0.03, 4.15, cos * 0.03);
        movePart(crystal, sin * 0.03, 3.12, cos * 0.03);
        movePart(body, sin * 0.03, 2.0, cos * 0.03);
        movePart(cannon, cos * 1.2, 0.7, sin * 1.2);
        movePart(claw, -cos * 1.2, 0.7, -sin * 1.2);
    }

    private void movePart(AegarPart part, double x, double y, double z) {
        Vec3 old = part.position();
        part.setPos(getX() + x, getY() + y, getZ() + z);
        part.xo = part.xOld = old.x;
        part.yo = part.yOld = old.y;
        part.zo = part.zOld = old.z;
    }

    private void spawnParticles() {
        ParticleOptions color = isHyper() ? DustParticleOptions.REDSTONE : ParticleTypes.HAPPY_VILLAGER;
        level.addParticle(color, crystal.getRandomX(2), crystal.getRandomY(), crystal.getRandomZ(2), 0, 0, 0);
        if (hurtTicks() >= 8) {
            for (int i = 0; i < 12; i++) level.addParticle(color, getRandomX(1), getRandomY(), getRandomZ(1), 0, 0, 0);
        }
        if (mortarTicks() > 20) {
            for (int i = 0; i < 16; i++) level.addParticle(DustParticleOptions.REDSTONE, getRandomX(5), getRandomY(), getRandomZ(5), 0, 0, 0);
        }
        if (laserTicks() > 20 || autoTicks() > 20) {
            level.addParticle(ParticleTypes.FLAME, getRandomX(0.3), getY() + 2.25 + random.nextDouble(), getRandomZ(0.3), 0, 0, 0);
        }
        if (shockTicks() > 7) {
            for (int i = 0; i < 12; i++) level.addParticle(ParticleTypes.SMOKE, getRandomX(1.2), getRandomY(), getRandomZ(1.2), 0, 0.3, 0);
        }
        int ring = entityData.get(RING);
        if (ring > 0) {
            double radius = (15 - ring) * 0.55;
            for (int i = 0; i < 48; i++) {
                double angle = i * Math.PI / 24;
                double x = getX() + Math.cos(angle) * radius, z = getZ() + Math.sin(angle) * radius;
                level.addParticle(ParticleTypes.CLOUD, true, x, getY() + 0.2, z, 0, 0.02, 0);
                if (i % 2 == 0) level.addParticle(ParticleTypes.SOUL_FIRE_FLAME, true, x, getY() + 0.4, z, 0, 0.05, 0);
            }
        }
        if (!isCrystalBroken() && tickCount % 3 == 0) {
            level.addParticle(ParticleTypes.END_ROD, crystal.getRandomX(1), crystal.getRandomY(), crystal.getRandomZ(1), 0, 0.01, 0);
        }
    }

    private static class LaserDamage extends EntityDamageSource {
        LaserDamage(Entity source) {
            super("mob", source);
            bypassArmor();
        }
    }

    private void fireLaser(LivingEntity target, boolean burst) {
        entityData.set(BEAM, burst ? 4 : 16);
        playSound(SoundEvents.BLAZE_SHOOT, 1.0F, 1.6F);
        target.hurt(new LaserDamage(this), burst ? 2.0F : 4.0F);
    }

    private void fireMortar(LivingEntity target) {
        double dx = target.getX() - getX(), dz = target.getZ() - getZ();
        double spread = Math.sqrt(distanceTo(target)) * 0.975;
        CrystalMortar mortar = new CrystalMortar(level, this,
                dx + random.nextGaussian() * spread, random.nextInt(4), dz + random.nextGaussian() * spread);
        mortar.setPos(getX() + dx * 0.043, getY() + getBbHeight() + 0.5, getZ() + dz * 0.043);
        mortar.setDeltaMovement(0, 0.36 * spread * 0.5, 0);
        level.addFreshEntity(mortar);
        playSound(SoundEvents.AMETHYST_BLOCK_CHIME, 2.0F, 0.6F);
    }

    private void shockwave() {
        entityData.set(RING, 14);
        boolean grief = ForgeEventFactory.getMobGriefingEvent(level, this);
        level.explode(this, getX(), getY(), getZ(), 3.0F + 2.0F * random.nextFloat(),
                grief ? Explosion.BlockInteraction.DESTROY : Explosion.BlockInteraction.NONE);
        for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(6), e -> e != this)) {
            e.hurt(DamageSource.mobAttack(this), 16.0F);
            e.setDeltaMovement(e.getDeltaMovement().multiply(3.2, 1, 3.2).add(0, 0.25, 0));
            e.hurtMarked = true;
        }
    }

    @Override public boolean doHurtTarget(Entity target) {
        if (attackTicks() > 0 || stunTicks() > 0 || shockTicks() > 0 || laserTicks() > 0 || distanceTo(target) > 4.2F) return false;
        boolean hit = super.doHurtTarget(target);
        if (hit) {
            entityData.set(ATTACK, 20);
            target.setDeltaMovement(target.getDeltaMovement().multiply(2.35, 1, 2.35));
            target.hurtMarked = true;
        }
        return hit;
    }

    // Los jugadores tienen que golpear las partes; el cristal es el punto débil
    @Override public boolean hurt(DamageSource source, float damage) {
        if (source.isBypassInvul()) return super.hurt(source, damage);
        if (source.getEntity() != null && !(source.getEntity() instanceof Player)) return hurtPart(body, source, damage);
        return false;
    }

    public boolean hurtPart(AegarPart part, DamageSource source, float damage) {
        if (level.isClientSide || source.isFire() || source == DamageSource.DROWN) return false;
        if (hurtTicks() == 0) entityData.set(HURT, 10);

        if (crystalHealth <= 0) damage *= 1.15F;
        else if (part == crystal) damage *= 1.35F;
        else damage *= 0.95F;

        boolean breaks = false;
        if (part == crystal && crystalHealth > 0) {
            crystalHealth -= damage / 2;
            breaks = crystalHealth <= 0;
            if (breaks) entityData.set(BROKEN, true);
            playSound(SoundEvents.AMETHYST_BLOCK_HIT, 2.0F, 0.8F);
        }
        boolean result = super.hurt(source, damage);
        if (breaks) {
            invulnerableTime = 0;
            super.hurt(DamageSource.MAGIC, 75.0F);
            enterFury();
            entityData.set(STUN, 120);
            stopAbilities();
            playSound(SoundEvents.GLASS_BREAK, 3.0F, 0.5F);
        }
        return result;
    }

    @Override public void setId(int id) {
        super.setId(id);
        for (int i = 0; i < parts.length; i++) parts[i].setId(id + i + 1);
    }

    @Override public boolean isMultipartEntity() { return true; }
    @Override public PartEntity<?>[] getParts() { return parts; }
    @Override public boolean isPickable() { return false; }
    @Override public boolean canBeAffected(MobEffectInstance effect) { return false; }
    @Override public boolean causeFallDamage(float distance, float multiplier, DamageSource source) { return false; }
    @Override public void thunderHit(ServerLevel level, LightningBolt bolt) {}
    @Override public boolean removeWhenFarAway(double distance) { return false; }
    @Override protected void playStepSound(BlockPos pos, net.minecraft.world.level.block.state.BlockState state) {}
    @Override protected SoundEvent getAmbientSound() { return SoundEvents.IRON_GOLEM_REPAIR; }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.IRON_GOLEM_HURT; }
    @Override protected SoundEvent getDeathSound() { return SoundEvents.ENDER_DRAGON_DEATH; }
    @Override public int getAmbientSoundInterval() { return 160; }

    @Override public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        bar.addPlayer(player);
    }

    @Override public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        bar.removePlayer(player);
    }

    @Override public void setCustomName(Component name) {
        super.setCustomName(name);
        bar.setName(getDisplayName());
    }

    @Override public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("hypermode", isHyper());
        tag.putFloat("crystalHealth", crystalHealth);
    }

    @Override public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        entityData.set(HYPER, tag.getBoolean("hypermode"));
        if (tag.contains("crystalHealth")) crystalHealth = tag.getFloat("crystalHealth");
        entityData.set(BROKEN, crystalHealth <= 0);
        if (isHyper()) bar.setColor(BossEvent.BossBarColor.RED);
        if (hasCustomName()) bar.setName(getDisplayName());
    }
}
