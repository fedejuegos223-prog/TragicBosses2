package com.tragicbosses;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;

/** Solo visual: pico que brota del suelo o carámbano que cae. El daño lo hace el Yeti. */
public class IceShard extends Entity {
    private static final EntityDataAccessor<Boolean> FALLING = SynchedEntityData.defineId(IceShard.class, EntityDataSerializers.BOOLEAN);

    public IceShard(EntityType<? extends IceShard> type, Level level) {
        super(type, level);
        this.noPhysics = true;
    }

    public static void spawn(Level level, Vec3 at, boolean falling) {
        IceShard shard = new IceShard(TragicBosses.ICE_SHARD.get(), level);
        shard.setPos(at.x, at.y, at.z);
        shard.entityData.set(FALLING, falling);
        level.addFreshEntity(shard);
    }

    public boolean isFalling() { return entityData.get(FALLING); }
    public int lifetime() { return isFalling() ? 40 : 24; }

    @Override public void tick() {
        super.tick();
        if (!level.isClientSide && tickCount >= lifetime()) discard();
    }

    @Override public AABB getBoundingBoxForCulling() { return getBoundingBox().inflate(2, 10, 2); }
    @Override protected void defineSynchedData() { entityData.define(FALLING, false); }
    @Override protected void readAdditionalSaveData(CompoundTag tag) {}
    @Override protected void addAdditionalSaveData(CompoundTag tag) {}
    @Override public Packet<?> getAddEntityPacket() { return NetworkHooks.getEntitySpawningPacket(this); }
}
