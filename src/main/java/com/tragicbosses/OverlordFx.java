package com.tragicbosses;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;

/** Poderes de The Overlord: enjambre, anomalía, garfio, morteros y estallido. */
public class OverlordFx extends Entity {
    public static final int SWARM = 0, ANOMALY = 1, HOOK = 2, MORTAR = 3, BURST = 4;
    private static final EntityDataAccessor<Integer> MODE = SynchedEntityData.defineId(OverlordFx.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> OWNER = SynchedEntityData.defineId(OverlordFx.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> TARGET = SynchedEntityData.defineId(OverlordFx.class, EntityDataSerializers.INT);
    private LivingEntity owner, target;

    public OverlordFx(EntityType<? extends OverlordFx> type, Level level) {
        super(type, level);
        this.noPhysics = true;
    }

    public static void spawn(Level level, Vec3 at, int mode, LivingEntity owner, LivingEntity target) {
        OverlordFx fx = new OverlordFx(OverlordRegistry.FX, level);
        fx.setPos(at.x, at.y, at.z);
        fx.entityData.set(MODE, mode);
        fx.entityData.set(OWNER, owner.getId());
        fx.entityData.set(TARGET, target == null ? 0 : target.getId());
        fx.owner = owner;
        fx.target = target;
        level.addFreshEntity(fx);
    }

    public int mode() { return entityData.get(MODE); }
    public Entity owner() { return level.getEntity(entityData.get(OWNER)); }
    public Entity target() { return level.getEntity(entityData.get(TARGET)); }

    private int life() {
        return switch (mode()) { case SWARM -> 160; case ANOMALY -> 80; case HOOK -> 20; case MORTAR -> 34; default -> 14; };
    }

    @Override public void tick() {
        super.tick();
        if (level.isClientSide) return;
        if (owner == null || !owner.isAlive() || tickCount > life()) {
            discard();
            return;
        }
        int mode = mode();
        if (mode == SWARM && target != null && target.isAlive()) {
            Vec3 way = target.position().add(0, 1, 0).subtract(position());
            if (way.length() > 0.3) setPos(position().add(way.normalize().scale(0.2)));
            if (tickCount % 10 == 0 && way.length() < 1.6) target.hurt(DamageSource.indirectMagic(this, owner), 5F);
        }
        if (mode == ANOMALY && tickCount > 15) {
            for (LivingEntity e : near(7)) {
                Vec3 pull = position().subtract(e.position());
                if (pull.length() > 7) continue;
                e.setDeltaMovement(e.getDeltaMovement().add(pull.normalize().scale(0.07)));
                e.hurtMarked = true;
                if (pull.length() < 1.8 && tickCount % 10 == 0) e.hurt(DamageSource.indirectMagic(this, owner), 7F);
            }
        }
        if (mode == MORTAR && tickCount == 30) {
            playSound(SoundEvents.GENERIC_EXPLODE, 3F, 0.8F);
            for (LivingEntity e : near(2.5)) e.hurt(DamageSource.indirectMagic(this, owner), 14F);
        }
    }

    private java.util.List<LivingEntity> near(double r) {
        return level.getEntitiesOfClass(LivingEntity.class, new AABB(position(), position()).inflate(r, 3, r),
                e -> e != owner && !(e instanceof net.minecraft.world.entity.monster.Silverfish));
    }

    // El enjambre se dispersa de un golpe
    @Override public boolean isPickable() { return mode() == SWARM; }

    @Override public boolean hurt(DamageSource source, float damage) {
        if (level.isClientSide || mode() != SWARM || source.getEntity() == owner) return false;
        discard();
        return true;
    }

    @Override public AABB getBoundingBoxForCulling() { return getBoundingBox().inflate(32, 16, 32); }
    @Override protected void defineSynchedData() {
        entityData.define(MODE, 0);
        entityData.define(OWNER, 0);
        entityData.define(TARGET, 0);
    }
    @Override protected void readAdditionalSaveData(CompoundTag tag) {}
    @Override protected void addAdditionalSaveData(CompoundTag tag) {}
    @Override public Packet<?> getAddEntityPacket() { return NetworkHooks.getEntitySpawningPacket(this); }
}
