package com.tragicbosses;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Pose;
import net.minecraftforge.entity.PartEntity;

public class AegarPart extends PartEntity<AegarEntity> {
    private final EntityDimensions size;

    public AegarPart(AegarEntity parent, float width, float height) {
        super(parent);
        this.size = EntityDimensions.scalable(width, height);
        this.refreshDimensions();
    }

    @Override public EntityDimensions getDimensions(Pose pose) { return size; }
    @Override public boolean isPickable() { return true; }
    @Override public boolean is(Entity other) { return this == other || getParent() == other; }
    @Override public boolean hurt(DamageSource source, float damage) { return getParent().hurtPart(this, source, damage); }
    @Override protected void defineSynchedData() {}
    @Override protected void readAdditionalSaveData(CompoundTag tag) {}
    @Override protected void addAdditionalSaveData(CompoundTag tag) {}
}
