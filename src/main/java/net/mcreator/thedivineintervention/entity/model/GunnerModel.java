package net.mcreator.thedivineintervention.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.thedivineintervention.entity.GunnerEntity;

public class GunnerModel extends GeoModel<GunnerEntity> {
	@Override
	public ResourceLocation getAnimationResource(GunnerEntity entity) {
		return new ResourceLocation("the_divine_intervention", "animations/gunner.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(GunnerEntity entity) {
		return new ResourceLocation("the_divine_intervention", "geo/gunner.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(GunnerEntity entity) {
		return new ResourceLocation("the_divine_intervention", "textures/entities/" + entity.getTexture() + ".png");
	}

}
