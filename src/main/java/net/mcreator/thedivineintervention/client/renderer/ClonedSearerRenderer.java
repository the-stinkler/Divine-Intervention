
package net.mcreator.thedivineintervention.client.renderer;

import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.cache.object.BakedGeoModel;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;

import net.mcreator.thedivineintervention.entity.model.ClonedSearerModel;
import net.mcreator.thedivineintervention.entity.layer.ClonedSearerLayer;
import net.mcreator.thedivineintervention.entity.ClonedSearerEntity;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

public class ClonedSearerRenderer extends GeoEntityRenderer<ClonedSearerEntity> {
	public ClonedSearerRenderer(EntityRendererProvider.Context renderManager) {
		super(renderManager, new ClonedSearerModel());
		this.shadowRadius = 0.5f;
		this.addRenderLayer(new ClonedSearerLayer(this));
	}

	@Override
	public RenderType getRenderType(ClonedSearerEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
		return RenderType.entityTranslucent(getTextureLocation(animatable));
	}

	@Override
	public void preRender(PoseStack poseStack, ClonedSearerEntity entity, BakedGeoModel model, MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender, float partialTick, int packedLight, int packedOverlay, float red, float green,
			float blue, float alpha) {
		float scale = 1f;
		this.scaleHeight = scale;
		this.scaleWidth = scale;
		super.preRender(poseStack, entity, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha);
	}
}
