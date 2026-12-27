package com.tragicbosses;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.protocol.Packet;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraftforge.network.NetworkHooks;

/** Bola de energía negra con borde violeta. */
public class DarkOrb extends ThrowableProjectile {
    public DarkOrb(EntityType<? extends DarkOrb> type, Level level) {
        super(type, level);
    }

    public DarkOrb(Level level, LivingEntity owner) {
        super(TragicBosses.DARK_ORB.get(), owner, level);
    }

    @Override protected void defineSynchedData() {}
    @Override protected float getGravity() { return 0F; }
    @Override public Packet<?> getAddEntityPacket() { return NetworkHooks.getEntitySpawningPacket(this); }

    @Override public void tick() {
        super.tick();
        if (level.isClientSide) {
            level.addParticle(ParticleTypes.PORTAL, getX(), getY() + 0.3, getZ(), 0, 0, 0);
        } else if (tickCount > 80) {
            discard();
        }
    }

    @Override protected boolean canHitEntity(Entity target) {
        return !(target instanceof KitsunakumaEntity) && !(target instanceof DarkOrb) && super.canHitEntity(target);
    }

    @Override protected void onHitEntity(EntityHitResult result) {
        result.getEntity().hurt(DamageSource.thrown(this, getOwner()), 11F);
    }

    @Override protected void onHit(HitResult result) {
        super.onHit(result);
        if (level instanceof ServerLevel server) {
            server.sendParticles(ParticleTypes.SQUID_INK, getX(), getY() + 0.3, getZ(), 20, 0.3, 0.3, 0.3, 0.05);
            discard();
        }
    }
}
