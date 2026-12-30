package net.mcreator.thedivineintervention.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.thedivineintervention.entity.WoolhavenEntity;

public class WoolhavenModel extends GeoModel<WoolhavenEntity> {
	@Override
	public ResourceLocation getAnimationResource(WoolhavenEntity entity) {
		return new ResourceLocation("the_divine_intervention", "animations/woolhaven.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(WoolhavenEntity entity) {
		return new ResourceLocation("the_divine_intervention", "geo/woolhaven.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(WoolhavenEntity entity) {
		return new ResourceLocation("the_divine_intervention", "textures/entities/" + entity.getTexture() + ".png");
	}

}
