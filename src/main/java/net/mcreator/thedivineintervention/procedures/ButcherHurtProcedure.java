package net.mcreator.thedivineintervention.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.thedivineintervention.init.TheDivineInterventionModMobEffects;

public class ButcherHurtProcedure {
	public static void execute(Entity sourceentity) {
		if (sourceentity == null)
			return;
		if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(TheDivineInterventionModMobEffects.BLEEDING.get(), 60, 1, false, false));
	}
}
