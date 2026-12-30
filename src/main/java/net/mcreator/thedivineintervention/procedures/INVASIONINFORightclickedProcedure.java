package net.mcreator.thedivineintervention.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import net.mcreator.thedivineintervention.network.TheDivineInterventionModVariables;

public class INVASIONINFORightclickedProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof Player _player && !_player.level().isClientSide())
			_player.displayClientMessage(Component.literal(("Current Phase: " + TheDivineInterventionModVariables.MapVariables.get(world).Phase)), false);
		if (entity instanceof Player _player && !_player.level().isClientSide())
			_player.displayClientMessage(Component.literal(("Points: " + TheDivineInterventionModVariables.MapVariables.get(world).Points)), false);
	}
}
