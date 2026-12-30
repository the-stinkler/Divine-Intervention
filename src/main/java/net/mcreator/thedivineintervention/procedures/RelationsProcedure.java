package net.mcreator.thedivineintervention.procedures;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.thedivineintervention.init.TheDivineInterventionModAttributes;

public class RelationsProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		return (entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null) == null
				? false
				: entity instanceof LivingEntity _livingEntity2 && _livingEntity2.getAttributes().hasAttribute(TheDivineInterventionModAttributes.MEGAVERSAL.get())
						&& !(entity instanceof LivingEntity _livingEntity4 && _livingEntity4.getAttributes().hasAttribute(TheDivineInterventionModAttributes.MEGAVERSAL.get()))
						&& (entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null).isAlive();
	}
}
