
package net.mcreator.thedivineintervention.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

import net.mcreator.thedivineintervention.entity.FlyingSacculiteEntity;
import net.mcreator.thedivineintervention.client.model.animations.Asen_Sacculite_AnimatedAnimation;
import net.mcreator.thedivineintervention.client.model.ModelAsen_Sacculite_Animated;

public class FlyingSacculiteRenderer extends MobRenderer<FlyingSacculiteEntity, ModelAsen_Sacculite_Animated<FlyingSacculiteEntity>> {
	public FlyingSacculiteRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(ModelAsen_Sacculite_Animated.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(FlyingSacculiteEntity entity) {
		return new ResourceLocation("the_divine_intervention:textures/entities/clonesacculitetext.png");
	}

	private static final class AnimatedModel extends ModelAsen_Sacculite_Animated<FlyingSacculiteEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<FlyingSacculiteEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(FlyingSacculiteEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animate(entity.animationState0, Asen_Sacculite_AnimatedAnimation.plane, ageInTicks, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(FlyingSacculiteEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}
