package com.justicus.model;

import com.justicus.Cobblemobs;
import com.justicus.entity.CobblemobEntity;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.model.GeoModel;

public class CreeperGeoModel extends GeoModel<CobblemobEntity> {
    private final Identifier model = Identifier.of(Cobblemobs.MOD_ID, "geo/electrode.geo.json");
    private final Identifier texture = Identifier.of(Cobblemobs.MOD_ID, "textures/electrode.png");
    private final Identifier animation  = Identifier.of(Cobblemobs.MOD_ID, "animations/electrode.animation.json");

    @Override
    public Identifier getModelResource(CobblemobEntity cobblemobEntity) {
        return model;
    }

    @Override
    public Identifier getTextureResource(CobblemobEntity cobblemobEntity) {
        return texture;
    }

    @Override
    public Identifier getAnimationResource(CobblemobEntity cobblemobEntity) {
        return animation;
    }
}
