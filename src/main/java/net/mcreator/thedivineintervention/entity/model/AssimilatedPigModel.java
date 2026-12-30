package net.mcreator.thedivineintervention.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.thedivineintervention.entity.AssimilatedPigEntity;

public class AssimilatedPigModel extends GeoModel<AssimilatedPigEntity> {
	@Override
	public ResourceLocation getAnimationResource(AssimilatedPigEntity entity) {
		return new ResourceLocation("the_divine_intervention", "animations/assimilatedpig.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(AssimilatedPigEntity entity) {
		return new ResourceLocation("the_divine_intervention", "geo/assimilatedpig.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(AssimilatedPigEntity entity) {
		return new ResourceLocation("the_divine_intervention", "textures/entities/" + entity.getTexture() + ".png");
	}

}
