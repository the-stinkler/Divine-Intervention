package net.mcreator.thedivineintervention.procedures;

import net.minecraft.world.level.LevelAccessor;

import net.mcreator.thedivineintervention.network.TheDivineInterventionModVariables;

public class SkinwalkerRevealedSpawnProcedure {
	public static boolean execute(LevelAccessor world) {
		if (TheDivineInterventionModVariables.MapVariables.get(world).InvasionActive == true && TheDivineInterventionModVariables.MapVariables.get(world).Phase == 2) {
			return true;
		}
		return false;
	}
}
