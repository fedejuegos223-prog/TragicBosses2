package com.tragicbosses.apis;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.SmallFireball;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

/** Bomba que va soltando bolas de fuego mientras vuela. */
public class SolarBomb extends ThrowableItemProjectile {
    public SolarBomb(EntityType<? extends SolarBomb> type, Level level) {
        super(type, level);
    }

    public SolarBomb(Level level, LivingEntity owner) {
        super(ApisRegistry.SOLAR_BOMB, owner, level);
    }

    @Override
    protected Item getDefaultItem() {
        return Items.FIRE_CHARGE;
    }

    @Override
    protected float getGravity() {
        return 0F;
    }

    @Override
    public void tick() {
        super.tick();
        if (level.isClientSide) {
            level.addParticle(ParticleTypes.FLAME, getX(), getY(), getZ(), 0, 0, 0);
            return;
        }
        if (tickCount % 5 == 0 && getOwner() instanceof LivingEntity owner) {
            int amount = random.nextInt(4) + 2;
            for (int i = 0; i < amount; i++) {
                SmallFireball fire = new SmallFireball(level, owner,
                        random.nextInt(9) - 4, random.nextInt(9) - 4, random.nextInt(9) - 4);
                fire.setPos(getX(), getY(), getZ());
                level.addFreshEntity(fire);
            }
        }
        if (tickCount >= 600) discard();
    }

    @Override
    protected boolean canHitEntity(Entity target) {
        return !(target instanceof ApisEntity) && !(target instanceof SmallFireball) && super.canHitEntity(target);
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        result.getEntity().hurt(DamageSource.thrown(this, getOwner()), 5F);
        result.getEntity().setSecondsOnFire(8 + random.nextInt(16));
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (!level.isClientSide) discard();
    }
}
