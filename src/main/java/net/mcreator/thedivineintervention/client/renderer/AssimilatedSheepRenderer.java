
package net.mcreator.thedivineintervention.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.thedivineintervention.entity.AssimilatedSheepEntity;
import net.mcreator.thedivineintervention.client.model.ModelAssimSheep;

public class AssimilatedSheepRenderer extends MobRenderer<AssimilatedSheepEntity, ModelAssimSheep<AssimilatedSheepEntity>> {
	public AssimilatedSheepRenderer(EntityRendererProvider.Context context) {
		super(context, new ModelAssimSheep<AssimilatedSheepEntity>(context.bakeLayer(ModelAssimSheep.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(AssimilatedSheepEntity entity) {
		return new ResourceLocation("the_divine_intervention:textures/entities/assimsheeptext.png");
	}
}
