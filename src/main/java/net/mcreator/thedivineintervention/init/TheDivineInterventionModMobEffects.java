
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thedivineintervention.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.effect.MobEffect;

import net.mcreator.thedivineintervention.potion.PurityMobEffect;
import net.mcreator.thedivineintervention.potion.GrowingMobEffect;
import net.mcreator.thedivineintervention.potion.ElectrifiedMobEffect;
import net.mcreator.thedivineintervention.potion.CorrosionMobEffect;
import net.mcreator.thedivineintervention.potion.CelularSymbiosisMobEffect;
import net.mcreator.thedivineintervention.potion.BlessingMobEffect;
import net.mcreator.thedivineintervention.potion.BleedingMobEffect;
import net.mcreator.thedivineintervention.TheDivineInterventionMod;

public class TheDivineInterventionModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, TheDivineInterventionMod.MODID);
	public static final RegistryObject<MobEffect> CORROSION = REGISTRY.register("corrosion", () -> new CorrosionMobEffect());
	public static final RegistryObject<MobEffect> BLESSING = REGISTRY.register("blessing", () -> new BlessingMobEffect());
	public static final RegistryObject<MobEffect> CELULAR_SYMBIOSIS = REGISTRY.register("celular_symbiosis", () -> new CelularSymbiosisMobEffect());
	public static final RegistryObject<MobEffect> GROWING = REGISTRY.register("growing", () -> new GrowingMobEffect());
	public static final RegistryObject<MobEffect> PURITY = REGISTRY.register("purity", () -> new PurityMobEffect());
	public static final RegistryObject<MobEffect> ELECTRIFIED = REGISTRY.register("electrified", () -> new ElectrifiedMobEffect());
	public static final RegistryObject<MobEffect> BLEEDING = REGISTRY.register("bleeding", () -> new BleedingMobEffect());
}
