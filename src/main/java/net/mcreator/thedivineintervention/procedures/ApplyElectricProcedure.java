package net.mcreator.thedivineintervention.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.thedivineintervention.init.TheDivineInterventionModMobEffects;

public class ApplyElectricProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(TheDivineInterventionModMobEffects.ELECTRIFIED.get(), 60, 1, false, true));
	}
}
