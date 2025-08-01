package com.justicus;

import com.justicus.entity.CobblemobEntity;
import com.justicus.entity.MobReplacement;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoReplacedEntityRenderer;

import java.util.List;

public class CobblemobsClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		List<MobReplacement<?>> replacements = List.of(
				new MobReplacement<>(
						EntityType.CREEPER,
						id("geo/electrode.geo.json"),
						id("textures/electrode.png"),
						id("animations/electrode.animation.json"),
						"animation.electrode.ground_idle",
						"animation.electrode.ground_walk"
				),
				new MobReplacement<>(
						EntityType.ZOMBIE,
						id("geo/parasect.geo.json"),
						id("textures/parasect.png"),
						id("animations/parasect.animation.json"),
						"animation.parasect.ground_idle",
						"animation.parasect.ground_walk"
//				),
//				new MobReplacement<>(
//						EntityType.SKELETON,
//						id("geo/decidueye.geo.json"),
//						id("textures/decidueye.png"),
//						id("animations/decidueye.animation.json"),
//						"animation.decidueye.ground_idle",
//						"animation.decidueye.ground_walk"
				),
				new MobReplacement<>(
						EntityType.SPIDER,
						id("geo/galvantula.geo.json"),
						id("textures/galvantula.png"),
						id("animations/galvantula.animation.json"),
						"animation.galvantula.ground_idle",
						"animation.galvantula.ground_walk"
				)
		);

		registerAll(replacements);
	}

	private static <T extends LivingEntity> void registerAll(List<MobReplacement<?>> list) {
		for (MobReplacement<?> rep : list) {
			EntityType<? extends LivingEntity> type = (EntityType<? extends LivingEntity>) rep.targetType;

			EntityRendererFactory<LivingEntity> factory = createFactory((MobReplacement<LivingEntity>) rep);

			EntityRendererRegistry.register(type, factory);
		}
	}

	private static <T extends LivingEntity> EntityRendererFactory<T> createFactory(MobReplacement<T> rep) {
		return ctx -> {
            GeoModel<CobblemobEntity<T>> model = new GenericGeoModel<>(rep);
            CobblemobEntity<T> replacer = new CobblemobEntity<>(rep);
            return new GeoReplacedEntityRenderer<>(ctx, model, replacer);
        };
	}

	private static Identifier id(String path) {
		return Identifier.of(Cobblemobs.MOD_ID, path);
	}

	private static class GenericGeoModel<T extends LivingEntity> extends GeoModel<CobblemobEntity<T>> {

		private final MobReplacement<T> rep;

		GenericGeoModel(MobReplacement<T> rep) {
			this.rep = rep;
		}

		@Override
		public Identifier getModelResource(CobblemobEntity<T> entity) {
			return rep.model;
		}

		@Override
		public Identifier getTextureResource(CobblemobEntity<T> entity) {
			return rep.texture;
		}

		@Override
		public Identifier getAnimationResource(CobblemobEntity<T> entity) {
			return rep.animation;
		}
	}
}