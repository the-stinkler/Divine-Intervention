package net.mcreator.thedivineintervention.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.thedivineintervention.entity.ButcherEntity;

public class ButcherModel extends GeoModel<ButcherEntity> {
	@Override
	public ResourceLocation getAnimationResource(ButcherEntity entity) {
		return new ResourceLocation("the_divine_intervention", "animations/butcher.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(ButcherEntity entity) {
		return new ResourceLocation("the_divine_intervention", "geo/butcher.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(ButcherEntity entity) {
		return new ResourceLocation("the_divine_intervention", "textures/entities/" + entity.getTexture() + ".png");
	}

}
