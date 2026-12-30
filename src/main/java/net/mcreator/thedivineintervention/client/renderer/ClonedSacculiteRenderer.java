
package net.mcreator.thedivineintervention.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

import net.mcreator.thedivineintervention.entity.ClonedSacculiteEntity;
import net.mcreator.thedivineintervention.client.model.animations.Asen_Sacculite_AnimatedAnimation;
import net.mcreator.thedivineintervention.client.model.ModelAsen_Sacculite_Animated;

public class ClonedSacculiteRenderer extends MobRenderer<ClonedSacculiteEntity, ModelAsen_Sacculite_Animated<ClonedSacculiteEntity>> {
	public ClonedSacculiteRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(ModelAsen_Sacculite_Animated.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(ClonedSacculiteEntity entity) {
		return new ResourceLocation("the_divine_intervention:textures/entities/clonesacculitetext.png");
	}

	private static final class AnimatedModel extends ModelAsen_Sacculite_Animated<ClonedSacculiteEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<ClonedSacculiteEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(ClonedSacculiteEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animateWalk(Asen_Sacculite_AnimatedAnimation.walk, limbSwing, limbSwingAmount, 2f, 1f);
				this.animate(entity.animationState1, Asen_Sacculite_AnimatedAnimation.brosidlingdosomthinglazyahh, ageInTicks, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(ClonedSacculiteEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}
