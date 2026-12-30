package net.mcreator.thedivineintervention.procedures;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;

import net.mcreator.thedivineintervention.network.TheDivineInterventionModVariables;
import net.mcreator.thedivineintervention.init.TheDivineInterventionModBlocks;

import java.util.Map;

public class BiomeInfestProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (TheDivineInterventionModVariables.MapVariables.get(world).InvasionActive == true) {
			if (Math.random() > 0.4) {
				if (TheDivineInterventionModVariables.MapVariables.get(world).Phase >= 4) {
					int horizontalRadiusSphere = (int) 4 - 1;
					int verticalRadiusSphere = (int) 4 - 1;
					int yIterationsSphere = verticalRadiusSphere;
					for (int i = -yIterationsSphere; i <= yIterationsSphere; i++) {
						for (int xi = -horizontalRadiusSphere; xi <= horizontalRadiusSphere; xi++) {
							for (int zi = -horizontalRadiusSphere; zi <= horizontalRadiusSphere; zi++) {
								double distanceSq = (xi * xi) / (double) (horizontalRadiusSphere * horizontalRadiusSphere) + (i * i) / (double) (verticalRadiusSphere * verticalRadiusSphere)
										+ (zi * zi) / (double) (horizontalRadiusSphere * horizontalRadiusSphere);
								if (distanceSq <= 1.0) {
									if ((world.getBlockState(BlockPos.containing(x + xi, y + i, z + zi))).is(BlockTags.create(new ResourceLocation("the_divine_intervention:ore")))) {
										world.setBlock(BlockPos.containing(x + xi, y + i, z + zi), TheDivineInterventionModBlocks.AMMONITE_ORE.get().defaultBlockState(), 3);
									}
								}
							}
						}
					}
				}
				if (TheDivineInterventionModVariables.MapVariables.get(world).Phase >= 4) {
					int horizontalRadiusSphere = (int) 4 - 1;
					int verticalRadiusSphere = (int) 4 - 1;
					int yIterationsSphere = verticalRadiusSphere;
					for (int i = -yIterationsSphere; i <= yIterationsSphere; i++) {
						for (int xi = -horizontalRadiusSphere; xi <= horizontalRadiusSphere; xi++) {
							for (int zi = -horizontalRadiusSphere; zi <= horizontalRadiusSphere; zi++) {
								double distanceSq = (xi * xi) / (double) (horizontalRadiusSphere * horizontalRadiusSphere) + (i * i) / (double) (verticalRadiusSphere * verticalRadiusSphere)
										+ (zi * zi) / (double) (horizontalRadiusSphere * horizontalRadiusSphere);
								if (distanceSq <= 1.0) {
									if ((world.getBlockState(BlockPos.containing(x + xi, y + i, z + zi))).is(BlockTags.create(new ResourceLocation("the_divine_intervention:rare_ore")))) {
										world.setBlock(BlockPos.containing(x + xi, y + i, z + zi), TheDivineInterventionModBlocks.TITANIUM_ORE.get().defaultBlockState(), 3);
									}
								}
							}
						}
					}
				}
				if (TheDivineInterventionModVariables.MapVariables.get(world).Phase >= 4) {
					int horizontalRadiusSphere = (int) 2 - 1;
					int verticalRadiusSphere = (int) 2 - 1;
					int yIterationsSphere = verticalRadiusSphere;
					for (int i = -yIterationsSphere; i <= yIterationsSphere; i++) {
						for (int xi = -horizontalRadiusSphere; xi <= horizontalRadiusSphere; xi++) {
							for (int zi = -horizontalRadiusSphere; zi <= horizontalRadiusSphere; zi++) {
								double distanceSq = (xi * xi) / (double) (horizontalRadiusSphere * horizontalRadiusSphere) + (i * i) / (double) (verticalRadiusSphere * verticalRadiusSphere)
										+ (zi * zi) / (double) (horizontalRadiusSphere * horizontalRadiusSphere);
								if (distanceSq <= 1.0) {
									if (!(world.getBlockState(BlockPos.containing(x + xi, y + i, z + zi))).is(BlockTags.create(new ResourceLocation("the_divine_intervention:blacklist")))) {
										if (!(world.getBlockState(BlockPos.containing(x + xi, y + i, z + zi))).is(BlockTags.create(new ResourceLocation("the_divine_intervention:blacklist")))
												&& (world.getBlockState(BlockPos.containing(x + xi, y + i, z + zi))).is(BlockTags.create(new ResourceLocation("the_divine_intervention:soil")))) {
											world.setBlock(BlockPos.containing(x + xi, y + i, z + zi), TheDivineInterventionModBlocks.TICKING_AFFLICTED_DIRT.get().defaultBlockState(), 3);
										} else if ((world.getBlockState(BlockPos.containing(x + xi, y + i, z + zi))).is(BlockTags.create(new ResourceLocation("the_divine_intervention:logs")))) {
											{
												BlockPos _bp = BlockPos.containing(x + xi, y + i, z + zi);
												BlockState _bs = TheDivineInterventionModBlocks.AFFLICTED_LOG.get().defaultBlockState();
												BlockState _bso = world.getBlockState(_bp);
												for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
													Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
													if (_property != null && _bs.getValue(_property) != null)
														try {
															_bs = _bs.setValue(_property, (Comparable) entry.getValue());
														} catch (Exception e) {
														}
												}
												world.setBlock(_bp, _bs, 3);
											}
										} else if ((world.getBlockState(BlockPos.containing(x + xi, y + i, z + zi))).is(BlockTags.create(new ResourceLocation("the_divine_intervention:stone")))) {
											{
												BlockPos _bp = BlockPos.containing(x + xi, y + i, z + zi);
												BlockState _bs = TheDivineInterventionModBlocks.TICKING_AFF_STONE.get().defaultBlockState();
												BlockState _bso = world.getBlockState(_bp);
												for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
													Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
													if (_property != null && _bs.getValue(_property) != null)
														try {
															_bs = _bs.setValue(_property, (Comparable) entry.getValue());
														} catch (Exception e) {
														}
												}
												world.setBlock(_bp, _bs, 3);
											}
										} else if ((world.getBlockState(BlockPos.containing(x + xi, y + i, z + zi))).is(BlockTags.create(new ResourceLocation("the_divine_intervention:plank")))) {
											world.setBlock(BlockPos.containing(x + xi, y + i, z + zi), TheDivineInterventionModBlocks.AFFLICTED_PLANKS.get().defaultBlockState(), 3);
										} else if ((world.getBlockState(BlockPos.containing(x + xi, y + i, z + zi))).is(BlockTags.create(new ResourceLocation("uhhh")))) {
											{
												BlockPos _bp = BlockPos.containing(x + xi, y + i, z + zi);
												BlockState _bs = Blocks.AIR.defaultBlockState();
												BlockState _bso = world.getBlockState(_bp);
												for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
													Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
													if (_property != null && _bs.getValue(_property) != null)
														try {
															_bs = _bs.setValue(_property, (Comparable) entry.getValue());
														} catch (Exception e) {
														}
												}
												world.setBlock(_bp, _bs, 3);
											}
										} else if ((world.getBlockState(BlockPos.containing(x + xi, y + i, z + zi))).is(BlockTags.create(new ResourceLocation("the_divine_intervention:sediment")))) {
											world.setBlock(BlockPos.containing(x + xi, y + i, z + zi), TheDivineInterventionModBlocks.TICKING_DEVIST_SAND.get().defaultBlockState(), 3);
										} else if ((world.getBlockState(BlockPos.containing(x + xi, y + i, z + zi))).is(BlockTags.create(new ResourceLocation("the_divine_intervention:glass")))) {
											world.setBlock(BlockPos.containing(x + xi, y + i, z + zi), TheDivineInterventionModBlocks.AFFLICTED_LEAVES.get().defaultBlockState(), 3);
										} else if ((world.getBlockState(BlockPos.containing(x + xi, y + i, z + zi))).is(BlockTags.create(new ResourceLocation("the_divine_intervention:slab")))) {
											{
												BlockPos _bp = BlockPos.containing(x + xi, y + i, z + zi);
												BlockState _bs = TheDivineInterventionModBlocks.AFFLICTED_SLAB.get().defaultBlockState();
												BlockState _bso = world.getBlockState(_bp);
												for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
													Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
													if (_property != null && _bs.getValue(_property) != null)
														try {
															_bs = _bs.setValue(_property, (Comparable) entry.getValue());
														} catch (Exception e) {
														}
												}
												world.setBlock(_bp, _bs, 3);
											}
										} else if ((world.getBlockState(BlockPos.containing(x + xi, y + i, z + zi))).is(BlockTags.create(new ResourceLocation("the_divine_intervention:stairs")))) {
											{
												BlockPos _bp = BlockPos.containing(x + xi, y + i, z + zi);
												BlockState _bs = TheDivineInterventionModBlocks.AFFLICTED_STAIRS.get().defaultBlockState();
												BlockState _bso = world.getBlockState(_bp);
												for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
													Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
													if (_property != null && _bs.getValue(_property) != null)
														try {
															_bs = _bs.setValue(_property, (Comparable) entry.getValue());
														} catch (Exception e) {
														}
												}
												world.setBlock(_bp, _bs, 3);
											}
										} else if ((world.getBlockState(BlockPos.containing(x + xi, y + i, z + zi))).is(BlockTags.create(new ResourceLocation("the_divine_intervention:walls")))) {
											{
												BlockPos _bp = BlockPos.containing(x + xi, y + i, z + zi);
												BlockState _bs = TheDivineInterventionModBlocks.AFFLICTED_FENCE.get().defaultBlockState();
												BlockState _bso = world.getBlockState(_bp);
												for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
													Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
													if (_property != null && _bs.getValue(_property) != null)
														try {
															_bs = _bs.setValue(_property, (Comparable) entry.getValue());
														} catch (Exception e) {
														}
												}
												world.setBlock(_bp, _bs, 3);
											}
										} else if ((world.getBlockState(BlockPos.containing(x + xi, y + i, z + zi))).is(BlockTags.create(new ResourceLocation("the_divine_intervention:stairs")))) {
											{
												BlockPos _bp = BlockPos.containing(x + xi, y + i, z + zi);
												BlockState _bs = TheDivineInterventionModBlocks.AFFLICTED_STAIRS.get().defaultBlockState();
												BlockState _bso = world.getBlockState(_bp);
												for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
													Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
													if (_property != null && _bs.getValue(_property) != null)
														try {
															_bs = _bs.setValue(_property, (Comparable) entry.getValue());
														} catch (Exception e) {
														}
												}
												world.setBlock(_bp, _bs, 3);
											}
										} else if ((world.getBlockState(BlockPos.containing(x + xi, y + i, z + zi))).is(BlockTags.create(new ResourceLocation("the_divine_intervention:fence")))) {
											{
												BlockPos _bp = BlockPos.containing(x + xi, y + i, z + zi);
												BlockState _bs = TheDivineInterventionModBlocks.AFFLICTED_FENCE.get().defaultBlockState();
												BlockState _bso = world.getBlockState(_bp);
												for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
													Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
													if (_property != null && _bs.getValue(_property) != null)
														try {
															_bs = _bs.setValue(_property, (Comparable) entry.getValue());
														} catch (Exception e) {
														}
												}
												world.setBlock(_bp, _bs, 3);
											}
										} else if ((world.getBlockState(BlockPos.containing(x + xi, y + i, z + zi))).is(BlockTags.create(new ResourceLocation("minecraft:slabs")))
												&& !(world.getBlockState(BlockPos.containing(x + xi, y + i, z + zi))).is(BlockTags.create(new ResourceLocation("the_divine_intervention:blacklist")))) {
											{
												BlockPos _bp = BlockPos.containing(x + xi, y + i, z + zi);
												BlockState _bs = TheDivineInterventionModBlocks.AFFLICTED_SLAB.get().defaultBlockState();
												BlockState _bso = world.getBlockState(_bp);
												for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
													Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
													if (_property != null && _bs.getValue(_property) != null)
														try {
															_bs = _bs.setValue(_property, (Comparable) entry.getValue());
														} catch (Exception e) {
														}
												}
												world.setBlock(_bp, _bs, 3);
											}
										} else if ((world.getBlockState(BlockPos.containing(x + xi, y + i, z + zi))).is(BlockTags.create(new ResourceLocation("minecraft:stairs")))
												&& !(world.getBlockState(BlockPos.containing(x + xi, y + i, z + zi))).is(BlockTags.create(new ResourceLocation("the_divine_intervention:blacklist")))) {
											{
												BlockPos _bp = BlockPos.containing(x + xi, y + i, z + zi);
												BlockState _bs = TheDivineInterventionModBlocks.AFFLICTED_STAIRS.get().defaultBlockState();
												BlockState _bso = world.getBlockState(_bp);
												for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
													Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
													if (_property != null && _bs.getValue(_property) != null)
														try {
															_bs = _bs.setValue(_property, (Comparable) entry.getValue());
														} catch (Exception e) {
														}
												}
												world.setBlock(_bp, _bs, 3);
											}
										} else if ((world.getBlockState(BlockPos.containing(x + xi, y + i, z + zi))).is(BlockTags.create(new ResourceLocation("the_divine_intervention:flesh")))) {
											{
												BlockPos _bp = BlockPos.containing(x + xi, y + i, z + zi);
												BlockState _bs = TheDivineInterventionModBlocks.TICKING_FLESH_BLOCK.get().defaultBlockState();
												BlockState _bso = world.getBlockState(_bp);
												for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
													Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
													if (_property != null && _bs.getValue(_property) != null)
														try {
															_bs = _bs.setValue(_property, (Comparable) entry.getValue());
														} catch (Exception e) {
														}
												}
												world.setBlock(_bp, _bs, 3);
											}
										} else if ((world.getBlockState(BlockPos.containing(x + xi, y + i, z + zi))).is(BlockTags.create(new ResourceLocation("minecraft:mineable/pickaxe")))
												&& world.getBlockState(BlockPos.containing(x + xi, y + i, z + zi)).canOcclude()
												&& !(world.getBlockState(BlockPos.containing(x + xi, y + i, z + zi))).is(BlockTags.create(new ResourceLocation("the_divine_intervention:blacklist")))) {
											{
												BlockPos _bp = BlockPos.containing(x + xi, y + i, z + zi);
												BlockState _bs = TheDivineInterventionModBlocks.TICKING_AFF_STONE.get().defaultBlockState();
												BlockState _bso = world.getBlockState(_bp);
												for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
													Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
													if (_property != null && _bs.getValue(_property) != null)
														try {
															_bs = _bs.setValue(_property, (Comparable) entry.getValue());
														} catch (Exception e) {
														}
												}
												world.setBlock(_bp, _bs, 3);
											}
										}
										if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == TheDivineInterventionModBlocks.TICKING_AFFLICTED_DIRT.get()) {
											world.setBlock(BlockPos.containing(x, y, z), TheDivineInterventionModBlocks.AFFLICTED_DIRT.get().defaultBlockState(), 3);
										} else if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == TheDivineInterventionModBlocks.TICKING_AFF_STONE.get()) {
											world.setBlock(BlockPos.containing(x, y, z), TheDivineInterventionModBlocks.AFFLICTED_STONE.get().defaultBlockState(), 3);
										} else if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == TheDivineInterventionModBlocks.TICKING_FLESH_BLOCK.get()) {
											world.setBlock(BlockPos.containing(x, y, z), TheDivineInterventionModBlocks.FLESH_BLOCK.get().defaultBlockState(), 3);
										} else if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == TheDivineInterventionModBlocks.TICKING_DEVIST_SAND.get()) {
											world.setBlock(BlockPos.containing(x, y, z), TheDivineInterventionModBlocks.DEVIST_SAND.get().defaultBlockState(), 3);
										}
									}
								}
							}
						}
					}
				}
				if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == TheDivineInterventionModBlocks.TICKING_AFFLICTED_DIRT.get()) {
					world.setBlock(BlockPos.containing(x, y, z), TheDivineInterventionModBlocks.AFFLICTED_DIRT.get().defaultBlockState(), 3);
				}
				if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == TheDivineInterventionModBlocks.TICKING_AFF_STONE.get()) {
					world.setBlock(BlockPos.containing(x, y, z), TheDivineInterventionModBlocks.TICKING_AFF_STONE.get().defaultBlockState(), 3);
				}
			}
		}
	}
}
