
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thedivineintervention.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import net.mcreator.thedivineintervention.TheDivineInterventionMod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class TheDivineInterventionModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TheDivineInterventionMod.MODID);
	public static final RegistryObject<CreativeModeTab> THE_DIVINE_INTERVENTION = REGISTRY.register("the_divine_intervention", () -> CreativeModeTab.builder().title(Component.translatable("item_group.the_divine_intervention.the_divine_intervention"))
			.icon(() -> new ItemStack(TheDivineInterventionModItems.OTHERWORDLY_EYE.get())).displayItems((parameters, tabData) -> {
				tabData.accept(TheDivineInterventionModItems.MEGAVERSAL_PIG_SPAWN_EGG.get());
				tabData.accept(TheDivineInterventionModItems.OTHERWORDLY_EYE.get());
				tabData.accept(TheDivineInterventionModBlocks.AFFLICTED_DIRT.get().asItem());
				tabData.accept(TheDivineInterventionModItems.CULTIST_SPAWN_EGG.get());
				tabData.accept(TheDivineInterventionModBlocks.AFFLICTED_STONE.get().asItem());
				tabData.accept(TheDivineInterventionModItems.AMMONITE.get());
				tabData.accept(TheDivineInterventionModBlocks.AMMONITE_ORE.get().asItem());
				tabData.accept(TheDivineInterventionModItems.TITANIUM_INGOT.get());
				tabData.accept(TheDivineInterventionModBlocks.FORGETMENOT.get().asItem());
				tabData.accept(TheDivineInterventionModBlocks.TITANIUM_ORE.get().asItem());
				tabData.accept(TheDivineInterventionModBlocks.FLESH_BLOCK.get().asItem());
				tabData.accept(TheDivineInterventionModBlocks.TICKING_AFFLICTED_DIRT.get().asItem());
				tabData.accept(TheDivineInterventionModBlocks.TICKING_AFF_STONE.get().asItem());
				tabData.accept(TheDivineInterventionModBlocks.TICKING_FLESH_BLOCK.get().asItem());
				tabData.accept(TheDivineInterventionModBlocks.DEVIST_SAND.get().asItem());
				tabData.accept(TheDivineInterventionModBlocks.TICKING_DEVIST_SAND.get().asItem());
				tabData.accept(TheDivineInterventionModItems.PHASE_CONFIG.get());
				tabData.accept(TheDivineInterventionModItems.MEGAVERSAL_COW_SPAWN_EGG.get());
				tabData.accept(TheDivineInterventionModItems.DISGUISED_COW_SPAWN_EGG.get());
				tabData.accept(TheDivineInterventionModItems.LARVA_SPAWN_EGG.get());
				tabData.accept(TheDivineInterventionModItems.BLUE_ORB.get());
				tabData.accept(TheDivineInterventionModItems.PULSE_AMMO.get());
				tabData.accept(TheDivineInterventionModItems.CLONED_PHAYRECTOR_SPAWN_EGG.get());
				tabData.accept(TheDivineInterventionModItems.PULSE_GUN.get());
				tabData.accept(TheDivineInterventionModItems.ENSLAVED_PATROLLER_SPAWN_EGG.get());
				tabData.accept(TheDivineInterventionModItems.E_SCOUT_SPAWN_EGG.get());
				tabData.accept(TheDivineInterventionModItems.TRANSMITTER.get());
				tabData.accept(TheDivineInterventionModBlocks.DEVIST_VINES.get().asItem());
				tabData.accept(TheDivineInterventionModItems.ASSIMILATED_PIG_SPAWN_EGG.get());
				tabData.accept(TheDivineInterventionModItems.GUNNER_SPAWN_EGG.get());
				tabData.accept(TheDivineInterventionModItems.ACID_CHARGE.get());
				tabData.accept(TheDivineInterventionModItems.ASSIMILATED_CHICKEN_SPAWN_EGG.get());
				tabData.accept(TheDivineInterventionModItems.ASSIMILATED_COW_SPAWN_EGG.get());
				tabData.accept(TheDivineInterventionModItems.INVASIONINFO.get());
				tabData.accept(TheDivineInterventionModItems.CHECKER_ENTITY.get());
				tabData.accept(TheDivineInterventionModItems.ELECTRIC_CHARGE.get());
				tabData.accept(TheDivineInterventionModItems.SHOCK_TROOPER_SPAWN_EGG.get());
				tabData.accept(TheDivineInterventionModItems.BUTCHER_SPAWN_EGG.get());
				tabData.accept(TheDivineInterventionModItems.GRENADE.get());
				tabData.accept(TheDivineInterventionModItems.E_MEDIC_SPAWN_EGG.get());
				tabData.accept(TheDivineInterventionModItems.OVERMIND_SPAWN_EGG.get());
				tabData.accept(TheDivineInterventionModItems.MURUS_SPAWN_EGG.get());
				tabData.accept(TheDivineInterventionModItems.CLONED_SEARER_SPAWN_EGG.get());
				tabData.accept(TheDivineInterventionModItems.WOOLHAVEN_SPAWN_EGG.get());
			}).build());
	public static final RegistryObject<CreativeModeTab> DI_EXTRAS = REGISTRY.register("di_extras",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.the_divine_intervention.di_extras")).icon(() -> new ItemStack(TheDivineInterventionModItems.CHECKER_ENTITY.get())).displayItems((parameters, tabData) -> {
				tabData.accept(TheDivineInterventionModItems.CONVERTED_E_TROOPER_SPAWN_EGG.get());
			}).withTabsBefore(THE_DIVINE_INTERVENTION.getId()).build());

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
			tabData.accept(TheDivineInterventionModItems.DISGUISED_PIG_SPAWN_EGG.get());
			tabData.accept(TheDivineInterventionModItems.CLONED_SACCULITE_SPAWN_EGG.get());
			tabData.accept(TheDivineInterventionModItems.DEVIST_ZOMBIE_SPAWN_EGG.get());
			tabData.accept(TheDivineInterventionModItems.SUMMONER_SPAWN_EGG.get());
			tabData.accept(TheDivineInterventionModItems.BRUTE_SPAWN_EGG.get());
			tabData.accept(TheDivineInterventionModItems.HATCHER_SPAWN_EGG.get());
			tabData.accept(TheDivineInterventionModItems.E_TROOPER_SPAWN_EGG.get());
			tabData.accept(TheDivineInterventionModItems.CLONED_PHAYRECTOR_SPAWN_EGG.get());
			tabData.accept(TheDivineInterventionModItems.E_SCOUT_SPAWN_EGG.get());
			tabData.accept(TheDivineInterventionModItems.DISGUISED_CHICKEN_SPAWN_EGG.get());
			tabData.accept(TheDivineInterventionModItems.DISGUISED_SHEEP_SPAWN_EGG.get());
			tabData.accept(TheDivineInterventionModItems.MEGAVERSAL_SHEEP_SPAWN_EGG.get());
			tabData.accept(TheDivineInterventionModItems.MEGAVERSAL_CHICKEN_SPAWN_EGG.get());
			tabData.accept(TheDivineInterventionModItems.ASSIMILATED_CHICKEN_SPAWN_EGG.get());
			tabData.accept(TheDivineInterventionModItems.ASSIMILATED_SHEEP_SPAWN_EGG.get());
			tabData.accept(TheDivineInterventionModItems.E_GRENADIER_SPAWN_EGG.get());
			tabData.accept(TheDivineInterventionModItems.OVERMIND_SPAWN_EGG.get());
			tabData.accept(TheDivineInterventionModItems.BOMBER_SPAWN_EGG.get());
			tabData.accept(TheDivineInterventionModItems.BIOBOMB_SPAWN_EGG.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
			tabData.accept(TheDivineInterventionModItems.AMMONITAN_PICKAXE.get());
			tabData.accept(TheDivineInterventionModItems.AMMONITAN_AXE.get());
			tabData.accept(TheDivineInterventionModItems.AMMONITAN_SHOVEL.get());
			tabData.accept(TheDivineInterventionModItems.AMMONITAN_HOE.get());
			tabData.accept(TheDivineInterventionModItems.MEGATITANIUM_PICKAXE.get());
			tabData.accept(TheDivineInterventionModItems.MEGATITANIUM_AXE.get());
			tabData.accept(TheDivineInterventionModItems.MEGATITANIUM_SHOVEL.get());
			tabData.accept(TheDivineInterventionModItems.MEGATITANIUM_HOE.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.COMBAT) {
			tabData.accept(TheDivineInterventionModItems.AMMONITAN_SWORD.get());
			tabData.accept(TheDivineInterventionModItems.AMMONITAN_ARMOR_HELMET.get());
			tabData.accept(TheDivineInterventionModItems.AMMONITAN_ARMOR_CHESTPLATE.get());
			tabData.accept(TheDivineInterventionModItems.AMMONITAN_ARMOR_LEGGINGS.get());
			tabData.accept(TheDivineInterventionModItems.AMMONITAN_ARMOR_BOOTS.get());
			tabData.accept(TheDivineInterventionModItems.MEGATITANIUM_SWORD.get());
			tabData.accept(TheDivineInterventionModItems.MEGATITANIUM_ARMOR_HELMET.get());
			tabData.accept(TheDivineInterventionModItems.MEGATITANIUM_ARMOR_CHESTPLATE.get());
			tabData.accept(TheDivineInterventionModItems.MEGATITANIUM_ARMOR_LEGGINGS.get());
			tabData.accept(TheDivineInterventionModItems.MEGATITANIUM_ARMOR_BOOTS.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
			tabData.accept(TheDivineInterventionModBlocks.AFFLICTED_WOOD.get().asItem());
			tabData.accept(TheDivineInterventionModBlocks.AFFLICTED_LOG.get().asItem());
			tabData.accept(TheDivineInterventionModBlocks.AFFLICTED_PLANKS.get().asItem());
			tabData.accept(TheDivineInterventionModBlocks.AFFLICTED_STAIRS.get().asItem());
			tabData.accept(TheDivineInterventionModBlocks.AFFLICTED_SLAB.get().asItem());
			tabData.accept(TheDivineInterventionModBlocks.AFFLICTED_FENCE.get().asItem());
			tabData.accept(TheDivineInterventionModBlocks.AFFLICTED_FENCE_GATE.get().asItem());
			tabData.accept(TheDivineInterventionModBlocks.AFFLICTED_PRESSURE_PLATE.get().asItem());
			tabData.accept(TheDivineInterventionModBlocks.AFFLICTED_BUTTON.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
			tabData.accept(TheDivineInterventionModBlocks.AFFLICTED_LEAVES.get().asItem());
		}
	}
}
