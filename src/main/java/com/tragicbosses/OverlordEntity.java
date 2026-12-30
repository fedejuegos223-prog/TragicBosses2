package com.tragicbosses;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Silverfish;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.ForgeEventFactory;

/** El jefe final: capullo, combate y núcleo. Solo el núcleo suelta el botín. */
public class OverlordEntity extends BossBase {
    public static final int SWARM = 1, DEFENDERS = 2, PULSE = 3, GRAPPLE = 4, ANOMALY = 5, HACK = 6, LEAP = 7, MORTAR = 8;
    private static final EntityDataAccessor<Integer> PHASE = SynchedEntityData.defineId(OverlordEntity.class, EntityDataSerializers.INT);
    private int cooldown = 60, hackCooldown = 200, cycle;
    private boolean leaping, vulnerable;

    public OverlordEntity(EntityType<? extends OverlordEntity> type, Level level) {
        super(type, level, BossEvent.BossBarColor.BLUE);
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 665).add(Attributes.ARMOR, 8)
                .add(Attributes.MOVEMENT_SPEED, 0.0).add(Attributes.ATTACK_DAMAGE, 28)
                .add(Attributes.FOLLOW_RANGE, 64).add(Attributes.KNOCKBACK_RESISTANCE, 1);
    }

    public int phase() { return entityData.get(PHASE); }

    @Override protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(PHASE, 0);
    }

    @Override public EntityDimensions getDimensions(Pose pose) {
        return switch (phase()) {
            case 0 -> EntityDimensions.scalable(5.0F, 9.0F);
            case 1 -> EntityDimensions.scalable(4.5F, 6.0F);
            default -> EntityDimensions.scalable(3.2F, 4.0F);
        };
    }

    @Override public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        super.onSyncedDataUpdated(key);
        if (PHASE.equals(key)) refreshDimensions();
    }

    private void applyPhase() {
        int phase = phase();
        getAttribute(Attributes.MAX_HEALTH).setBaseValue(phase == 1 ? 1000 : 665);
        getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(phase == 1 ? 0.27 : 0.0);
        setNoGravity(phase == 2);
    }

    // Al vencer una forma aparece la siguiente; solo la última muere
    @Override public void die(DamageSource source) {
        if (phase() >= 2 || source.isBypassInvul()) {
            super.die(source);
            return;
        }
        entityData.set(PHASE, phase() + 1);
        applyPhase();
        setHealth(getMaxHealth());
        invulnerableTime = 60;
        startAction(0, 0);
        cooldown = 60;
        if (!level.isClientSide) {
            playSound(SoundEvents.WITHER_DEATH, 5F, 0.6F);
            OverlordFx.spawn(level, position(), OverlordFx.BURST, this, null);
        }
    }

    @Override protected net.minecraft.world.item.Item[] loot() {
        return new net.minecraft.world.item.Item[]{OverlordRegistry.HEART, OverlordRegistry.HELMET,
                OverlordRegistry.CHESTPLATE, OverlordRegistry.LEGGINGS, OverlordRegistry.BOOTS};
    }

    @Override protected void think(LivingEntity target, double distance) {
        if (cooldown > 0) cooldown--;
        if (hackCooldown > 0) hackCooldown--;
        if (phase() == 2) hover(target);
        int action = action(), t = actionTicks();
        if (action != 0) {
            getNavigation().stop();
            lookAt(target, 10F, 30F);
            if (action == PULSE && t == 10) pulse();
            if (action == GRAPPLE && t == 10 && hasLineOfSight(target)) yank(target);
            if (action == HACK && t == 5 && hasLineOfSight(target)) hack(target);
            if (action == MORTAR && t % 8 == 0) {
                OverlordFx.spawn(level, target.position().add(random.nextGaussian() * 3, 0, random.nextGaussian() * 3),
                        OverlordFx.MORTAR, this, null);
            }
            return;
        }
        if (leaping) {
            if (onGround) {
                leaping = false;
                pulse();
            }
            return;
        }
        if (cooldown > 0) return;
        int phase = phase();
        if (phase == 0) {
            int pick = distance < 8 ? PULSE : random.nextBoolean() ? SWARM : DEFENDERS;
            use(pick, target);
        } else if (phase == 1) {
            if (hackCooldown == 0 && distance < 24) {
                hackCooldown = 320;
                use(HACK, target);
            } else if (distance > 9) {
                use(random.nextBoolean() ? GRAPPLE : LEAP, target);
            } else {
                use(random.nextBoolean() ? ANOMALY : PULSE, target);
            }
        } else {
            use(new int[]{MORTAR, MORTAR, ANOMALY, SWARM}[random.nextInt(4)], target);
        }
        cooldown = isHyper() ? 45 : 70;
    }

    private void use(int action, LivingEntity target) {
        switch (action) {
            case SWARM -> {
                startAction(SWARM, 30);
                OverlordFx.spawn(level, position().add(0, 3, 0), OverlordFx.SWARM, this, target);
                playSound(SoundEvents.BEE_LOOP_AGGRESSIVE, 3F, 0.5F);
            }
            case DEFENDERS -> {
                startAction(DEFENDERS, 30);
                defenders(target);
            }
            case ANOMALY -> {
                startAction(ANOMALY, 30);
                OverlordFx.spawn(level, target.position(), OverlordFx.ANOMALY, this, null);
                playSound(SoundEvents.END_PORTAL_SPAWN, 1F, 0.6F);
            }
            case LEAP -> {
                leaping = true;
                Vec3 way = target.position().subtract(position());
                setDeltaMovement(way.x * 0.09, 0.9, way.z * 0.09);
                hurtMarked = true;
                playSound(SoundEvents.RAVAGER_ATTACK, 3F, 0.4F);
            }
            case MORTAR -> startAction(MORTAR, 40);
            case GRAPPLE -> {
                startAction(GRAPPLE, 24);
                OverlordFx.spawn(level, position().add(0, 3, 0), OverlordFx.HOOK, this, target);
                playSound(SoundEvents.CROSSBOW_SHOOT, 4F, 0.5F);
            }
            default -> {
                startAction(action, action == HACK ? 30 : 24);
                playSound(SoundEvents.CONDUIT_ACTIVATE, 3F, action == HACK ? 1.8F : 0.6F);
            }
        }
    }

    private void defenders(LivingEntity target) {
        int alive = level.getEntitiesOfClass(Silverfish.class, getBoundingBox().inflate(24), s -> s.getTags().contains("overlord")).size();
        for (int i = alive; i < 4; i++) {
            Silverfish bug = new Silverfish(EntityType.SILVERFISH, level);
            double a = i * Math.PI / 2;
            bug.moveTo(getX() + Math.cos(a) * 3.5, getY() + 0.2, getZ() + Math.sin(a) * 3.5, 0, 0);
            bug.addTag("overlord");
            bug.setTarget(target);
            level.addFreshEntity(bug);
        }
        playSound(SoundEvents.EVOKER_PREPARE_SUMMON, 3F, 0.5F);
    }

    private void pulse() {
        OverlordFx.spawn(level, position(), OverlordFx.BURST, this, null);
        level.explode(this, getX(), getY() + 0.5, getZ(), 2.5F,
                ForgeEventFactory.getMobGriefingEvent(level, this) ? Explosion.BlockInteraction.DESTROY : Explosion.BlockInteraction.NONE);
        for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(6),
                e -> e != this && !(e instanceof Silverfish))) {
            e.hurt(DamageSource.mobAttack(this), 16F);
            knock(e, 1.6, 0.5);
        }
    }

    private void yank(LivingEntity target) {
        if (distanceTo(target) > 32) return;
        Vec3 way = position().subtract(target.position());
        target.setDeltaMovement(way.x * 0.14, 0.45 + way.y * 0.08, way.z * 0.14);
        target.hurtMarked = true;
        target.hurt(DamageSource.mobAttack(this), 8F);
    }

    // "Hackeo": mezcla los objetos de la barra rápida (no se pierde nada)
    private void hack(LivingEntity target) {
        if (!(target instanceof Player player)) return;
        for (int i = 8; i > 0; i--) {
            int j = random.nextInt(i + 1);
            ItemStack a = player.getInventory().getItem(i);
            player.getInventory().setItem(i, player.getInventory().getItem(j));
            player.getInventory().setItem(j, a);
        }
        player.hurt(DamageSource.indirectMagic(this, this), 6F);
        playSound(SoundEvents.NOTE_BLOCK_BIT, 4F, 0.5F);
    }

    // El núcleo flota arriba y cada tanto baja a recargarse: ahí se lo puede dañar
    private void hover(LivingEntity target) {
        cycle = (cycle + 1) % 300;
        vulnerable = cycle >= 160;
        double ground = target.getY();
        double height = vulnerable ? ground + 0.2 : ground + 8;
        Vec3 flat = new Vec3(target.getX() - getX(), 0, target.getZ() - getZ());
        Vec3 move = flat.length() > 7 ? flat.normalize().scale(0.12) : Vec3.ZERO;
        setDeltaMovement(move.x, Math.max(-0.25, Math.min(0.2, (height - getY()) * 0.08)), move.z);
    }

    @Override public boolean hurt(DamageSource source, float damage) {
        if (source.isBypassInvul()) return super.hurt(source, damage);
        if (source.getEntity() == this || source.isExplosion()) return false;
        if (phase() == 2 && !vulnerable) {
            playSound(SoundEvents.SHIELD_BLOCK, 2F, 0.5F);
            return false;
        }
        return super.hurt(source, Math.min(damage, 40F));
    }

    @Override public boolean doHurtTarget(Entity target) {
        return phase() == 1 && action() == 0 && super.doHurtTarget(target);
    }

    @Override protected void effects() {
        if (random.nextInt(2) == 0) {
            level.addParticle(net.minecraft.core.particles.ParticleTypes.SOUL_FIRE_FLAME, getRandomX(0.9), getRandomY(), getRandomZ(0.9), 0, 0.02, 0);
        }
    }

    @Override public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("phase", phase());
    }

    @Override public void readAdditionalSaveData(CompoundTag tag) {
        int saved = tag.getInt("phase");
        entityData.set(PHASE, saved);
        applyPhase();
        super.readAdditionalSaveData(tag);
        setHealth(tag.getFloat("Health"));
    }

    @Override protected SoundEvent getAmbientSound() { return SoundEvents.WITHER_AMBIENT; }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.WITHER_HURT; }
}
