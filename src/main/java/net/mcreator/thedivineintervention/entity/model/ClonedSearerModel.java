package net.mcreator.thedivineintervention.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.thedivineintervention.entity.ClonedSearerEntity;

public class ClonedSearerModel extends GeoModel<ClonedSearerEntity> {
	@Override
	public ResourceLocation getAnimationResource(ClonedSearerEntity entity) {
		return new ResourceLocation("the_divine_intervention", "animations/clonedsearer.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(ClonedSearerEntity entity) {
		return new ResourceLocation("the_divine_intervention", "geo/clonedsearer.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(ClonedSearerEntity entity) {
		return new ResourceLocation("the_divine_intervention", "textures/entities/" + entity.getTexture() + ".png");
	}

}
