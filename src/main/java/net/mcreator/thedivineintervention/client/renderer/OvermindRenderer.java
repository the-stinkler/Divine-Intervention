
package net.mcreator.thedivineintervention.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.thedivineintervention.entity.OvermindEntity;
import net.mcreator.thedivineintervention.client.model.Modelovermind;

import com.mojang.blaze3d.vertex.PoseStack;

public class OvermindRenderer extends MobRenderer<OvermindEntity, Modelovermind<OvermindEntity>> {
	public OvermindRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelovermind<OvermindEntity>(context.bakeLayer(Modelovermind.LAYER_LOCATION)), 0.5f);
	}

	@Override
	protected void scale(OvermindEntity entity, PoseStack poseStack, float f) {
		poseStack.scale(2f, 2f, 2f);
	}

	@Override
	public ResourceLocation getTextureLocation(OvermindEntity entity) {
		return new ResourceLocation("the_divine_intervention:textures/entities/overmindtext.png");
	}
}
