package com.tragicbosses;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.protocol.Packet;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractHurtingProjectile;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.network.NetworkHooks;

public class CrystalMortar extends AbstractHurtingProjectile implements ItemSupplier {
    private LivingEntity target;
    private int ticksWithTarget;

    public CrystalMortar(EntityType<? extends CrystalMortar> type, Level level) {
        super(type, level);
    }

    public CrystalMortar(Level level, LivingEntity owner, double x, double y, double z) {
        super(TragicBosses.MORTAR.get(), owner, x, y, z, level);
    }

    @Override public void tick() {
        super.tick();
        if (level.isClientSide) {
            for (int i = 0; i < 4; i++) level.addParticle(ParticleTypes.END_ROD, true, getRandomX(0.6), getRandomY(), getRandomZ(0.6), 0, 0, 0);
        }
        if (level.isClientSide || isRemoved()) return;
        if (target != null && !target.isAlive()) target = null;
        if (target == null && tickCount > 4 && getOwner() instanceof LivingEntity owner) {
            target = level.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(16),
                            e -> e != owner && !(e instanceof AegarEntity) && e.isAlive() && owner.hasLineOfSight(e))
                    .stream().findFirst().orElse(null);
        }
        if (target != null) ticksWithTarget++;
        if (ticksWithTarget > 70 || tickCount > 120 || (target != null && distanceTo(target) <= 1.5F)) {
            explode(2.5F + random.nextFloat() * 0.5F);
            return;
        }
        if (target != null && tickCount > 6 && tickCount % 6 == 0) {
            Vec3 aim = target.position().add(0, target.getBbHeight() * 2 / 3, 0).subtract(position()).scale(0.068);
            setDeltaMovement(getDeltaMovement().add(limit(aim.x), limit(aim.y), limit(aim.z)));
            hurtMarked = true;
            playSound(SoundEvents.NOTE_BLOCK_BIT, 0.5F, 1.9F);
        }
    }

    private static double limit(double v) { return Math.max(-0.23, Math.min(0.23, v)); }

    private void explode(float power) {
        boolean grief = ForgeEventFactory.getMobGriefingEvent(level, getOwner());
        level.explode(getOwner(), getX(), getY(), getZ(), power,
                grief ? Explosion.BlockInteraction.DESTROY : Explosion.BlockInteraction.NONE);
        discard();
    }

    @Override protected void onHit(HitResult hit) {
        if (level.isClientSide) return;
        if (hit instanceof EntityHitResult e) {
            if (e.getEntity() == getOwner() || e.getEntity() instanceof AegarPart) return;
            e.getEntity().hurt(DamageSource.thrown(this, getOwner()), 5.0F);
        }
        explode(4.0F + random.nextFloat());
    }

    @Override public boolean hurt(DamageSource source, float damage) { return false; }
    @Override protected float getInertia() { return 0.65F; }
    @Override protected boolean shouldBurn() { return false; }
    @Override protected ParticleOptions getTrailParticle() { return ParticleTypes.CRIT; }
    @Override public ItemStack getItem() { return new ItemStack(Items.AMETHYST_SHARD); }
    @Override public Packet<?> getAddEntityPacket() { return NetworkHooks.getEntitySpawningPacket(this); }
}
