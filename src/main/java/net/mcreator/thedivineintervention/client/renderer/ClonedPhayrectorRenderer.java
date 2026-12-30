
package net.mcreator.thedivineintervention.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

import net.mcreator.thedivineintervention.entity.ClonedPhayrectorEntity;
import net.mcreator.thedivineintervention.client.model.animations.phayrectorAnimation;
import net.mcreator.thedivineintervention.client.model.Modelphayrector;

public class ClonedPhayrectorRenderer extends MobRenderer<ClonedPhayrectorEntity, Modelphayrector<ClonedPhayrectorEntity>> {
	public ClonedPhayrectorRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(Modelphayrector.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(ClonedPhayrectorEntity entity) {
		return new ResourceLocation("the_divine_intervention:textures/entities/clonephaytext.png");
	}

	private static final class AnimatedModel extends Modelphayrector<ClonedPhayrectorEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<ClonedPhayrectorEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(ClonedPhayrectorEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animate(entity.animationState0, phayrectorAnimation.idle, ageInTicks, 1f);
				this.animateWalk(phayrectorAnimation.walk, limbSwing, limbSwingAmount, 1f, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(ClonedPhayrectorEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}
