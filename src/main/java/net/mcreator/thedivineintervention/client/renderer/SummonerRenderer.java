
package net.mcreator.thedivineintervention.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.thedivineintervention.entity.SummonerEntity;
import net.mcreator.thedivineintervention.client.model.Modelevilenderman;

public class SummonerRenderer extends MobRenderer<SummonerEntity, Modelevilenderman<SummonerEntity>> {
	public SummonerRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelevilenderman<SummonerEntity>(context.bakeLayer(Modelevilenderman.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(SummonerEntity entity) {
		return new ResourceLocation("the_divine_intervention:textures/entities/summoner.png");
	}
}
