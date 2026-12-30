
package net.mcreator.thedivineintervention.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

import net.mcreator.thedivineintervention.entity.AssimilatedChickenEntity;
import net.mcreator.thedivineintervention.client.model.animations.assimilatedchickenAnimation;
import net.mcreator.thedivineintervention.client.model.Modelchicken;

public class AssimilatedChickenRenderer extends MobRenderer<AssimilatedChickenEntity, Modelchicken<AssimilatedChickenEntity>> {
	public AssimilatedChickenRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(Modelchicken.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(AssimilatedChickenEntity entity) {
		return new ResourceLocation("the_divine_intervention:textures/entities/evilchicken.png");
	}

	private static final class AnimatedModel extends Modelchicken<AssimilatedChickenEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<AssimilatedChickenEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(AssimilatedChickenEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animate(entity.animationState0, assimilatedchickenAnimation.idle, ageInTicks, 1f);
				this.animateWalk(assimilatedchickenAnimation.walk, limbSwing, limbSwingAmount, 1f, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(AssimilatedChickenEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}
