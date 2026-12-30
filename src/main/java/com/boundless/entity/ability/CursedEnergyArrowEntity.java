package com.boundless.entity.ability;

import com.boundless.BoundlessAPI;
import com.boundless.hero.nobara.technique.components.CursedNailData;
import com.boundless.hero.nobara.technique.components.StrawdollComponents;
import com.boundless.registry.EntityRegistry;
import com.boundless.registry.SoundRegistry;
import com.boundless.util.*;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.*;

public class CursedEnergyArrowEntity extends PersistentProjectileEntity {
    private int MAX_AGE = 300;
    private Vec3d explosionRadius = new Vec3d(3, 3, 3);

    public CursedEnergyArrowEntity(EntityType<CursedEnergyArrowEntity> entityType, World world) {
        super(entityType, world);
        this.setStack(Items.ARROW.getDefaultStack());
    }

    public CursedEnergyArrowEntity(LivingEntity livingEntity, World world) {
        super(EntityRegistry.CURSED_ENERGY_ARROW, world);
        this.setOwner(livingEntity);
        this.setStack(Items.ARROW.getDefaultStack());
    }

    @Override
    protected boolean tryPickup(PlayerEntity player) {
        return false;
    }

    @Override
    public void tick() {
        super.tick();

        age++;

        if (this.age >= MAX_AGE) {
            this.discard();
        }
    }

    public void detonate() {
        if (this.getOwner() == null) return;
        PlayerEntity owner = (PlayerEntity) this.getOwner();

        List<LivingEntity> targets = AOEUtils.getTargetsInRadius(owner, this.getWorld(), this.getPos(), explosionRadius, entity -> true);
        targets.forEach(target -> target.damage(target.getDamageSources().playerAttack(owner), (float) this.getDamage()));

        SoundUtils.playSound(this, SoundRegistry.ENERGY_IMPACT_HEAVY, 10, 11);
        EffekUtils.playRandomRotatedEffect(BoundlessAPI.id("yellow_cursed_energy_impact"), this, this.getPos().add(0, this.getHeight() / 2, 0), new Vec3d(0.35, 0.35, 0.35));

        this.discard();
    }

    @Override
    public double getDamage() {
        return 20;
    }

    @Override
    public void onBlockHit(BlockHitResult result) {
        super.onBlockHit(result);
        if (this.getOwner() == null) return;
        EffekUtils.playEffect(BoundlessAPI.id("yellow_energy_spark"), this, this.getPos().add(0f, 0.1f, 0f), 0.5f);
        detonate();
    }

    @Override
    public void onEntityHit(EntityHitResult result) {
        super.onEntityHit(result);
        if (result.getEntity() == null || this.getOwner() == null) return;
        EffekUtils.playEffect(BoundlessAPI.id("yellow_energy_spark"), this, this.getPos().add(0f, 0.1f, 0f), 0.5f);
        detonate();
    }

    protected SoundEvent getHitSound() {
        return SoundRegistry.ENERGY_IMPACT_1;
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
    }

    @Override
    protected ItemStack getDefaultItemStack() {
        return Items.ARROW.getDefaultStack();
    }
}