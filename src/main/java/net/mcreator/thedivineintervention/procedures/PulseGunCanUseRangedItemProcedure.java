package net.mcreator.thedivineintervention.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.thedivineintervention.init.TheDivineInterventionModItems;

public class PulseGunCanUseRangedItemProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		if (entity instanceof Player _playerHasItem ? _playerHasItem.getInventory().contains(new ItemStack(TheDivineInterventionModItems.PULSE_AMMO.get())) : false) {
			return true;
		}
		return false;
	}
}
