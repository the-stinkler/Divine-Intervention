
package net.mcreator.thedivineintervention.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.thedivineintervention.entity.MegaversalSheepEntity;
import net.mcreator.thedivineintervention.client.model.ModelSkinwalkerSheep;

public class MegaversalSheepRenderer extends MobRenderer<MegaversalSheepEntity, ModelSkinwalkerSheep<MegaversalSheepEntity>> {
	public MegaversalSheepRenderer(EntityRendererProvider.Context context) {
		super(context, new ModelSkinwalkerSheep<MegaversalSheepEntity>(context.bakeLayer(ModelSkinwalkerSheep.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(MegaversalSheepEntity entity) {
		return new ResourceLocation("the_divine_intervention:textures/entities/sheep-on-planetminecraft-com.png");
	}
}
