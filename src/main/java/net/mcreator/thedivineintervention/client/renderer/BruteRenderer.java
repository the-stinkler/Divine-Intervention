
package net.mcreator.thedivineintervention.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.thedivineintervention.entity.BruteEntity;
import net.mcreator.thedivineintervention.client.model.Modelbruteskeleton;

public class BruteRenderer extends MobRenderer<BruteEntity, Modelbruteskeleton<BruteEntity>> {
	public BruteRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelbruteskeleton<BruteEntity>(context.bakeLayer(Modelbruteskeleton.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(BruteEntity entity) {
		return new ResourceLocation("the_divine_intervention:textures/entities/bruteskel.png");
	}
}
