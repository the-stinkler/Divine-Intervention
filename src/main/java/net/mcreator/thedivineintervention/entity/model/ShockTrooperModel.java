package net.mcreator.thedivineintervention.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.thedivineintervention.entity.ShockTrooperEntity;

public class ShockTrooperModel extends GeoModel<ShockTrooperEntity> {
	@Override
	public ResourceLocation getAnimationResource(ShockTrooperEntity entity) {
		return new ResourceLocation("the_divine_intervention", "animations/shocktroop.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(ShockTrooperEntity entity) {
		return new ResourceLocation("the_divine_intervention", "geo/shocktroop.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(ShockTrooperEntity entity) {
		return new ResourceLocation("the_divine_intervention", "textures/entities/" + entity.getTexture() + ".png");
	}

}
