package net.mcreator.thedivineintervention.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.monster.Spider;
import net.minecraft.world.entity.monster.Skeleton;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

import net.mcreator.thedivineintervention.network.TheDivineInterventionModVariables;
import net.mcreator.thedivineintervention.init.TheDivineInterventionModEntities;
import net.mcreator.thedivineintervention.entity.ConvertedETrooperEntity;

public class InfectionMobProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof Pig) {
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = TheDivineInterventionModEntities.ASSIMILATED_PIG.get().spawn(_level, BlockPos.containing(x, y, z), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement(0, 0, 0);
				}
			}
			TheDivineInterventionModVariables.MapVariables.get(world).Points = TheDivineInterventionModVariables.MapVariables.get(world).Points + 1;
			TheDivineInterventionModVariables.MapVariables.get(world).syncData(world);
		} else if (entity instanceof Player) {
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = TheDivineInterventionModEntities.DEVIST_ZOMBIE.get().spawn(_level, BlockPos.containing(x, y, z), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement(0, 0, 0);
				}
			}
			TheDivineInterventionModVariables.MapVariables.get(world).Points = TheDivineInterventionModVariables.MapVariables.get(world).Points + 1;
			TheDivineInterventionModVariables.MapVariables.get(world).syncData(world);
		} else if (entity instanceof Skeleton) {
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = TheDivineInterventionModEntities.BRUTE.get().spawn(_level, BlockPos.containing(x, y, z), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement(0, 0, 0);
				}
			}
			TheDivineInterventionModVariables.MapVariables.get(world).Points = TheDivineInterventionModVariables.MapVariables.get(world).Points + 1;
			TheDivineInterventionModVariables.MapVariables.get(world).syncData(world);
		} else if (entity instanceof Creeper) {
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = TheDivineInterventionModEntities.HATCHER.get().spawn(_level, BlockPos.containing(x, y, z), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement(0, 0, 0);
				}
			}
			TheDivineInterventionModVariables.MapVariables.get(world).Points = TheDivineInterventionModVariables.MapVariables.get(world).Points + 1;
			TheDivineInterventionModVariables.MapVariables.get(world).syncData(world);
		} else if (entity instanceof EnderMan) {
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = TheDivineInterventionModEntities.SUMMONER.get().spawn(_level, BlockPos.containing(x, y, z), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement(0, 0, 0);
				}
			}
			TheDivineInterventionModVariables.MapVariables.get(world).Points = TheDivineInterventionModVariables.MapVariables.get(world).Points + 1;
			TheDivineInterventionModVariables.MapVariables.get(world).syncData(world);
		} else if (entity instanceof Cow) {
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = TheDivineInterventionModEntities.ASSIMILATED_COW.get().spawn(_level, BlockPos.containing(x, y, z), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement(0, 0, 0);
				}
			}
			TheDivineInterventionModVariables.MapVariables.get(world).Points = TheDivineInterventionModVariables.MapVariables.get(world).Points + 1;
			TheDivineInterventionModVariables.MapVariables.get(world).syncData(world);
		} else if (entity instanceof Sheep) {
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = TheDivineInterventionModEntities.ASSIMILATED_SHEEP.get().spawn(_level, BlockPos.containing(x, y, z), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement(0, 0, 0);
				}
			}
			TheDivineInterventionModVariables.MapVariables.get(world).Points = TheDivineInterventionModVariables.MapVariables.get(world).Points + 1;
			TheDivineInterventionModVariables.MapVariables.get(world).syncData(world);
		} else if (entity instanceof Chicken) {
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = TheDivineInterventionModEntities.ASSIMILATED_CHICKEN.get().spawn(_level, BlockPos.containing(x, y, z), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement(0, 0, 0);
				}
			}
			TheDivineInterventionModVariables.MapVariables.get(world).Points = TheDivineInterventionModVariables.MapVariables.get(world).Points + 1;
			TheDivineInterventionModVariables.MapVariables.get(world).syncData(world);
		} else if (entity instanceof Spider) {
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = TheDivineInterventionModEntities.GUNNER.get().spawn(_level, BlockPos.containing(x, y, z), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement(0, 0, 0);
				}
			}
			TheDivineInterventionModVariables.MapVariables.get(world).Points = TheDivineInterventionModVariables.MapVariables.get(world).Points + 1;
			TheDivineInterventionModVariables.MapVariables.get(world).syncData(world);
		} else if (entity instanceof ConvertedETrooperEntity) {
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = TheDivineInterventionModEntities.E_TROOPER.get().spawn(_level, BlockPos.containing(x, y, z), MobSpawnType.MOB_SUMMONED);
				if (entityToSpawn != null) {
					entityToSpawn.setDeltaMovement(0, 0, 0);
				}
			}
			TheDivineInterventionModVariables.MapVariables.get(world).Points = TheDivineInterventionModVariables.MapVariables.get(world).Points + 1;
			TheDivineInterventionModVariables.MapVariables.get(world).syncData(world);
		} else {
			TheDivineInterventionModVariables.MapVariables.get(world).Points = TheDivineInterventionModVariables.MapVariables.get(world).Points + 1;
			TheDivineInterventionModVariables.MapVariables.get(world).syncData(world);
		}
	}
}
