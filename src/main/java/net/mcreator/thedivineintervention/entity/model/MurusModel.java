package net.mcreator.thedivineintervention.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.thedivineintervention.entity.MurusEntity;

public class MurusModel extends GeoModel<MurusEntity> {
	@Override
	public ResourceLocation getAnimationResource(MurusEntity entity) {
		return new ResourceLocation("the_divine_intervention", "animations/murus.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(MurusEntity entity) {
		return new ResourceLocation("the_divine_intervention", "geo/murus.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(MurusEntity entity) {
		return new ResourceLocation("the_divine_intervention", "textures/entities/" + entity.getTexture() + ".png");
	}

}
