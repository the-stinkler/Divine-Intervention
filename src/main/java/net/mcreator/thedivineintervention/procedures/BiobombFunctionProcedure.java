package net.mcreator.thedivineintervention.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

import net.mcreator.thedivineintervention.init.TheDivineInterventionModEntities;
import net.mcreator.thedivineintervention.TheDivineInterventionMod;

public class BiobombFunctionProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		TheDivineInterventionMod.queueServerWork(60, () -> {
			if (world instanceof Level _level && !_level.isClientSide())
				_level.explode(null, x, y, z, 4, Level.ExplosionInteraction.MOB);
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = TheDivineInterventionModEntities.LARVA.get().spawn(_level, BlockPos.containing(x, y, z), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement(0, 0, 0);
				}
			}
		});
	}
}
