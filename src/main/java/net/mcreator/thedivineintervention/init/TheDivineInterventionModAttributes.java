
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thedivineintervention.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.EntityAttributeModificationEvent;

import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraft.world.entity.ai.attributes.DefaultAttributes;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntityType;

import net.mcreator.thedivineintervention.TheDivineInterventionMod;

import java.util.stream.Collectors;
import java.util.List;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class TheDivineInterventionModAttributes {
	public static final DeferredRegister<Attribute> REGISTRY = DeferredRegister.create(ForgeRegistries.ATTRIBUTES, TheDivineInterventionMod.MODID);
	public static final RegistryObject<Attribute> MEGAVERSAL = REGISTRY.register("megaversal", () -> new RangedAttribute("attribute.the_divine_intervention.megaversal", 0, 0, 1).setSyncable(true));
	public static final RegistryObject<Attribute> ETERNAL_EYE = REGISTRY.register("eternal_eye", () -> new RangedAttribute("attribute.the_divine_intervention.eternal_eye", 0, 0, 1).setSyncable(true));

	@SubscribeEvent
	public static void addAttributes(EntityAttributeModificationEvent event) {
		List.of(TheDivineInterventionModEntities.ACID_PROJECTILE.get(), TheDivineInterventionModEntities.ASSIMILATED_CHICKEN.get(), TheDivineInterventionModEntities.ASSIMILATED_COW.get(), TheDivineInterventionModEntities.ASSIMILATED_PIG.get(),
				TheDivineInterventionModEntities.ASSIMILATED_SHEEP.get(), TheDivineInterventionModEntities.BIOBOMB.get(), TheDivineInterventionModEntities.BOMBER.get(), TheDivineInterventionModEntities.BRUTE.get(),
				TheDivineInterventionModEntities.BUTCHER.get(), TheDivineInterventionModEntities.CLONED_PHAYRECTOR.get(), TheDivineInterventionModEntities.CLONED_SACCULITE.get(), TheDivineInterventionModEntities.CLONED_SEARER.get(),
				TheDivineInterventionModEntities.CONVERTED_E_TROOPER.get(), TheDivineInterventionModEntities.DEVIST_ZOMBIE.get(), TheDivineInterventionModEntities.DISGUISED_CHICKEN.get(), TheDivineInterventionModEntities.DISGUISED_COW.get(),
				TheDivineInterventionModEntities.DISGUISED_PIG.get(), TheDivineInterventionModEntities.DISGUISED_SHEEP.get(), TheDivineInterventionModEntities.E_GRENADIER.get(), TheDivineInterventionModEntities.E_MEDIC.get(),
				TheDivineInterventionModEntities.E_SCOUT.get(), TheDivineInterventionModEntities.E_TROOPER.get(), TheDivineInterventionModEntities.EGG_PROJECTILE.get(), TheDivineInterventionModEntities.ELECTRIC_PROJECTILE.get(),
				TheDivineInterventionModEntities.ENSLAVED_PATROLLER.get(), TheDivineInterventionModEntities.FLYING_SACCULITE.get(), TheDivineInterventionModEntities.GRENADE_PROJECTILE.get(), TheDivineInterventionModEntities.GUNNER.get(),
				TheDivineInterventionModEntities.HATCHER.get(), TheDivineInterventionModEntities.LARVA.get(), TheDivineInterventionModEntities.MEGAVERSAL_CHICKEN.get(), TheDivineInterventionModEntities.MEGAVERSAL_COW.get(),
				TheDivineInterventionModEntities.MEGAVERSAL_PIG.get(), TheDivineInterventionModEntities.MEGAVERSAL_SHEEP.get(), TheDivineInterventionModEntities.MURUS.get(), TheDivineInterventionModEntities.ORB_PROJECTILE.get(),
				TheDivineInterventionModEntities.OVERMIND.get(), TheDivineInterventionModEntities.PULSE_AMMO_PROJECTILE.get(), TheDivineInterventionModEntities.SHOCK_TROOPER.get(), TheDivineInterventionModEntities.SUMMONER.get(),
				TheDivineInterventionModEntities.WOOLHAVEN.get()).stream().filter(DefaultAttributes::hasSupplier).map(entityType -> (EntityType<? extends LivingEntity>) entityType).collect(Collectors.toList())
				.forEach(entity -> event.add(entity, MEGAVERSAL.get()));
		List.of(TheDivineInterventionModEntities.CULTIST.get()).stream().filter(DefaultAttributes::hasSupplier).map(entityType -> (EntityType<? extends LivingEntity>) entityType).collect(Collectors.toList())
				.forEach(entity -> event.add(entity, ETERNAL_EYE.get()));
	}
}
