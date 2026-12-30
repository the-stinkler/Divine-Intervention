package net.mcreator.thedivineintervention.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.advancements.Advancement;

import net.mcreator.thedivineintervention.network.TheDivineInterventionModVariables;
import net.mcreator.thedivineintervention.init.TheDivineInterventionModItems;

public class InvasionToggleProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (TheDivineInterventionModVariables.MapVariables.get(world).InvasionActive == false) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 180, 1, false, false));
			if (world instanceof ServerLevel _level)
				_level.sendParticles(ParticleTypes.SCULK_SOUL, x, y, z, 26, 3, 3, 3, 0.3);
			TheDivineInterventionModVariables.MapVariables.get(world).InvasionActive = true;
			TheDivineInterventionModVariables.MapVariables.get(world).syncData(world);
			TheDivineInterventionModVariables.MapVariables.get(world).Points = 1000;
			TheDivineInterventionModVariables.MapVariables.get(world).syncData(world);
			if (entity instanceof Player _player) {
				ItemStack _stktoremove = new ItemStack(TheDivineInterventionModItems.TRANSMITTER.get());
				_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), 1, _player.inventoryMenu.getCraftSlots());
			}
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("\u00A7lYou have let us in"), false);
			if (entity instanceof ServerPlayer _player) {
				Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("the_divine_intervention:the_takeover"));
				AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
				if (!_ap.isDone()) {
					for (String criteria : _ap.getRemainingCriteria())
						_player.getAdvancements().award(_adv, criteria);
				}
			}
		} else if (TheDivineInterventionModVariables.MapVariables.get(world).InvasionActive == true) {
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("\u00A7lIt is futile to try ending the invasion."), false);
		}
	}
}
