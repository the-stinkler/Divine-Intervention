
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thedivineintervention.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.common.ForgeSpawnEggItem;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import net.mcreator.thedivineintervention.item.TransmitterItem;
import net.mcreator.thedivineintervention.item.TitaniumIngotItem;
import net.mcreator.thedivineintervention.item.PulseGunItem;
import net.mcreator.thedivineintervention.item.PulseAmmoItem;
import net.mcreator.thedivineintervention.item.PhaseConfigItem;
import net.mcreator.thedivineintervention.item.OtherwordlyEyeItem;
import net.mcreator.thedivineintervention.item.MegatitaniumSwordItem;
import net.mcreator.thedivineintervention.item.MegatitaniumShovelItem;
import net.mcreator.thedivineintervention.item.MegatitaniumPickaxeItem;
import net.mcreator.thedivineintervention.item.MegatitaniumHoeItem;
import net.mcreator.thedivineintervention.item.MegatitaniumAxeItem;
import net.mcreator.thedivineintervention.item.MegatitaniumArmorItem;
import net.mcreator.thedivineintervention.item.INVASIONINFOItem;
import net.mcreator.thedivineintervention.item.GrenadeItem;
import net.mcreator.thedivineintervention.item.ElectricChargeItem;
import net.mcreator.thedivineintervention.item.CheckerEntityItem;
import net.mcreator.thedivineintervention.item.BlueOrbItem;
import net.mcreator.thedivineintervention.item.AmmoniteItem;
import net.mcreator.thedivineintervention.item.AmmonitanSwordItem;
import net.mcreator.thedivineintervention.item.AmmonitanShovelItem;
import net.mcreator.thedivineintervention.item.AmmonitanPickaxeItem;
import net.mcreator.thedivineintervention.item.AmmonitanHoeItem;
import net.mcreator.thedivineintervention.item.AmmonitanAxeItem;
import net.mcreator.thedivineintervention.item.AmmonitanArmorItem;
import net.mcreator.thedivineintervention.item.AcidChargeItem;
import net.mcreator.thedivineintervention.TheDivineInterventionMod;

