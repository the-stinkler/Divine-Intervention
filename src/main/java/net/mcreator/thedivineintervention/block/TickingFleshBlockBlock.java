
package net.mcreator.thedivineintervention.block;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.util.RandomSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

import net.mcreator.thedivineintervention.procedures.BiomeInfestProcedure;

public class TickingFleshBlockBlock extends FallingBlock {
	public TickingFleshBlockBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.MUDDY_MANGROVE_ROOTS).strength(1f, 10f).randomTicks());
	}

	@Override
	public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
		return 15;
	}

	@Override
	public void tick(BlockState blockstate, ServerLevel world, BlockPos pos, RandomSource random) {
		super.tick(blockstate, world, pos, random);
		int x = pos.getX();
		int y = pos.getY();
		int z = pos.getZ();
		BiomeInfestProcedure.execute(world, x, y, z);
	}
}
