
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thedivineintervention.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;

import net.mcreator.thedivineintervention.block.TitaniumOreBlock;
import net.mcreator.thedivineintervention.block.TickingFleshBlockBlock;
import net.mcreator.thedivineintervention.block.TickingDevistSandBlock;
import net.mcreator.thedivineintervention.block.TickingAfflictedDirtBlock;
import net.mcreator.thedivineintervention.block.TickingAffStoneBlock;
import net.mcreator.thedivineintervention.block.ForgetmenotBlock;
import net.mcreator.thedivineintervention.block.FleshBlockBlock;
import net.mcreator.thedivineintervention.block.DevistVinesBlock;
import net.mcreator.thedivineintervention.block.DevistSandBlock;
import net.mcreator.thedivineintervention.block.AmmoniteOreBlock;
import net.mcreator.thedivineintervention.block.AfflictedWoodBlock;
import net.mcreator.thedivineintervention.block.AfflictedStoneBlock;
import net.mcreator.thedivineintervention.block.AfflictedStairsBlock;
import net.mcreator.thedivineintervention.block.AfflictedSlabBlock;
import net.mcreator.thedivineintervention.block.AfflictedPressurePlateBlock;
import net.mcreator.thedivineintervention.block.AfflictedPlanksBlock;
import net.mcreator.thedivineintervention.block.AfflictedLogBlock;
import net.mcreator.thedivineintervention.block.AfflictedLeavesBlock;
import net.mcreator.thedivineintervention.block.AfflictedFenceGateBlock;
import net.mcreator.thedivineintervention.block.AfflictedFenceBlock;
import net.mcreator.thedivineintervention.block.AfflictedDirtBlock;
import net.mcreator.thedivineintervention.block.AfflictedButtonBlock;
import net.mcreator.thedivineintervention.TheDivineInterventionMod;

public class TheDivineInterventionModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, TheDivineInterventionMod.MODID);
	public static final RegistryObject<Block> AFFLICTED_DIRT = REGISTRY.register("afflicted_dirt", () -> new AfflictedDirtBlock());
	public static final RegistryObject<Block> AFFLICTED_STONE = REGISTRY.register("afflicted_stone", () -> new AfflictedStoneBlock());
	public static final RegistryObject<Block> AMMONITE_ORE = REGISTRY.register("ammonite_ore", () -> new AmmoniteOreBlock());
	public static final RegistryObject<Block> FORGETMENOT = REGISTRY.register("forgetmenot", () -> new ForgetmenotBlock());
	public static final RegistryObject<Block> TITANIUM_ORE = REGISTRY.register("titanium_ore", () -> new TitaniumOreBlock());
	public static final RegistryObject<Block> AFFLICTED_WOOD = REGISTRY.register("afflicted_wood", () -> new AfflictedWoodBlock());
	public static final RegistryObject<Block> AFFLICTED_LOG = REGISTRY.register("afflicted_log", () -> new AfflictedLogBlock());
	public static final RegistryObject<Block> AFFLICTED_PLANKS = REGISTRY.register("afflicted_planks", () -> new AfflictedPlanksBlock());
	public static final RegistryObject<Block> AFFLICTED_LEAVES = REGISTRY.register("afflicted_leaves", () -> new AfflictedLeavesBlock());
	public static final RegistryObject<Block> AFFLICTED_STAIRS = REGISTRY.register("afflicted_stairs", () -> new AfflictedStairsBlock());
	public static final RegistryObject<Block> AFFLICTED_SLAB = REGISTRY.register("afflicted_slab", () -> new AfflictedSlabBlock());
	public static final RegistryObject<Block> AFFLICTED_FENCE = REGISTRY.register("afflicted_fence", () -> new AfflictedFenceBlock());
	public static final RegistryObject<Block> AFFLICTED_FENCE_GATE = REGISTRY.register("afflicted_fence_gate", () -> new AfflictedFenceGateBlock());
	public static final RegistryObject<Block> AFFLICTED_PRESSURE_PLATE = REGISTRY.register("afflicted_pressure_plate", () -> new AfflictedPressurePlateBlock());
	public static final RegistryObject<Block> AFFLICTED_BUTTON = REGISTRY.register("afflicted_button", () -> new AfflictedButtonBlock());
	public static final RegistryObject<Block> FLESH_BLOCK = REGISTRY.register("flesh_block", () -> new FleshBlockBlock());
	public static final RegistryObject<Block> TICKING_AFFLICTED_DIRT = REGISTRY.register("ticking_afflicted_dirt", () -> new TickingAfflictedDirtBlock());
	public static final RegistryObject<Block> TICKING_AFF_STONE = REGISTRY.register("ticking_aff_stone", () -> new TickingAffStoneBlock());
	public static final RegistryObject<Block> TICKING_FLESH_BLOCK = REGISTRY.register("ticking_flesh_block", () -> new TickingFleshBlockBlock());
	public static final RegistryObject<Block> DEVIST_SAND = REGISTRY.register("devist_sand", () -> new DevistSandBlock());
	public static final RegistryObject<Block> TICKING_DEVIST_SAND = REGISTRY.register("ticking_devist_sand", () -> new TickingDevistSandBlock());
	public static final RegistryObject<Block> DEVIST_VINES = REGISTRY.register("devist_vines", () -> new DevistVinesBlock());
	// Start of user code block custom blocks
	// End of user code block custom blocks
}
