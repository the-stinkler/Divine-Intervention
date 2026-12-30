package net.mcreator.thedivineintervention.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.thedivineintervention.entity.ConvertedETrooperEntity;

public class ConvertedETrooperModel extends GeoModel<ConvertedETrooperEntity> {
	@Override
	public ResourceLocation getAnimationResource(ConvertedETrooperEntity entity) {
		return new ResourceLocation("the_divine_intervention", "animations/convertedetroop.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(ConvertedETrooperEntity entity) {
		return new ResourceLocation("the_divine_intervention", "geo/convertedetroop.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(ConvertedETrooperEntity entity) {
		return new ResourceLocation("the_divine_intervention", "textures/entities/" + entity.getTexture() + ".png");
	}

}
