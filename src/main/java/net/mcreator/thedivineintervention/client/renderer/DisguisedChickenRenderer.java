
package net.mcreator.thedivineintervention.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.ChickenModel;

import net.mcreator.thedivineintervention.entity.DisguisedChickenEntity;

public class DisguisedChickenRenderer extends MobRenderer<DisguisedChickenEntity, ChickenModel<DisguisedChickenEntity>> {
	public DisguisedChickenRenderer(EntityRendererProvider.Context context) {
		super(context, new ChickenModel<DisguisedChickenEntity>(context.bakeLayer(ModelLayers.CHICKEN)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(DisguisedChickenEntity entity) {
		return new ResourceLocation("the_divine_intervention:textures/entities/chicken.png");
	}

	@Override
	protected boolean isShaking(DisguisedChickenEntity entity) {
		return true;
	}
}
