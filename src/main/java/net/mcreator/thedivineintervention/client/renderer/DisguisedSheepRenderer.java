
package net.mcreator.thedivineintervention.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.thedivineintervention.entity.DisguisedSheepEntity;
import net.mcreator.thedivineintervention.client.model.ModelFakeSheep;

public class DisguisedSheepRenderer extends MobRenderer<DisguisedSheepEntity, ModelFakeSheep<DisguisedSheepEntity>> {
	public DisguisedSheepRenderer(EntityRendererProvider.Context context) {
		super(context, new ModelFakeSheep<DisguisedSheepEntity>(context.bakeLayer(ModelFakeSheep.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(DisguisedSheepEntity entity) {
		return new ResourceLocation("the_divine_intervention:textures/entities/sheep-on-planetminecraft-com.png");
	}

	@Override
	protected boolean isShaking(DisguisedSheepEntity entity) {
		return true;
	}
}
