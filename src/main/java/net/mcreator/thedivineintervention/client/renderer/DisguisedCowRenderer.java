
package net.mcreator.thedivineintervention.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.CowModel;

import net.mcreator.thedivineintervention.entity.DisguisedCowEntity;

public class DisguisedCowRenderer extends MobRenderer<DisguisedCowEntity, CowModel<DisguisedCowEntity>> {
	public DisguisedCowRenderer(EntityRendererProvider.Context context) {
		super(context, new CowModel<DisguisedCowEntity>(context.bakeLayer(ModelLayers.COW)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(DisguisedCowEntity entity) {
		return new ResourceLocation("the_divine_intervention:textures/entities/cow.png");
	}

	@Override
	protected boolean isShaking(DisguisedCowEntity entity) {
		return true;
	}
}
