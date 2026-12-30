
package net.mcreator.thedivineintervention.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

import net.mcreator.thedivineintervention.entity.MegaversalCowEntity;
import net.mcreator.thedivineintervention.client.model.animations.cowskinwalkerAnimation;
import net.mcreator.thedivineintervention.client.model.Modelcowstalker;

public class MegaversalCowRenderer extends MobRenderer<MegaversalCowEntity, Modelcowstalker<MegaversalCowEntity>> {
	public MegaversalCowRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(Modelcowstalker.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(MegaversalCowEntity entity) {
		return new ResourceLocation("the_divine_intervention:textures/entities/cow.png");
	}

	private static final class AnimatedModel extends Modelcowstalker<MegaversalCowEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<MegaversalCowEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(MegaversalCowEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animate(entity.animationState0, cowskinwalkerAnimation.idle, ageInTicks, 1f);
				this.animateWalk(cowskinwalkerAnimation.run, limbSwing, limbSwingAmount, 1f, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(MegaversalCowEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}
