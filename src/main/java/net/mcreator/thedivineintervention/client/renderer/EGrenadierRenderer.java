
package net.mcreator.thedivineintervention.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.HumanoidModel;

import net.mcreator.thedivineintervention.entity.EGrenadierEntity;

public class EGrenadierRenderer extends HumanoidMobRenderer<EGrenadierEntity, HumanoidModel<EGrenadierEntity>> {
	public EGrenadierRenderer(EntityRendererProvider.Context context) {
		super(context, new HumanoidModel<EGrenadierEntity>(context.bakeLayer(ModelLayers.PLAYER)), 0.5f);
		this.addLayer(new HumanoidArmorLayer(this, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR)), new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR)), context.getModelManager()));
	}

	@Override
	public ResourceLocation getTextureLocation(EGrenadierEntity entity) {
		return new ResourceLocation("the_divine_intervention:textures/entities/etrooper.png");
	}
}
