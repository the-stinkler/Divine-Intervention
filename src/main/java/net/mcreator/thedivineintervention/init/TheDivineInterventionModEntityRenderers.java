
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thedivineintervention.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.client.renderer.entity.ThrownItemRenderer;

import net.mcreator.thedivineintervention.client.renderer.WoolhavenRenderer;
import net.mcreator.thedivineintervention.client.renderer.SummonerRenderer;
import net.mcreator.thedivineintervention.client.renderer.ShockTrooperRenderer;
import net.mcreator.thedivineintervention.client.renderer.OvermindRenderer;
import net.mcreator.thedivineintervention.client.renderer.MurusRenderer;
import net.mcreator.thedivineintervention.client.renderer.MegaversalSheepRenderer;
import net.mcreator.thedivineintervention.client.renderer.MegaversalPigRenderer;
import net.mcreator.thedivineintervention.client.renderer.MegaversalCowRenderer;
import net.mcreator.thedivineintervention.client.renderer.MegaversalChickenRenderer;
import net.mcreator.thedivineintervention.client.renderer.LarvaRenderer;
import net.mcreator.thedivineintervention.client.renderer.HatcherRenderer;
import net.mcreator.thedivineintervention.client.renderer.GunnerRenderer;
import net.mcreator.thedivineintervention.client.renderer.FlyingSacculiteRenderer;
import net.mcreator.thedivineintervention.client.renderer.EnslavedPatrollerRenderer;
import net.mcreator.thedivineintervention.client.renderer.ETrooperRenderer;
import net.mcreator.thedivineintervention.client.renderer.EScoutRenderer;
import net.mcreator.thedivineintervention.client.renderer.EMedicRenderer;
import net.mcreator.thedivineintervention.client.renderer.EGrenadierRenderer;
import net.mcreator.thedivineintervention.client.renderer.DisguisedSheepRenderer;
import net.mcreator.thedivineintervention.client.renderer.DisguisedPigRenderer;
import net.mcreator.thedivineintervention.client.renderer.DisguisedCowRenderer;
import net.mcreator.thedivineintervention.client.renderer.DisguisedChickenRenderer;
import net.mcreator.thedivineintervention.client.renderer.DevistZombieRenderer;
import net.mcreator.thedivineintervention.client.renderer.CultistRenderer;
import net.mcreator.thedivineintervention.client.renderer.ConvertedETrooperRenderer;
import net.mcreator.thedivineintervention.client.renderer.ClonedSearerRenderer;
import net.mcreator.thedivineintervention.client.renderer.ClonedSacculiteRenderer;
import net.mcreator.thedivineintervention.client.renderer.ClonedPhayrectorRenderer;
import net.mcreator.thedivineintervention.client.renderer.ButcherRenderer;
import net.mcreator.thedivineintervention.client.renderer.BruteRenderer;
import net.mcreator.thedivineintervention.client.renderer.BomberRenderer;
import net.mcreator.thedivineintervention.client.renderer.BiobombRenderer;
import net.mcreator.thedivineintervention.client.renderer.AssimilatedSheepRenderer;
import net.mcreator.thedivineintervention.client.renderer.AssimilatedPigRenderer;
import net.mcreator.thedivineintervention.client.renderer.AssimilatedCowRenderer;
import net.mcreator.thedivineintervention.client.renderer.AssimilatedChickenRenderer;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class TheDivineInterventionModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(TheDivineInterventionModEntities.MEGAVERSAL_PIG.get(), MegaversalPigRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.CULTIST.get(), CultistRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.DISGUISED_PIG.get(), DisguisedPigRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.CLONED_SACCULITE.get(), ClonedSacculiteRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.FLYING_SACCULITE.get(), FlyingSacculiteRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.DEVIST_ZOMBIE.get(), DevistZombieRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.SUMMONER.get(), SummonerRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.BRUTE.get(), BruteRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.MEGAVERSAL_COW.get(), MegaversalCowRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.DISGUISED_COW.get(), DisguisedCowRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.LARVA.get(), LarvaRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.HATCHER.get(), HatcherRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.ORB_PROJECTILE.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.PULSE_AMMO_PROJECTILE.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.E_TROOPER.get(), ETrooperRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.CLONED_PHAYRECTOR.get(), ClonedPhayrectorRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.ENSLAVED_PATROLLER.get(), EnslavedPatrollerRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.E_SCOUT.get(), EScoutRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.EGG_PROJECTILE.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.DISGUISED_CHICKEN.get(), DisguisedChickenRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.DISGUISED_SHEEP.get(), DisguisedSheepRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.MEGAVERSAL_SHEEP.get(), MegaversalSheepRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.MEGAVERSAL_CHICKEN.get(), MegaversalChickenRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.ASSIMILATED_PIG.get(), AssimilatedPigRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.GUNNER.get(), GunnerRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.ACID_PROJECTILE.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.ASSIMILATED_CHICKEN.get(), AssimilatedChickenRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.ASSIMILATED_COW.get(), AssimilatedCowRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.ASSIMILATED_SHEEP.get(), AssimilatedSheepRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.ELECTRIC_PROJECTILE.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.SHOCK_TROOPER.get(), ShockTrooperRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.BUTCHER.get(), ButcherRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.GRENADE_PROJECTILE.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.E_GRENADIER.get(), EGrenadierRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.E_MEDIC.get(), EMedicRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.OVERMIND.get(), OvermindRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.MURUS.get(), MurusRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.CONVERTED_E_TROOPER.get(), ConvertedETrooperRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.CLONED_SEARER.get(), ClonedSearerRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.WOOLHAVEN.get(), WoolhavenRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.BOMBER.get(), BomberRenderer::new);
		event.registerEntityRenderer(TheDivineInterventionModEntities.BIOBOMB.get(), BiobombRenderer::new);
	}
}
