package com.justicus;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.entity.EntityType;
import com.justicus.renderer.CreeperGeoRenderer;

public class CobblemobsClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		EntityRendererRegistry.register(EntityType.CREEPER, CreeperGeoRenderer::new);
	}
}