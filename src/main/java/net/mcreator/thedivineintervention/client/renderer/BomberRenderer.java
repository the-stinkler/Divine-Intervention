
package net.mcreator.thedivineintervention.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.thedivineintervention.entity.BomberEntity;
import net.mcreator.thedivineintervention.client.model.ModelMOABSquid;

public class BomberRenderer extends MobRenderer<BomberEntity, ModelMOABSquid<BomberEntity>> {
	public BomberRenderer(EntityRendererProvider.Context context) {
		super(context, new ModelMOABSquid<BomberEntity>(context.bakeLayer(ModelMOABSquid.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(BomberEntity entity) {
		return new ResourceLocation("the_divine_intervention:textures/entities/bomber.png");
	}
}
