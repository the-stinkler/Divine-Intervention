
package net.mcreator.thedivineintervention.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

import net.mcreator.thedivineintervention.entity.DevistZombieEntity;
import net.mcreator.thedivineintervention.client.model.animations.devistzombieAnimation;
import net.mcreator.thedivineintervention.client.model.Modeldevistzombie;

public class DevistZombieRenderer extends MobRenderer<DevistZombieEntity, Modeldevistzombie<DevistZombieEntity>> {
	public DevistZombieRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(Modeldevistzombie.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(DevistZombieEntity entity) {
		return new ResourceLocation("the_divine_intervention:textures/entities/devistzombie.png");
	}

	@Override
	protected boolean isShaking(DevistZombieEntity entity) {
		return true;
	}

	private static final class AnimatedModel extends Modeldevistzombie<DevistZombieEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<DevistZombieEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(DevistZombieEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animate(entity.animationState0, devistzombieAnimation.idle, ageInTicks, 1f);
				this.animateWalk(devistzombieAnimation.walk, limbSwing, limbSwingAmount, 1f, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(DevistZombieEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}
