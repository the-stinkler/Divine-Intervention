package net.mcreator.thedivineintervention.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import net.mcreator.thedivineintervention.entity.OvermindEntity;

public class OvermindTimerProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof OvermindEntity _datEntI ? _datEntI.getEntityData().get(OvermindEntity.DATA_overmind_timer) : 0) >= 60) {
			OvermindSummonProcedure.execute(world, x, y, z);
			if (entity instanceof OvermindEntity _datEntSetI)
				_datEntSetI.getEntityData().set(OvermindEntity.DATA_overmind_timer, 0);
		} else {
			if (entity instanceof OvermindEntity _datEntSetI)
				_datEntSetI.getEntityData().set(OvermindEntity.DATA_overmind_timer, (int) ((entity instanceof OvermindEntity _datEntI ? _datEntI.getEntityData().get(OvermindEntity.DATA_overmind_timer) : 0) + 1));
		}
	}
}
