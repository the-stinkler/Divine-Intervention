package net.mcreator.thedivineintervention.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.thedivineintervention.entity.EnslavedPatrollerEntity;

public class SurvivalPatrollerProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity.isOnFire() || entity.isInLava()) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 60, 1, false, true));
		} else if (entity.isUnderWater()) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 60, 1, false, true));
		}
		if (entity instanceof Mob _mobEnt5 && _mobEnt5.isAggressive()) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 60, 1, false, false));
			if (entity instanceof EnslavedPatrollerEntity _datEntSetL)
				_datEntSetL.getEntityData().set(EnslavedPatrollerEntity.DATA_chasing, true);
		} else {
			if (entity instanceof EnslavedPatrollerEntity _datEntSetL)
				_datEntSetL.getEntityData().set(EnslavedPatrollerEntity.DATA_chasing, false);
		}
		if (entity instanceof Mob _mobEnt9 && _mobEnt9.isAggressive() && (entity instanceof EnslavedPatrollerEntity _datEntI ? _datEntI.getEntityData().get(EnslavedPatrollerEntity.DATA_patroller_timer) : 0) >= 40) {
			PatrollerSpecialProcedure.execute(world, x, y, z);
			if (entity instanceof EnslavedPatrollerEntity _datEntSetI)
				_datEntSetI.getEntityData().set(EnslavedPatrollerEntity.DATA_patroller_timer, 0);
		} else if (entity instanceof Mob _mobEnt12 && _mobEnt12.isAggressive()) {
			if (entity instanceof EnslavedPatrollerEntity _datEntSetI)
				_datEntSetI.getEntityData().set(EnslavedPatrollerEntity.DATA_patroller_timer, (int) ((entity instanceof EnslavedPatrollerEntity _datEntI ? _datEntI.getEntityData().get(EnslavedPatrollerEntity.DATA_patroller_timer) : 0) + 1));
		}
	}
}
