
package net.mcreator.thedivineintervention.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.thedivineintervention.entity.DisguisedPigEntity;
import net.mcreator.thedivineintervention.client.model.Modelpighidden;

public class DisguisedPigRenderer extends MobRenderer<DisguisedPigEntity, Modelpighidden<DisguisedPigEntity>> {
	public DisguisedPigRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelpighidden<DisguisedPigEntity>(context.bakeLayer(Modelpighidden.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(DisguisedPigEntity entity) {
		return new ResourceLocation("the_divine_intervention:textures/entities/pighidden.png");
	}

	@Override
	protected boolean isShaking(DisguisedPigEntity entity) {
		return true;
	}
}
