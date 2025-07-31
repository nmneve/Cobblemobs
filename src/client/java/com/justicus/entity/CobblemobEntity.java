package com.justicus.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import software.bernie.geckolib.animatable.GeoReplacedEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

public class CobblemobEntity<T extends LivingEntity> implements GeoReplacedEntity {
    private final MobReplacement<T> desc;
    private T current;
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public CobblemobEntity(MobReplacement<T> desc) {
        this.desc = desc;
    }

    @Override
    public EntityType<?> getReplacingEntityType() {
        return desc.targetType;
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(
                this,
                "controller",
                0, // transition delay
                state -> {
                    if (state.isMoving()) {
                        state.setAndContinue(RawAnimation.begin().thenLoop("animation.electrode.ground_walk"));
                    } else {
                        state.setAndContinue(RawAnimation.begin().thenLoop("animation.electrode.ground_idle"));
                    }
                    return PlayState.CONTINUE;
                }
        ));
    }


}
