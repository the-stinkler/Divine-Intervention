
package net.mcreator.thedivineintervention.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.thedivineintervention.entity.BiobombEntity;
import net.mcreator.thedivineintervention.client.model.Modelbiobomb;

public class BiobombRenderer extends MobRenderer<BiobombEntity, Modelbiobomb<BiobombEntity>> {
	public BiobombRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelbiobomb<BiobombEntity>(context.bakeLayer(Modelbiobomb.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(BiobombEntity entity) {
		return new ResourceLocation("the_divine_intervention:textures/entities/bomb.png");
	}
}
