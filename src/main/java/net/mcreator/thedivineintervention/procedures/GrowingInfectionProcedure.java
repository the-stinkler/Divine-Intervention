package net.mcreator.thedivineintervention.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

import net.mcreator.thedivineintervention.init.TheDivineInterventionModAttributes;

public class GrowingInfectionProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (!(entity instanceof LivingEntity _livingEntity0 && _livingEntity0.getAttributes().hasAttribute(TheDivineInterventionModAttributes.MEGAVERSAL.get()))) {
			entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(ResourceKey.create(Registries.DAMAGE_TYPE, new ResourceLocation("the_divine_intervention:devist")))), 1);
		} else if (entity instanceof LivingEntity _livingEntity3 && _livingEntity3.getAttributes().hasAttribute(TheDivineInterventionModAttributes.MEGAVERSAL.get())) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 60, 1, false, true));
		}
	}
}
