
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thedivineintervention.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.mcreator.thedivineintervention.client.model.Modelskeletoncultist;
import net.mcreator.thedivineintervention.client.model.Modelpighidden;
import net.mcreator.thedivineintervention.client.model.Modelpigcorpse;
import net.mcreator.thedivineintervention.client.model.Modelphayrector;
import net.mcreator.thedivineintervention.client.model.Modelovermind;
import net.mcreator.thedivineintervention.client.model.Modellarva;
import net.mcreator.thedivineintervention.client.model.Modelfakepig;
import net.mcreator.thedivineintervention.client.model.Modelevilenderman;
import net.mcreator.thedivineintervention.client.model.Modelevilcreeper;
import net.mcreator.thedivineintervention.client.model.Modelenslavedpatroller;
import net.mcreator.thedivineintervention.client.model.Modeldevistzombie;
import net.mcreator.thedivineintervention.client.model.Modelcultist;
import net.mcreator.thedivineintervention.client.model.Modelcowstalker;
import net.mcreator.thedivineintervention.client.model.Modelchicken;
import net.mcreator.thedivineintervention.client.model.Modelbruteskeleton;
import net.mcreator.thedivineintervention.client.model.Modelbiobomb;
import net.mcreator.thedivineintervention.client.model.ModelSkinwalkerSheep;
import net.mcreator.thedivineintervention.client.model.ModelSkinwalkerChick;
import net.mcreator.thedivineintervention.client.model.ModelMOABSquid;
import net.mcreator.thedivineintervention.client.model.ModelFakeSheep;
import net.mcreator.thedivineintervention.client.model.ModelAssimSheep;
import net.mcreator.thedivineintervention.client.model.ModelAssimCow;
import net.mcreator.thedivineintervention.client.model.ModelAsen_Sacculite_Animated;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = {Dist.CLIENT})
public class TheDivineInterventionModModels {
	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(Modelbruteskeleton.LAYER_LOCATION, Modelbruteskeleton::createBodyLayer);
		event.registerLayerDefinition(Modelevilenderman.LAYER_LOCATION, Modelevilenderman::createBodyLayer);
		event.registerLayerDefinition(ModelFakeSheep.LAYER_LOCATION, ModelFakeSheep::createBodyLayer);
		event.registerLayerDefinition(Modelcowstalker.LAYER_LOCATION, Modelcowstalker::createBodyLayer);
		event.registerLayerDefinition(Modelenslavedpatroller.LAYER_LOCATION, Modelenslavedpatroller::createBodyLayer);
		event.registerLayerDefinition(ModelAssimCow.LAYER_LOCATION, ModelAssimCow::createBodyLayer);
		event.registerLayerDefinition(ModelSkinwalkerSheep.LAYER_LOCATION, ModelSkinwalkerSheep::createBodyLayer);
		event.registerLayerDefinition(Modelskeletoncultist.LAYER_LOCATION, Modelskeletoncultist::createBodyLayer);
		event.registerLayerDefinition(ModelAssimSheep.LAYER_LOCATION, ModelAssimSheep::createBodyLayer);
		event.registerLayerDefinition(Modelcultist.LAYER_LOCATION, Modelcultist::createBodyLayer);
		event.registerLayerDefinition(Modelbiobomb.LAYER_LOCATION, Modelbiobomb::createBodyLayer);
		event.registerLayerDefinition(Modellarva.LAYER_LOCATION, Modellarva::createBodyLayer);
		event.registerLayerDefinition(Modelovermind.LAYER_LOCATION, Modelovermind::createBodyLayer);
		event.registerLayerDefinition(Modelfakepig.LAYER_LOCATION, Modelfakepig::createBodyLayer);
		event.registerLayerDefinition(Modelphayrector.LAYER_LOCATION, Modelphayrector::createBodyLayer);
		event.registerLayerDefinition(Modelchicken.LAYER_LOCATION, Modelchicken::createBodyLayer);
		event.registerLayerDefinition(Modeldevistzombie.LAYER_LOCATION, Modeldevistzombie::createBodyLayer);
		event.registerLayerDefinition(ModelMOABSquid.LAYER_LOCATION, ModelMOABSquid::createBodyLayer);
		event.registerLayerDefinition(Modelpigcorpse.LAYER_LOCATION, Modelpigcorpse::createBodyLayer);
		event.registerLayerDefinition(ModelSkinwalkerChick.LAYER_LOCATION, ModelSkinwalkerChick::createBodyLayer);
		event.registerLayerDefinition(ModelAsen_Sacculite_Animated.LAYER_LOCATION, ModelAsen_Sacculite_Animated::createBodyLayer);
		event.registerLayerDefinition(Modelevilcreeper.LAYER_LOCATION, Modelevilcreeper::createBodyLayer);
		event.registerLayerDefinition(Modelpighidden.LAYER_LOCATION, Modelpighidden::createBodyLayer);
	}
}
