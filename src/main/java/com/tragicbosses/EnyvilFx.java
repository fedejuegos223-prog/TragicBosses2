package com.tragicbosses;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;

/** Figuras visibles de los poderes de Enyvil. */
public class EnyvilFx extends Entity {
    public static final int BOLT = 0, BEAM = 1, FEAR = 2, SHIELD = 3;
    private static final EntityDataAccessor<Integer> MODE = SynchedEntityData.defineId(EnyvilFx.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> OWNER = SynchedEntityData.defineId(EnyvilFx.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> TARGET = SynchedEntityData.defineId(EnyvilFx.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> COUNT = SynchedEntityData.defineId(EnyvilFx.class, EntityDataSerializers.INT);

    public EnyvilFx(EntityType<? extends EnyvilFx> type, Level level) {
        super(type, level);
        this.noPhysics = true;
    }

    public static EnyvilFx spawn(Level level, Vec3 at, int mode, LivingEntity owner, LivingEntity target) {
        EnyvilFx fx = new EnyvilFx(EnyvilRegistry.FX, level);
        fx.setPos(at.x, at.y, at.z);
        fx.entityData.set(MODE, mode);
        fx.entityData.set(OWNER, owner.getId());
        fx.entityData.set(TARGET, target.getId());
        level.addFreshEntity(fx);
        return fx;
    }

    public int mode() { return entityData.get(MODE); }
    public int count() { return entityData.get(COUNT); }
    public Entity boss() { return level.getEntity(entityData.get(OWNER)); }
    public Entity victim() { return level.getEntity(entityData.get(TARGET)); }

    public void breakCrystal() {
        entityData.set(COUNT, count() - 1);
        if (count() <= 0) discard();
    }

    @Override public void tick() {
        super.tick();
        if (level.isClientSide) return;
        int mode = mode();
        int life = mode == BOLT ? 34 : mode == BEAM ? 60 : mode == FEAR ? 45 : 400;
        if (!(boss() instanceof LivingEntity owner) || !owner.isAlive() || tickCount > life) {
            discard();
            return;
        }
        if (mode == SHIELD) {
            setPos(owner.getX(), owner.getY(), owner.getZ());
        } else if (mode == BOLT && tickCount == 24) {
            playSound(SoundEvents.LIGHTNING_BOLT_IMPACT, 2F, 0.6F);
            for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class,
                    new AABB(position(), position()).inflate(2, 3, 2), e -> e != owner)) {
                e.hurt(DamageSource.indirectMagic(this, owner), 16F);
            }
        } else if (victim() instanceof LivingEntity target && target.isAlive()) {
            if (mode == BEAM) {
                setPos(owner.getX(), owner.getY(), owner.getZ());
                // Romper la línea de visión corta el rayo
                if (!owner.hasLineOfSight(target)) {
                    discard();
                } else if (tickCount > 15) {
                    Vec3 pull = owner.position().add(0, 2, 0).subtract(target.position()).normalize().scale(0.11);
                    target.setDeltaMovement(target.getDeltaMovement().add(pull));
                    target.hurtMarked = true;
                    if (tickCount % 10 == 0) target.hurt(DamageSource.indirectMagic(this, owner), 4F);
                }
            } else if (mode == FEAR) {
                setPos(target.getX(), target.getY(), target.getZ());
                if (tickCount == 35 && owner.hasLineOfSight(target)) {
                    target.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 140, 0), owner);
                    target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 140, 0), owner);
                    target.hurt(DamageSource.indirectMagic(this, owner), 8F);
                    playSound(SoundEvents.WARDEN_HEARTBEAT, 4F, 0.6F);
                }
            }
        } else {
            discard();
        }
    }

    @Override public AABB getBoundingBoxForCulling() { return getBoundingBox().inflate(48); }
    @Override protected void defineSynchedData() {
        entityData.define(MODE, 0);
        entityData.define(OWNER, 0);
        entityData.define(TARGET, 0);
        entityData.define(COUNT, 3);
    }
    @Override protected void readAdditionalSaveData(CompoundTag tag) {}
    @Override protected void addAdditionalSaveData(CompoundTag tag) {}
    @Override public Packet<?> getAddEntityPacket() { return NetworkHooks.getEntitySpawningPacket(this); }
}
