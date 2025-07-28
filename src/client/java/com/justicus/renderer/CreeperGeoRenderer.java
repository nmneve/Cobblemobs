package com.justicus.renderer;

import com.justicus.entity.CobbleCreeperEntity;
import com.justicus.model.CreeperGeoModel;
import net.minecraft.client.render.entity.EntityRendererFactory;
import software.bernie.geckolib.renderer.GeoReplacedEntityRenderer;
import net.minecraft.entity.mob.CreeperEntity;

public class CreeperGeoRenderer extends GeoReplacedEntityRenderer<CreeperEntity, CobbleCreeperEntity>{
    public CreeperGeoRenderer(EntityRendererFactory.Context ctx) {
        super(ctx, new CreeperGeoModel(), new CobbleCreeperEntity());
    }
}
