
package net.mcreator.thedivineintervention.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

import net.mcreator.thedivineintervention.entity.AssimilatedCowEntity;
import net.mcreator.thedivineintervention.client.model.animations.assimilatedcowAnimation;
import net.mcreator.thedivineintervention.client.model.ModelAssimCow;

public class AssimilatedCowRenderer extends MobRenderer<AssimilatedCowEntity, ModelAssimCow<AssimilatedCowEntity>> {
	public AssimilatedCowRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(ModelAssimCow.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(AssimilatedCowEntity entity) {
		return new ResourceLocation("the_divine_intervention:textures/entities/assimcow.png");
	}

	private static final class AnimatedModel extends ModelAssimCow<AssimilatedCowEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<AssimilatedCowEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(AssimilatedCowEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animate(entity.animationState0, assimilatedcowAnimation.idle, ageInTicks, 1f);
				this.animateWalk(assimilatedcowAnimation.walk, limbSwing, limbSwingAmount, 1f, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(AssimilatedCowEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}
