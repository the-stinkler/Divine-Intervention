package net.mcreator.thedivineintervention.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

public class ClonedSacculitePlaybackConditionProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		if ((entity instanceof Player _plr ? _plr.getAbilities().getWalkingSpeed() : 0) == 0) {
			return true;
		} else if ((entity instanceof Player _plr ? _plr.getAbilities().getWalkingSpeed() : 0) > 0) {
			return false;
		}
		return true;
	}
}
