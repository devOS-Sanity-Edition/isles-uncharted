package one.devos.isles_uncharted.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import one.devos.isles_uncharted.block.entity.IslesUnchartedBlockEntities;
import one.devos.isles_uncharted.block.entity.ParrotCageBlockEntity;

import org.jspecify.annotations.Nullable;

public class ParrotCage extends Block implements EntityBlock {
	public ParrotCage(Properties properties) {
		super(properties);
	}

	@Override
	public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
		return new ParrotCageBlockEntity(worldPosition, blockState);
	}

	@Override
	@SuppressWarnings("unchecked")
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
			Level level, BlockState state, BlockEntityType<T> type) {
		if (level.isClientSide() || type != IslesUnchartedBlockEntities.PARROT_CAGE) return null;

		BlockEntityTicker<ParrotCageBlockEntity> ticker = ParrotCageBlockEntity::serverTick;
		return (BlockEntityTicker<T>) ticker;
	}
}
