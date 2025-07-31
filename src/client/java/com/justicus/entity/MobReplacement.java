package com.justicus.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.util.Identifier;

public class MobReplacement<T extends Entity> {
    public final EntityType<T> targetType;
    public final Identifier model;
    public final Identifier texture;
    public final Identifier animation;
    public final String idleAnimName;
    public final String walkAnimName;

    public MobReplacement(
            EntityType<T> targetType,
            Identifier model,
            Identifier texture,
            Identifier animation,
            String idleAnimName,
            String walkAnimName
    ) {
        this.targetType = targetType;
        this.model      = model;
        this.texture    = texture;
        this.animation  = animation;
        this.idleAnimName = idleAnimName;
        this.walkAnimName = walkAnimName;
    }
}
