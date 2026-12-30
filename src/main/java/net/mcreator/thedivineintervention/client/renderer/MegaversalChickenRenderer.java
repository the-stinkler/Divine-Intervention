
package net.mcreator.thedivineintervention.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

import net.mcreator.thedivineintervention.entity.MegaversalChickenEntity;
import net.mcreator.thedivineintervention.client.model.animations.FakeChickenAnimation;
import net.mcreator.thedivineintervention.client.model.ModelSkinwalkerChick;

public class MegaversalChickenRenderer extends MobRenderer<MegaversalChickenEntity, ModelSkinwalkerChick<MegaversalChickenEntity>> {
	public MegaversalChickenRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(ModelSkinwalkerChick.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(MegaversalChickenEntity entity) {
		return new ResourceLocation("the_divine_intervention:textures/entities/chicken.png");
	}

	private static final class AnimatedModel extends ModelSkinwalkerChick<MegaversalChickenEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<MegaversalChickenEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(MegaversalChickenEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animate(entity.animationState0, FakeChickenAnimation.idle, ageInTicks, 1f);
				this.animateWalk(FakeChickenAnimation.walk, limbSwing, limbSwingAmount, 1f, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(MegaversalChickenEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}
