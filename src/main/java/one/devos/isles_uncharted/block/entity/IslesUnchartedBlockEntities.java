package one.devos.isles_uncharted.block.entity;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import one.devos.isles_uncharted.IslesUncharted;
import one.devos.isles_uncharted.block.IslesUnchartedBlocks;

public class IslesUnchartedBlockEntities {
	public static final BlockEntityType<ParrotCageBlockEntity> PARROT_CAGE =
			Registry.register(
					BuiltInRegistries.BLOCK_ENTITY_TYPE,
					IslesUncharted.id("parrot_cage"),
					FabricBlockEntityTypeBuilder
							.create(ParrotCageBlockEntity::new, IslesUnchartedBlocks.PARROT_CAGE)
							.build()
			);

	public static void init() {}
}
