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

/** Efectos grandes de Skultar. */
public class SkultarFx extends Entity {
    public static final int SCYTHE = 0, SLASH = 1, DOOM = 2, RISE = 3;
    private static final EntityDataAccessor<Integer> MODE = SynchedEntityData.defineId(SkultarFx.class, EntityDataSerializers.INT);
    private LivingEntity owner, target;
    private Vec3 step = Vec3.ZERO;
    private boolean hit;

    public SkultarFx(EntityType<? extends SkultarFx> type, Level level) {
        super(type, level);
        this.noPhysics = true;
    }

    public static void spawn(Level level, Vec3 at, int mode, LivingEntity owner, LivingEntity target) {
        SkultarFx fx = new SkultarFx(SkultarRegistry.FX, level);
        fx.moveTo(at.x, at.y, at.z, owner.getYRot(), 0);
        fx.entityData.set(MODE, mode);
        fx.owner = owner;
        fx.target = target;
        if (target != null) fx.step = target.position().add(0, 1, 0).subtract(at).normalize().scale(0.75);
        level.addFreshEntity(fx);
    }

    public int mode() { return entityData.get(MODE); }

    @Override public void tick() {
        super.tick();
        if (level.isClientSide) return;
        int mode = mode();
        if (owner == null || !owner.isAlive() || tickCount > (mode == SCYTHE ? 36 : mode == DOOM ? 60 : 14)) {
            discard();
            return;
        }
        if (mode == DOOM) {
            // desaparece si la sentencia se rompe
            if (target == null || !target.isAlive() || ((BossBase) owner).action() != SkultarEntity.DOOM) discard();
            else setPos(target.getX(), target.getY(), target.getZ());
        }
        if (mode != SCYTHE) return;
        // va y vuelve como un bumerán
        Vec3 way = tickCount < 18 ? step : owner.position().add(0, 2, 0).subtract(position()).scale(1.0 / Math.max(1, 36 - tickCount));
        setPos(position().add(way));
        if (tickCount == 18) hit = false;
        if (hit) return;
        for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(0.9),
                e -> e != owner && !(e instanceof net.minecraft.world.entity.monster.Skeleton))) {
            if (e.hurt(DamageSource.indirectMobAttack(this, owner), 13F)) hit = true;
        }
    }

    @Override public AABB getBoundingBoxForCulling() { return getBoundingBox().inflate(6, 5, 6); }
    @Override protected void defineSynchedData() { entityData.define(MODE, 0); }
    @Override protected void readAdditionalSaveData(CompoundTag tag) {}
    @Override protected void addAdditionalSaveData(CompoundTag tag) {}
    @Override public Packet<?> getAddEntityPacket() { return NetworkHooks.getEntitySpawningPacket(this); }
}
