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

/** Efectos grandes de Polaris: estrella fugaz, destello y orbe de experiencia robada. */
public class StarFx extends Entity {
    public static final int STAR = 0, FLASH = 1, ORB = 2;
    private static final EntityDataAccessor<Integer> MODE = SynchedEntityData.defineId(StarFx.class, EntityDataSerializers.INT);
    private LivingEntity owner, target;

    public StarFx(EntityType<? extends StarFx> type, Level level) {
        super(type, level);
        this.noPhysics = true;
    }

    public static void spawn(Level level, Vec3 at, int mode, LivingEntity owner, LivingEntity target) {
        StarFx fx = new StarFx(TragicBosses.STAR_FX.get(), level);
        fx.setPos(at.x, at.y, at.z);
        fx.entityData.set(MODE, mode);
        fx.owner = owner;
        fx.target = target;
        level.addFreshEntity(fx);
    }

    public int mode() { return entityData.get(MODE); }

    @Override public void tick() {
        super.tick();
        if (level.isClientSide) return;
        if (mode() == FLASH && tickCount >= 12) discard();
        if (mode() == ORB) {
            if (owner == null || !owner.isAlive() || tickCount > 30) {
                discard();
                return;
            }
            Vec3 way = owner.position().add(0, 2, 0).subtract(position());
            setPos(position().add(way.scale(0.15)));
        }
        if (mode() == STAR) star();
    }

    // Persigue 1 segundo, se detiene (para poder esquivarla) y cae
    private void star() {
        if (tickCount < 20 && target != null && target.isAlive()) setPos(target.getX(), target.getY(), target.getZ());
        if (tickCount == 34) {
            playSound(SoundEvents.FIREWORK_ROCKET_BLAST, 2F, 0.8F);
            for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, new AABB(position(), position()).inflate(1.6, 2, 1.6),
                    e -> e != owner && !(e instanceof PolarisEntity))) {
                e.hurt(DamageSource.indirectMagic(this, owner), 12F);
            }
        }
        if (tickCount >= 40) discard();
    }

    @Override public AABB getBoundingBoxForCulling() { return getBoundingBox().inflate(3, 12, 3); }
    @Override protected void defineSynchedData() { entityData.define(MODE, 0); }
    @Override protected void readAdditionalSaveData(CompoundTag tag) {}
    @Override protected void addAdditionalSaveData(CompoundTag tag) {}
    @Override public Packet<?> getAddEntityPacket() { return NetworkHooks.getEntitySpawningPacket(this); }
}
