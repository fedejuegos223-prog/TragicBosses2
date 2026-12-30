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

/** Poderes del Time Controller: agujas que barren, marca de rebobinado y reloj de arena. */
public class TimeFx extends Entity {
    public static final int HANDS = 0, MARK = 1, BOMB = 2, STOP = 3;
    private LivingEntity victim;
    private static final EntityDataAccessor<Integer> MODE = SynchedEntityData.defineId(TimeFx.class, EntityDataSerializers.INT);
    private LivingEntity owner;
    private int hitDelay;

    public TimeFx(EntityType<? extends TimeFx> type, Level level) {
        super(type, level);
        this.noPhysics = true;
    }

    public static void spawn(Level level, Vec3 at, int mode, LivingEntity owner) {
        TimeFx fx = new TimeFx(TimeRegistry.FX, level);
        fx.setPos(at.x, at.y, at.z);
        fx.entityData.set(MODE, mode);
        fx.owner = owner;
        level.addFreshEntity(fx);
    }

    /** Reloj sobre el objetivo: 1,5 s de aviso y luego 3 s congelado. */
    public static void stop(Level level, LivingEntity owner, LivingEntity target) {
        TimeFx fx = new TimeFx(TimeRegistry.FX, level);
        fx.setPos(target.getX(), target.getY(), target.getZ());
        fx.entityData.set(MODE, STOP);
        fx.owner = owner;
        fx.victim = target;
        level.addFreshEntity(fx);
    }

    public int mode() { return entityData.get(MODE); }

    // Ángulo de la aguja larga; la corta va a la mitad de velocidad
    public static float angle(float age) { return Math.max(0F, age - 20F) * 0.1F; }

    @Override public void tick() {
        super.tick();
        if (level.isClientSide) return;
        int mode = mode();
        if (owner == null || !owner.isAlive() || tickCount > (mode == STOP ? 90 : mode == HANDS ? 80 : mode == MARK ? 30 : 50)) {
            discard();
            return;
        }
        if (mode == STOP) {
            if (victim == null || !victim.isAlive()) {
                discard();
                return;
            }
            setPos(victim.getX(), victim.getY(), victim.getZ());
            if (tickCount == 30) {
                // Esconderse antes de que se complete evita quedar congelado
                if (owner.hasLineOfSight(victim)) {
                    TimeStop.freeze(victim, 60);
                    playSound(SoundEvents.BEACON_DEACTIVATE, 4F, 0.5F);
                } else {
                    discard();
                }
            }
        }
        if (mode == HANDS) sweep();
        if (mode == BOMB && tickCount == 40) {
            playSound(SoundEvents.GENERIC_EXPLODE, 2F, 1.4F);
            for (LivingEntity e : near(3.5)) {
                if (distanceTo(e) <= 3.5F) e.hurt(DamageSource.indirectMagic(this, owner), 14F);
            }
        }
    }

    private java.util.List<LivingEntity> near(double radius) {
        return level.getEntitiesOfClass(LivingEntity.class, new AABB(position(), position()).inflate(radius, 2, radius), e -> e != owner);
    }

    // Las agujas pasan a ras del suelo: se esquivan saltando o alejándose
    private void sweep() {
        if (hitDelay > 0) hitDelay--;
        if (tickCount < 20 || hitDelay > 0) return;
        float[][] hands = {{angle(tickCount), 8F}, {angle(tickCount) * 0.5F + (float) Math.PI, 5F}};
        for (LivingEntity e : near(8)) {
            if (e.getY() > getY() + 0.6) continue;
            double dx = e.getX() - getX(), dz = e.getZ() - getZ(), dist = Math.sqrt(dx * dx + dz * dz);
            for (float[] hand : hands) {
                double diff = Math.atan2(dz, dx) - hand[0];
                diff = Math.atan2(Math.sin(diff), Math.cos(diff));
                if (dist <= hand[1] && Math.abs(diff) * dist < 0.7 && e.hurt(DamageSource.indirectMagic(this, owner), 12F)) {
                    hitDelay = 12;
                }
            }
        }
    }

    @Override public AABB getBoundingBoxForCulling() { return getBoundingBox().inflate(9, 4, 9); }
    @Override protected void defineSynchedData() { entityData.define(MODE, 0); }
    @Override protected void readAdditionalSaveData(CompoundTag tag) {}
    @Override protected void addAdditionalSaveData(CompoundTag tag) {}
    @Override public Packet<?> getAddEntityPacket() { return NetworkHooks.getEntitySpawningPacket(this); }
}
