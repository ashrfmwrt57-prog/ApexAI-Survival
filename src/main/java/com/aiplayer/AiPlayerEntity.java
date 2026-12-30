package com.aiplayer;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.SwimGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.World;

import java.util.UUID;

public class AiPlayerEntity extends PathAwareEntity {
    int logs, stone, food, stage;
    UUID hunter;
    private final GatherSystem gather = new GatherSystem(this);
    private final CombatSystem combat = new CombatSystem(this);

    public AiPlayerEntity(EntityType<? extends PathAwareEntity> type, World world) {
        super(type, world);
        setPersistent();
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return MobEntity.createMobAttributes()
            .add(EntityAttributes.GENERIC_MAX_HEALTH, 20)
            .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.3)
            .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 2)
            .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 48);
    }

    @Override
    protected void initGoals() {
        goalSelector.add(0, new SwimGoal(this));
    }

    @Override
    protected void mobTick() {
        super.mobTick();
        if (food > 0 && getHealth() < 14 && age % 40 == 0) {
            food--;
            heal(4);
        }
        if (age % 5 != 0) return;
        if (hunter != null && flee()) return;
        if (combat.tick()) return;
        gather.tick();
    }

    private boolean flee() {
        PlayerEntity p = world.getPlayerByUuid(hunter);
        if (p == null || squaredDistanceTo(p) > 576) return false;
        double angle = Math.atan2(getZ() - p.getZ(), getX() - p.getX())
            + (random.nextDouble() - 0.5) * 1.5;
        if (getNavigation().isIdle() || age % 20 == 0) {
            getNavigation().startMovingTo(getX() + Math.cos(angle) * 16,
                getY(), getZ() + Math.sin(angle) * 16, 1.35);
        }
        if (squaredDistanceTo(p) < 6 && !p.isCreative()) tryAttack(p);
        return true;
    }

    @Override
    public void writeCustomDataToTag(CompoundTag tag) {
        super.writeCustomDataToTag(tag);
        tag.putInt("Logs", logs);
        tag.putInt("Stone", stone);
        tag.putInt("Food", food);
        tag.putInt("Stage", stage);
        if (hunter != null) tag.putUuid("Hunter", hunter);
    }

    @Override
    public void readCustomDataFromTag(CompoundTag tag) {
        super.readCustomDataFromTag(tag);
        logs = tag.getInt("Logs");
        stone = tag.getInt("Stone");
        food = tag.getInt("Food");
        stage = tag.getInt("Stage");
        hunter = tag.containsUuid("Hunter") ? tag.getUuid("Hunter") : null;
    }
}
