
package net.mcreator.thedivineintervention.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

import net.mcreator.thedivineintervention.entity.CultistEntity;
import net.mcreator.thedivineintervention.client.model.animations.cultistmodelAnimation;
import net.mcreator.thedivineintervention.client.model.Modelcultist;

public class CultistRenderer extends MobRenderer<CultistEntity, Modelcultist<CultistEntity>> {
	public CultistRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(Modelcultist.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(CultistEntity entity) {
		return new ResourceLocation("the_divine_intervention:textures/entities/cultisttexture.png");
	}

	private static final class AnimatedModel extends Modelcultist<CultistEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<CultistEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(CultistEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animate(entity.animationState0, cultistmodelAnimation.idle, ageInTicks, 1f);
				this.animateWalk(cultistmodelAnimation.walk, limbSwing, limbSwingAmount, 1f, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(CultistEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}