public class TheDivineInterventionModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, TheDivineInterventionMod.MODID);
	public static final RegistryObject<Item> MEGAVERSAL_PIG_SPAWN_EGG = REGISTRY.register("megaversal_pig_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.MEGAVERSAL_PIG, -26215, -16776961, new Item.Properties()));
	public static final RegistryObject<Item> OTHERWORDLY_EYE = REGISTRY.register("otherwordly_eye", () -> new OtherwordlyEyeItem());
	public static final RegistryObject<Item> AFFLICTED_DIRT = block(TheDivineInterventionModBlocks.AFFLICTED_DIRT);
	public static final RegistryObject<Item> CULTIST_SPAWN_EGG = REGISTRY.register("cultist_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.CULTIST, -10066330, -205, new Item.Properties()));
	public static final RegistryObject<Item> AFFLICTED_STONE = block(TheDivineInterventionModBlocks.AFFLICTED_STONE);
	public static final RegistryObject<Item> DISGUISED_PIG_SPAWN_EGG = REGISTRY.register("disguised_pig_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.DISGUISED_PIG, -1, -1, new Item.Properties()));
	public static final RegistryObject<Item> AMMONITE = REGISTRY.register("ammonite", () -> new AmmoniteItem());
	public static final RegistryObject<Item> AMMONITE_ORE = block(TheDivineInterventionModBlocks.AMMONITE_ORE);
	public static final RegistryObject<Item> TITANIUM_INGOT = REGISTRY.register("titanium_ingot", () -> new TitaniumIngotItem());
	public static final RegistryObject<Item> AMMONITAN_PICKAXE = REGISTRY.register("ammonitan_pickaxe", () -> new AmmonitanPickaxeItem());
	public static final RegistryObject<Item> AMMONITAN_AXE = REGISTRY.register("ammonitan_axe", () -> new AmmonitanAxeItem());
	public static final RegistryObject<Item> AMMONITAN_SWORD = REGISTRY.register("ammonitan_sword", () -> new AmmonitanSwordItem());
	public static final RegistryObject<Item> AMMONITAN_SHOVEL = REGISTRY.register("ammonitan_shovel", () -> new AmmonitanShovelItem());
	public static final RegistryObject<Item> AMMONITAN_HOE = REGISTRY.register("ammonitan_hoe", () -> new AmmonitanHoeItem());
	public static final RegistryObject<Item> AMMONITAN_ARMOR_HELMET = REGISTRY.register("ammonitan_armor_helmet", () -> new AmmonitanArmorItem.Helmet());
	public static final RegistryObject<Item> AMMONITAN_ARMOR_CHESTPLATE = REGISTRY.register("ammonitan_armor_chestplate", () -> new AmmonitanArmorItem.Chestplate());
	public static final RegistryObject<Item> AMMONITAN_ARMOR_LEGGINGS = REGISTRY.register("ammonitan_armor_leggings", () -> new AmmonitanArmorItem.Leggings());
	public static final RegistryObject<Item> AMMONITAN_ARMOR_BOOTS = REGISTRY.register("ammonitan_armor_boots", () -> new AmmonitanArmorItem.Boots());
	public static final RegistryObject<Item> MEGATITANIUM_PICKAXE = REGISTRY.register("megatitanium_pickaxe", () -> new MegatitaniumPickaxeItem());
	public static final RegistryObject<Item> MEGATITANIUM_AXE = REGISTRY.register("megatitanium_axe", () -> new MegatitaniumAxeItem());
	public static final RegistryObject<Item> MEGATITANIUM_SWORD = REGISTRY.register("megatitanium_sword", () -> new MegatitaniumSwordItem());
	public static final RegistryObject<Item> MEGATITANIUM_SHOVEL = REGISTRY.register("megatitanium_shovel", () -> new MegatitaniumShovelItem());
	public static final RegistryObject<Item> MEGATITANIUM_HOE = REGISTRY.register("megatitanium_hoe", () -> new MegatitaniumHoeItem());
	public static final RegistryObject<Item> MEGATITANIUM_ARMOR_HELMET = REGISTRY.register("megatitanium_armor_helmet", () -> new MegatitaniumArmorItem.Helmet());
	public static final RegistryObject<Item> MEGATITANIUM_ARMOR_CHESTPLATE = REGISTRY.register("megatitanium_armor_chestplate", () -> new MegatitaniumArmorItem.Chestplate());
	public static final RegistryObject<Item> MEGATITANIUM_ARMOR_LEGGINGS = REGISTRY.register("megatitanium_armor_leggings", () -> new MegatitaniumArmorItem.Leggings());
	public static final RegistryObject<Item> MEGATITANIUM_ARMOR_BOOTS = REGISTRY.register("megatitanium_armor_boots", () -> new MegatitaniumArmorItem.Boots());
	public static final RegistryObject<Item> FORGETMENOT = block(TheDivineInterventionModBlocks.FORGETMENOT);
	public static final RegistryObject<Item> TITANIUM_ORE = block(TheDivineInterventionModBlocks.TITANIUM_ORE);
	public static final RegistryObject<Item> CLONED_SACCULITE_SPAWN_EGG = REGISTRY.register("cloned_sacculite_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.CLONED_SACCULITE, -16777216, -1, new Item.Properties()));
	public static final RegistryObject<Item> AFFLICTED_WOOD = block(TheDivineInterventionModBlocks.AFFLICTED_WOOD);
	public static final RegistryObject<Item> AFFLICTED_LOG = block(TheDivineInterventionModBlocks.AFFLICTED_LOG);
	public static final RegistryObject<Item> AFFLICTED_PLANKS = block(TheDivineInterventionModBlocks.AFFLICTED_PLANKS);
	public static final RegistryObject<Item> AFFLICTED_LEAVES = block(TheDivineInterventionModBlocks.AFFLICTED_LEAVES);
	public static final RegistryObject<Item> AFFLICTED_STAIRS = block(TheDivineInterventionModBlocks.AFFLICTED_STAIRS);
	public static final RegistryObject<Item> AFFLICTED_SLAB = block(TheDivineInterventionModBlocks.AFFLICTED_SLAB);
	public static final RegistryObject<Item> AFFLICTED_FENCE = block(TheDivineInterventionModBlocks.AFFLICTED_FENCE);
	public static final RegistryObject<Item> AFFLICTED_FENCE_GATE = block(TheDivineInterventionModBlocks.AFFLICTED_FENCE_GATE);
	public static final RegistryObject<Item> AFFLICTED_PRESSURE_PLATE = block(TheDivineInterventionModBlocks.AFFLICTED_PRESSURE_PLATE);
	public static final RegistryObject<Item> AFFLICTED_BUTTON = block(TheDivineInterventionModBlocks.AFFLICTED_BUTTON);
	public static final RegistryObject<Item> FLESH_BLOCK = block(TheDivineInterventionModBlocks.FLESH_BLOCK);
	public static final RegistryObject<Item> TICKING_AFFLICTED_DIRT = block(TheDivineInterventionModBlocks.TICKING_AFFLICTED_DIRT);
	public static final RegistryObject<Item> TICKING_AFF_STONE = block(TheDivineInterventionModBlocks.TICKING_AFF_STONE);
	public static final RegistryObject<Item> TICKING_FLESH_BLOCK = block(TheDivineInterventionModBlocks.TICKING_FLESH_BLOCK);
	public static final RegistryObject<Item> DEVIST_SAND = block(TheDivineInterventionModBlocks.DEVIST_SAND);
	public static final RegistryObject<Item> TICKING_DEVIST_SAND = block(TheDivineInterventionModBlocks.TICKING_DEVIST_SAND);
	public static final RegistryObject<Item> FLYING_SACCULITE_SPAWN_EGG = REGISTRY.register("flying_sacculite_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.FLYING_SACCULITE, -1, -1, new Item.Properties()));
	public static final RegistryObject<Item> PHASE_CONFIG = REGISTRY.register("phase_config", () -> new PhaseConfigItem());
	public static final RegistryObject<Item> DEVIST_ZOMBIE_SPAWN_EGG = REGISTRY.register("devist_zombie_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.DEVIST_ZOMBIE, -16738048, -1, new Item.Properties()));
	public static final RegistryObject<Item> SUMMONER_SPAWN_EGG = REGISTRY.register("summoner_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.SUMMONER, -16777216, -6749953, new Item.Properties()));
	public static final RegistryObject<Item> BRUTE_SPAWN_EGG = REGISTRY.register("brute_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.BRUTE, -1, -16776961, new Item.Properties()));
	public static final RegistryObject<Item> MEGAVERSAL_COW_SPAWN_EGG = REGISTRY.register("megaversal_cow_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.MEGAVERSAL_COW, -6737152, -1, new Item.Properties()));
	public static final RegistryObject<Item> DISGUISED_COW_SPAWN_EGG = REGISTRY.register("disguised_cow_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.DISGUISED_COW, -7063040, -1, new Item.Properties()));
	public static final RegistryObject<Item> LARVA_SPAWN_EGG = REGISTRY.register("larva_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.LARVA, -13421569, -16777114, new Item.Properties()));
	public static final RegistryObject<Item> HATCHER_SPAWN_EGG = REGISTRY.register("hatcher_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.HATCHER, -16711936, -16776961, new Item.Properties()));
	public static final RegistryObject<Item> BLUE_ORB = REGISTRY.register("blue_orb", () -> new BlueOrbItem());
	public static final RegistryObject<Item> PULSE_AMMO = REGISTRY.register("pulse_ammo", () -> new PulseAmmoItem());
	public static final RegistryObject<Item> E_TROOPER_SPAWN_EGG = REGISTRY.register("e_trooper_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.E_TROOPER, -1, -1, new Item.Properties()));
	public static final RegistryObject<Item> CLONED_PHAYRECTOR_SPAWN_EGG = REGISTRY.register("cloned_phayrector_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.CLONED_PHAYRECTOR, -1, -1, new Item.Properties()));
	public static final RegistryObject<Item> PULSE_GUN = REGISTRY.register("pulse_gun", () -> new PulseGunItem());
	public static final RegistryObject<Item> ENSLAVED_PATROLLER_SPAWN_EGG = REGISTRY.register("enslaved_patroller_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.ENSLAVED_PATROLLER, -3407872, -1, new Item.Properties()));
	public static final RegistryObject<Item> E_SCOUT_SPAWN_EGG = REGISTRY.register("e_scout_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.E_SCOUT, -16776961, -256, new Item.Properties()));
	public static final RegistryObject<Item> DISGUISED_CHICKEN_SPAWN_EGG = REGISTRY.register("disguised_chicken_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.DISGUISED_CHICKEN, -1, -205, new Item.Properties()));
	public static final RegistryObject<Item> TRANSMITTER = REGISTRY.register("transmitter", () -> new TransmitterItem());
	public static final RegistryObject<Item> DISGUISED_SHEEP_SPAWN_EGG = REGISTRY.register("disguised_sheep_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.DISGUISED_SHEEP, -1, -26164, new Item.Properties()));
	public static final RegistryObject<Item> MEGAVERSAL_SHEEP_SPAWN_EGG = REGISTRY.register("megaversal_sheep_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.MEGAVERSAL_SHEEP, -1, -26164, new Item.Properties()));
	public static final RegistryObject<Item> MEGAVERSAL_CHICKEN_SPAWN_EGG = REGISTRY.register("megaversal_chicken_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.MEGAVERSAL_CHICKEN, -1, -205, new Item.Properties()));
	public static final RegistryObject<Item> DEVIST_VINES = block(TheDivineInterventionModBlocks.DEVIST_VINES);
	public static final RegistryObject<Item> ASSIMILATED_PIG_SPAWN_EGG = REGISTRY.register("assimilated_pig_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.ASSIMILATED_PIG, -26215, -16776961, new Item.Properties()));
	public static final RegistryObject<Item> GUNNER_SPAWN_EGG = REGISTRY.register("gunner_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.GUNNER, -16777216, -16711936, new Item.Properties()));
	public static final RegistryObject<Item> ACID_CHARGE = REGISTRY.register("acid_charge", () -> new AcidChargeItem());
	public static final RegistryObject<Item> ASSIMILATED_CHICKEN_SPAWN_EGG = REGISTRY.register("assimilated_chicken_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.ASSIMILATED_CHICKEN, -1, -16776961, new Item.Properties()));
	public static final RegistryObject<Item> ASSIMILATED_COW_SPAWN_EGG = REGISTRY.register("assimilated_cow_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.ASSIMILATED_COW, -6737152, -16776961, new Item.Properties()));
	public static final RegistryObject<Item> ASSIMILATED_SHEEP_SPAWN_EGG = REGISTRY.register("assimilated_sheep_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.ASSIMILATED_SHEEP, -1, -16776961, new Item.Properties()));
	public static final RegistryObject<Item> INVASIONINFO = REGISTRY.register("invasioninfo", () -> new INVASIONINFOItem());
	public static final RegistryObject<Item> CHECKER_ENTITY = REGISTRY.register("checker_entity", () -> new CheckerEntityItem());
	public static final RegistryObject<Item> ELECTRIC_CHARGE = REGISTRY.register("electric_charge", () -> new ElectricChargeItem());
	public static final RegistryObject<Item> SHOCK_TROOPER_SPAWN_EGG = REGISTRY.register("shock_trooper_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.SHOCK_TROOPER, -13750738, -1024, new Item.Properties()));
	public static final RegistryObject<Item> BUTCHER_SPAWN_EGG = REGISTRY.register("butcher_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.BUTCHER, -22038, -16776923, new Item.Properties()));
	public static final RegistryObject<Item> GRENADE = REGISTRY.register("grenade", () -> new GrenadeItem());
	public static final RegistryObject<Item> E_GRENADIER_SPAWN_EGG = REGISTRY.register("e_grenadier_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.E_GRENADIER, -16776961, -16738048, new Item.Properties()));
	public static final RegistryObject<Item> E_MEDIC_SPAWN_EGG = REGISTRY.register("e_medic_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.E_MEDIC, -1, -13369600, new Item.Properties()));
	public static final RegistryObject<Item> OVERMIND_SPAWN_EGG = REGISTRY.register("overmind_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.OVERMIND, -16776961, -16777165, new Item.Properties()));
	public static final RegistryObject<Item> MURUS_SPAWN_EGG = REGISTRY.register("murus_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.MURUS, -16776449, -11724032, new Item.Properties()));
	public static final RegistryObject<Item> CONVERTED_E_TROOPER_SPAWN_EGG = REGISTRY.register("converted_e_trooper_spawn_egg",
			() -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.CONVERTED_E_TROOPER, -6750208, -16777012, new Item.Properties()));
	public static final RegistryObject<Item> CLONED_SEARER_SPAWN_EGG = REGISTRY.register("cloned_searer_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.CLONED_SEARER, -1, -16777165, new Item.Properties()));
	public static final RegistryObject<Item> WOOLHAVEN_SPAWN_EGG = REGISTRY.register("woolhaven_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.WOOLHAVEN, -1, -17421, new Item.Properties()));
	public static final RegistryObject<Item> BOMBER_SPAWN_EGG = REGISTRY.register("bomber_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.BOMBER, -10657630, -16776449, new Item.Properties()));
	public static final RegistryObject<Item> BIOBOMB_SPAWN_EGG = REGISTRY.register("biobomb_spawn_egg", () -> new ForgeSpawnEggItem(TheDivineInterventionModEntities.BIOBOMB, -16777216, -16777216, new Item.Properties()));

	// Start of user code block custom items
	// End of user code block custom items
	private static RegistryObject<Item> block(RegistryObject<Block> block) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties()));
	}
}
