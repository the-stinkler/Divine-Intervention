package net.mcreator.thedivineintervention.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import net.mcreator.thedivineintervention.network.TheDivineInterventionModVariables;

public class PhaseConfigRightclickedOnBlockProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		TheDivineInterventionModVariables.MapVariables.get(world).Phase = TheDivineInterventionModVariables.MapVariables.get(world).Phase + 1;
		TheDivineInterventionModVariables.MapVariables.get(world).syncData(world);
		if (entity instanceof Player _player && !_player.level().isClientSide())
			_player.displayClientMessage(Component.literal("Phase Increased"), false);
	}
}
