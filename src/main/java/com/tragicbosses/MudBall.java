package com.tragicbosses;

import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

/** Bola de barro: frena y nubla la vista un momento. */
public class MudBall extends ThrowableItemProjectile {
    public MudBall(EntityType<? extends MudBall> type, Level level) {
        super(type, level);
    }

    public MudBall(Level level, LivingEntity owner) {
        super(TragicBosses.MUD_BALL.get(), owner, level);
    }

    @Override protected Item getDefaultItem() { return Items.CLAY_BALL; }

    @Override protected boolean canHitEntity(Entity target) {
        return !(target instanceof ClaymationEntity) && !(target instanceof MudBall) && super.canHitEntity(target);
    }

    @Override protected void onHitEntity(EntityHitResult result) {
        if (result.getEntity() instanceof LivingEntity living
                && living.hurt(DamageSource.thrown(this, getOwner()), 6F)) {
            living.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 1));
            living.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 30, 0));
        }
    }

    @Override protected void onHit(HitResult result) {
        super.onHit(result);
        if (level instanceof ServerLevel server) {
            server.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, new ItemStack(Items.CLAY_BALL)),
                    getX(), getY(), getZ(), 12, 0.2, 0.2, 0.2, 0.05);
            playSound(SoundEvents.MUD_HIT, 1F, 0.8F);
            discard();
        }
    }
}
