package net.mcreator.thedivineintervention.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.thedivineintervention.entity.EnslavedPatrollerEntity;

public class EnslavedPatrollerModel extends GeoModel<EnslavedPatrollerEntity> {
	@Override
	public ResourceLocation getAnimationResource(EnslavedPatrollerEntity entity) {
		return new ResourceLocation("the_divine_intervention", "animations/enslavedpatroller.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(EnslavedPatrollerEntity entity) {
		return new ResourceLocation("the_divine_intervention", "geo/enslavedpatroller.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(EnslavedPatrollerEntity entity) {
		return new ResourceLocation("the_divine_intervention", "textures/entities/" + entity.getTexture() + ".png");
	}

}
