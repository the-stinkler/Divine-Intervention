
package net.mcreator.thedivineintervention.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

import net.mcreator.thedivineintervention.entity.LarvaEntity;
import net.mcreator.thedivineintervention.client.model.animations.CustomModelAnimation;
import net.mcreator.thedivineintervention.client.model.Modellarva;

public class LarvaRenderer extends MobRenderer<LarvaEntity, Modellarva<LarvaEntity>> {
	public LarvaRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(Modellarva.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(LarvaEntity entity) {
		return new ResourceLocation("the_divine_intervention:textures/entities/biolarva.png");
	}

	private static final class AnimatedModel extends Modellarva<LarvaEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<LarvaEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(LarvaEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animateWalk(CustomModelAnimation.wiggle, limbSwing, limbSwingAmount, 1f, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(LarvaEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}
