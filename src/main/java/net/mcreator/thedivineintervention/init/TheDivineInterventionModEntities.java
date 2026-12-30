
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thedivineintervention.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;

import net.mcreator.thedivineintervention.entity.WoolhavenEntity;
import net.mcreator.thedivineintervention.entity.SummonerEntity;
import net.mcreator.thedivineintervention.entity.ShockTrooperEntity;
import net.mcreator.thedivineintervention.entity.PulseAmmoProjectileEntity;
import net.mcreator.thedivineintervention.entity.OvermindEntity;
import net.mcreator.thedivineintervention.entity.OrbProjectileEntity;
import net.mcreator.thedivineintervention.entity.MurusEntity;
import net.mcreator.thedivineintervention.entity.MegaversalSheepEntity;
import net.mcreator.thedivineintervention.entity.MegaversalPigEntity;
import net.mcreator.thedivineintervention.entity.MegaversalCowEntity;
import net.mcreator.thedivineintervention.entity.MegaversalChickenEntity;
import net.mcreator.thedivineintervention.entity.LarvaEntity;
import net.mcreator.thedivineintervention.entity.HatcherEntity;
import net.mcreator.thedivineintervention.entity.GunnerEntity;
import net.mcreator.thedivineintervention.entity.GrenadeProjectileEntity;
import net.mcreator.thedivineintervention.entity.FlyingSacculiteEntity;
import net.mcreator.thedivineintervention.entity.EnslavedPatrollerEntity;
import net.mcreator.thedivineintervention.entity.ElectricProjectileEntity;
import net.mcreator.thedivineintervention.entity.EggProjectileEntity;
import net.mcreator.thedivineintervention.entity.ETrooperEntity;
import net.mcreator.thedivineintervention.entity.EScoutEntity;
import net.mcreator.thedivineintervention.entity.EMedicEntity;
import net.mcreator.thedivineintervention.entity.EGrenadierEntity;
import net.mcreator.thedivineintervention.entity.DisguisedSheepEntity;
import net.mcreator.thedivineintervention.entity.DisguisedPigEntity;
import net.mcreator.thedivineintervention.entity.DisguisedCowEntity;
import net.mcreator.thedivineintervention.entity.DisguisedChickenEntity;
import net.mcreator.thedivineintervention.entity.DevistZombieEntity;
import net.mcreator.thedivineintervention.entity.CultistEntity;
import net.mcreator.thedivineintervention.entity.ConvertedETrooperEntity;
import net.mcreator.thedivineintervention.entity.ClonedSearerEntity;
import net.mcreator.thedivineintervention.entity.ClonedSacculiteEntity;
import net.mcreator.thedivineintervention.entity.ClonedPhayrectorEntity;
import net.mcreator.thedivineintervention.entity.ButcherEntity;
import net.mcreator.thedivineintervention.entity.BruteEntity;
import net.mcreator.thedivineintervention.entity.BomberEntity;
import net.mcreator.thedivineintervention.entity.BiobombEntity;
import net.mcreator.thedivineintervention.entity.AssimilatedSheepEntity;
import net.mcreator.thedivineintervention.entity.AssimilatedPigEntity;
import net.mcreator.thedivineintervention.entity.AssimilatedCowEntity;
import net.mcreator.thedivineintervention.entity.AssimilatedChickenEntity;
import net.mcreator.thedivineintervention.entity.AcidProjectileEntity;
import net.mcreator.thedivineintervention.TheDivineInterventionMod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class TheDivineInterventionModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, TheDivineInterventionMod.MODID);
	public static final RegistryObject<EntityType<MegaversalPigEntity>> MEGAVERSAL_PIG = register("megaversal_pig",
			EntityType.Builder.<MegaversalPigEntity>of(MegaversalPigEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MegaversalPigEntity::new)

					.sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<CultistEntity>> CULTIST = register("cultist",
			EntityType.Builder.<CultistEntity>of(CultistEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CultistEntity::new)

					.sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<DisguisedPigEntity>> DISGUISED_PIG = register("disguised_pig",
			EntityType.Builder.<DisguisedPigEntity>of(DisguisedPigEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(DisguisedPigEntity::new)

					.sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<ClonedSacculiteEntity>> CLONED_SACCULITE = register("cloned_sacculite", EntityType.Builder.<ClonedSacculiteEntity>of(ClonedSacculiteEntity::new, MobCategory.MONSTER)
			.setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ClonedSacculiteEntity::new).fireImmune().sized(0.6f, 0.7f));
	public static final RegistryObject<EntityType<FlyingSacculiteEntity>> FLYING_SACCULITE = register("flying_sacculite", EntityType.Builder.<FlyingSacculiteEntity>of(FlyingSacculiteEntity::new, MobCategory.MONSTER)
			.setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(FlyingSacculiteEntity::new).fireImmune().sized(0.6f, 0.7f));
	public static final RegistryObject<EntityType<DevistZombieEntity>> DEVIST_ZOMBIE = register("devist_zombie", EntityType.Builder.<DevistZombieEntity>of(DevistZombieEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
			.setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(DevistZombieEntity::new).fireImmune().sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<SummonerEntity>> SUMMONER = register("summoner",
			EntityType.Builder.<SummonerEntity>of(SummonerEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(SummonerEntity::new).fireImmune().sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<BruteEntity>> BRUTE = register("brute",
			EntityType.Builder.<BruteEntity>of(BruteEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(BruteEntity::new)

					.sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<MegaversalCowEntity>> MEGAVERSAL_COW = register("megaversal_cow", EntityType.Builder.<MegaversalCowEntity>of(MegaversalCowEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
			.setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MegaversalCowEntity::new).fireImmune().sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<DisguisedCowEntity>> DISGUISED_COW = register("disguised_cow",
			EntityType.Builder.<DisguisedCowEntity>of(DisguisedCowEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(DisguisedCowEntity::new)

					.sized(0.9f, 1.4f));
	public static final RegistryObject<EntityType<LarvaEntity>> LARVA = register("larva",
			EntityType.Builder.<LarvaEntity>of(LarvaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(LarvaEntity::new).fireImmune().sized(0.6f, 0.7f));
	public static final RegistryObject<EntityType<HatcherEntity>> HATCHER = register("hatcher",
			EntityType.Builder.<HatcherEntity>of(HatcherEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(HatcherEntity::new)

					.sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<OrbProjectileEntity>> ORB_PROJECTILE = register("orb_projectile",
			EntityType.Builder.<OrbProjectileEntity>of(OrbProjectileEntity::new, MobCategory.MISC).setCustomClientFactory(OrbProjectileEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<PulseAmmoProjectileEntity>> PULSE_AMMO_PROJECTILE = register("pulse_ammo_projectile", EntityType.Builder.<PulseAmmoProjectileEntity>of(PulseAmmoProjectileEntity::new, MobCategory.MISC)
			.setCustomClientFactory(PulseAmmoProjectileEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<ETrooperEntity>> E_TROOPER = register("e_trooper",
			EntityType.Builder.<ETrooperEntity>of(ETrooperEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ETrooperEntity::new).fireImmune().sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<ClonedPhayrectorEntity>> CLONED_PHAYRECTOR = register("cloned_phayrector", EntityType.Builder.<ClonedPhayrectorEntity>of(ClonedPhayrectorEntity::new, MobCategory.MONSTER)
			.setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ClonedPhayrectorEntity::new).fireImmune().sized(0.6f, 0.6f));
	public static final RegistryObject<EntityType<EnslavedPatrollerEntity>> ENSLAVED_PATROLLER = register("enslaved_patroller",
			EntityType.Builder.<EnslavedPatrollerEntity>of(EnslavedPatrollerEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EnslavedPatrollerEntity::new)

					.sized(0.6f, 3f));
	public static final RegistryObject<EntityType<EScoutEntity>> E_SCOUT = register("e_scout",
			EntityType.Builder.<EScoutEntity>of(EScoutEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EScoutEntity::new).fireImmune().sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<EggProjectileEntity>> EGG_PROJECTILE = register("egg_projectile",
			EntityType.Builder.<EggProjectileEntity>of(EggProjectileEntity::new, MobCategory.MISC).setCustomClientFactory(EggProjectileEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<DisguisedChickenEntity>> DISGUISED_CHICKEN = register("disguised_chicken",
			EntityType.Builder.<DisguisedChickenEntity>of(DisguisedChickenEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(DisguisedChickenEntity::new)

					.sized(0.4f, 0.7f));
	public static final RegistryObject<EntityType<DisguisedSheepEntity>> DISGUISED_SHEEP = register("disguised_sheep",
			EntityType.Builder.<DisguisedSheepEntity>of(DisguisedSheepEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(DisguisedSheepEntity::new)

					.sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<MegaversalSheepEntity>> MEGAVERSAL_SHEEP = register("megaversal_sheep", EntityType.Builder.<MegaversalSheepEntity>of(MegaversalSheepEntity::new, MobCategory.MONSTER)
			.setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MegaversalSheepEntity::new).fireImmune().sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<MegaversalChickenEntity>> MEGAVERSAL_CHICKEN = register("megaversal_chicken",
			EntityType.Builder.<MegaversalChickenEntity>of(MegaversalChickenEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MegaversalChickenEntity::new)

					.sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<AssimilatedPigEntity>> ASSIMILATED_PIG = register("assimilated_pig", EntityType.Builder.<AssimilatedPigEntity>of(AssimilatedPigEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
			.setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(AssimilatedPigEntity::new).fireImmune().sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<GunnerEntity>> GUNNER = register("gunner",
			EntityType.Builder.<GunnerEntity>of(GunnerEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(GunnerEntity::new).fireImmune().sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<AcidProjectileEntity>> ACID_PROJECTILE = register("acid_projectile",
			EntityType.Builder.<AcidProjectileEntity>of(AcidProjectileEntity::new, MobCategory.MISC).setCustomClientFactory(AcidProjectileEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<AssimilatedChickenEntity>> ASSIMILATED_CHICKEN = register("assimilated_chicken",
			EntityType.Builder.<AssimilatedChickenEntity>of(AssimilatedChickenEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(AssimilatedChickenEntity::new)

					.sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<AssimilatedCowEntity>> ASSIMILATED_COW = register("assimilated_cow", EntityType.Builder.<AssimilatedCowEntity>of(AssimilatedCowEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
			.setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(AssimilatedCowEntity::new).fireImmune().sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<AssimilatedSheepEntity>> ASSIMILATED_SHEEP = register("assimilated_sheep", EntityType.Builder.<AssimilatedSheepEntity>of(AssimilatedSheepEntity::new, MobCategory.MONSTER)
			.setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(AssimilatedSheepEntity::new).fireImmune().sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<ElectricProjectileEntity>> ELECTRIC_PROJECTILE = register("electric_projectile", EntityType.Builder.<ElectricProjectileEntity>of(ElectricProjectileEntity::new, MobCategory.MISC)
			.setCustomClientFactory(ElectricProjectileEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<ShockTrooperEntity>> SHOCK_TROOPER = register("shock_trooper", EntityType.Builder.<ShockTrooperEntity>of(ShockTrooperEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
			.setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ShockTrooperEntity::new).fireImmune().sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<ButcherEntity>> BUTCHER = register("butcher",
			EntityType.Builder.<ButcherEntity>of(ButcherEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ButcherEntity::new).fireImmune().sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<GrenadeProjectileEntity>> GRENADE_PROJECTILE = register("grenade_projectile", EntityType.Builder.<GrenadeProjectileEntity>of(GrenadeProjectileEntity::new, MobCategory.MISC)
			.setCustomClientFactory(GrenadeProjectileEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<EGrenadierEntity>> E_GRENADIER = register("e_grenadier", EntityType.Builder.<EGrenadierEntity>of(EGrenadierEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64)
			.setUpdateInterval(3).setCustomClientFactory(EGrenadierEntity::new).fireImmune().sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<EMedicEntity>> E_MEDIC = register("e_medic",
			EntityType.Builder.<EMedicEntity>of(EMedicEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EMedicEntity::new).fireImmune().sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<OvermindEntity>> OVERMIND = register("overmind",
			EntityType.Builder.<OvermindEntity>of(OvermindEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(OvermindEntity::new).fireImmune().sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<MurusEntity>> MURUS = register("murus",
			EntityType.Builder.<MurusEntity>of(MurusEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MurusEntity::new).fireImmune().sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<ConvertedETrooperEntity>> CONVERTED_E_TROOPER = register("converted_e_trooper", EntityType.Builder.<ConvertedETrooperEntity>of(ConvertedETrooperEntity::new, MobCategory.MONSTER)
			.setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ConvertedETrooperEntity::new).fireImmune().sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<ClonedSearerEntity>> CLONED_SEARER = register("cloned_searer", EntityType.Builder.<ClonedSearerEntity>of(ClonedSearerEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
			.setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ClonedSearerEntity::new).fireImmune().sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<WoolhavenEntity>> WOOLHAVEN = register("woolhaven", EntityType.Builder.<WoolhavenEntity>of(WoolhavenEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64)
			.setUpdateInterval(3).setCustomClientFactory(WoolhavenEntity::new).fireImmune().sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<BomberEntity>> BOMBER = register("bomber",
			EntityType.Builder.<BomberEntity>of(BomberEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(BomberEntity::new).fireImmune().sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<BiobombEntity>> BIOBOMB = register("biobomb",
			EntityType.Builder.<BiobombEntity>of(BiobombEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(BiobombEntity::new)

					.sized(0.6f, 1.8f));

	// Start of user code block custom entities
	// End of user code block custom entities
	private static <T extends Entity> RegistryObject<EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(registryname));
	}

	@SubscribeEvent
	public static void init(FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
			MegaversalPigEntity.init();
			CultistEntity.init();
			DisguisedPigEntity.init();
			ClonedSacculiteEntity.init();
			FlyingSacculiteEntity.init();
			DevistZombieEntity.init();
			SummonerEntity.init();
			BruteEntity.init();
			MegaversalCowEntity.init();
			DisguisedCowEntity.init();
			LarvaEntity.init();
			HatcherEntity.init();
			ETrooperEntity.init();
			ClonedPhayrectorEntity.init();
			EnslavedPatrollerEntity.init();
			EScoutEntity.init();
			DisguisedChickenEntity.init();
			DisguisedSheepEntity.init();
			MegaversalSheepEntity.init();
			MegaversalChickenEntity.init();
			AssimilatedPigEntity.init();
			GunnerEntity.init();
			AssimilatedChickenEntity.init();
			AssimilatedCowEntity.init();
			AssimilatedSheepEntity.init();
			ShockTrooperEntity.init();
			ButcherEntity.init();
			EGrenadierEntity.init();
			EMedicEntity.init();
			OvermindEntity.init();
			MurusEntity.init();
			ConvertedETrooperEntity.init();
			ClonedSearerEntity.init();
			WoolhavenEntity.init();
			BomberEntity.init();
			BiobombEntity.init();
		});
	}

	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(MEGAVERSAL_PIG.get(), MegaversalPigEntity.createAttributes().build());
		event.put(CULTIST.get(), CultistEntity.createAttributes().build());
		event.put(DISGUISED_PIG.get(), DisguisedPigEntity.createAttributes().build());
		event.put(CLONED_SACCULITE.get(), ClonedSacculiteEntity.createAttributes().build());
		event.put(FLYING_SACCULITE.get(), FlyingSacculiteEntity.createAttributes().build());
		event.put(DEVIST_ZOMBIE.get(), DevistZombieEntity.createAttributes().build());
		event.put(SUMMONER.get(), SummonerEntity.createAttributes().build());
		event.put(BRUTE.get(), BruteEntity.createAttributes().build());
		event.put(MEGAVERSAL_COW.get(), MegaversalCowEntity.createAttributes().build());
		event.put(DISGUISED_COW.get(), DisguisedCowEntity.createAttributes().build());
		event.put(LARVA.get(), LarvaEntity.createAttributes().build());
		event.put(HATCHER.get(), HatcherEntity.createAttributes().build());
		event.put(E_TROOPER.get(), ETrooperEntity.createAttributes().build());
		event.put(CLONED_PHAYRECTOR.get(), ClonedPhayrectorEntity.createAttributes().build());
		event.put(ENSLAVED_PATROLLER.get(), EnslavedPatrollerEntity.createAttributes().build());
		event.put(E_SCOUT.get(), EScoutEntity.createAttributes().build());
		event.put(DISGUISED_CHICKEN.get(), DisguisedChickenEntity.createAttributes().build());
		event.put(DISGUISED_SHEEP.get(), DisguisedSheepEntity.createAttributes().build());
		event.put(MEGAVERSAL_SHEEP.get(), MegaversalSheepEntity.createAttributes().build());
		event.put(MEGAVERSAL_CHICKEN.get(), MegaversalChickenEntity.createAttributes().build());
		event.put(ASSIMILATED_PIG.get(), AssimilatedPigEntity.createAttributes().build());
		event.put(GUNNER.get(), GunnerEntity.createAttributes().build());
		event.put(ASSIMILATED_CHICKEN.get(), AssimilatedChickenEntity.createAttributes().build());
		event.put(ASSIMILATED_COW.get(), AssimilatedCowEntity.createAttributes().build());
		event.put(ASSIMILATED_SHEEP.get(), AssimilatedSheepEntity.createAttributes().build());
		event.put(SHOCK_TROOPER.get(), ShockTrooperEntity.createAttributes().build());
		event.put(BUTCHER.get(), ButcherEntity.createAttributes().build());
		event.put(E_GRENADIER.get(), EGrenadierEntity.createAttributes().build());
		event.put(E_MEDIC.get(), EMedicEntity.createAttributes().build());
		event.put(OVERMIND.get(), OvermindEntity.createAttributes().build());
		event.put(MURUS.get(), MurusEntity.createAttributes().build());
		event.put(CONVERTED_E_TROOPER.get(), ConvertedETrooperEntity.createAttributes().build());
		event.put(CLONED_SEARER.get(), ClonedSearerEntity.createAttributes().build());
		event.put(WOOLHAVEN.get(), WoolhavenEntity.createAttributes().build());
		event.put(BOMBER.get(), BomberEntity.createAttributes().build());
		event.put(BIOBOMB.get(), BiobombEntity.createAttributes().build());
	}
}
