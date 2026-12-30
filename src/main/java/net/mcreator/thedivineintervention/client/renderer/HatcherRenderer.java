
package net.mcreator.thedivineintervention.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

import net.mcreator.thedivineintervention.entity.HatcherEntity;
import net.mcreator.thedivineintervention.client.model.animations.hatcherAnimation;
import net.mcreator.thedivineintervention.client.model.Modelevilcreeper;

public class HatcherRenderer extends MobRenderer<HatcherEntity, Modelevilcreeper<HatcherEntity>> {
	public HatcherRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(Modelevilcreeper.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(HatcherEntity entity) {
		return new ResourceLocation("the_divine_intervention:textures/entities/hatcher.png");
	}

	private static final class AnimatedModel extends Modelevilcreeper<HatcherEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<HatcherEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(HatcherEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animate(entity.animationState0, hatcherAnimation.idle, ageInTicks, 1f);
				this.animateWalk(hatcherAnimation.walk, limbSwing, limbSwingAmount, 1f, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(HatcherEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}
