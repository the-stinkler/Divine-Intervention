
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thedivineintervention.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.thedivineintervention.TheDivineInterventionMod;

public class TheDivineInterventionModPotions {
	public static final DeferredRegister<Potion> REGISTRY = DeferredRegister.create(ForgeRegistries.POTIONS, TheDivineInterventionMod.MODID);
	public static final RegistryObject<Potion> EVOLUTION = REGISTRY.register("evolution", () -> new Potion(new MobEffectInstance(TheDivineInterventionModMobEffects.GROWING.get(), 3600, 0, false, true)));
	public static final RegistryObject<Potion> PURIFICATION = REGISTRY.register("purification", () -> new Potion(new MobEffectInstance(TheDivineInterventionModMobEffects.PURITY.get(), 3600, 0, false, true)));
}
