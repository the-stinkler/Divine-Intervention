
package net.mcreator.thedivineintervention.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

import net.mcreator.thedivineintervention.entity.MegaversalPigEntity;
import net.mcreator.thedivineintervention.client.model.animations.fakepigAnimation;
import net.mcreator.thedivineintervention.client.model.Modelfakepig;

public class MegaversalPigRenderer extends MobRenderer<MegaversalPigEntity, Modelfakepig<MegaversalPigEntity>> {
	public MegaversalPigRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(Modelfakepig.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(MegaversalPigEntity entity) {
		return new ResourceLocation("the_divine_intervention:textures/entities/fakepigtexture.png");
	}

	private static final class AnimatedModel extends Modelfakepig<MegaversalPigEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<MegaversalPigEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(MegaversalPigEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animate(entity.animationState0, fakepigAnimation.idle, ageInTicks, 1f);
				this.animateWalk(fakepigAnimation.walk, limbSwing, limbSwingAmount, 1f, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(MegaversalPigEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}
