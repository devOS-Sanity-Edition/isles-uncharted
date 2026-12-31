package one.devos.isles_uncharted;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;
import one.devos.isles_uncharted.block.IslesUnchartedBlocks;
import one.devos.isles_uncharted.block.entity.IslesUnchartedBlockEntities;
import one.devos.isles_uncharted.registry.IslesUnchartedRegistries;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class IslesUncharted implements ModInitializer {
	public static final String ID = "isles_uncharted";
	public static final Logger LOGGER = LoggerFactory.getLogger(ID);

	@Override
	public void onInitialize() {
		IslesUnchartedRegistries.init();
		IslesUnchartedBlocks.init();
		IslesUnchartedBlockEntities.init();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(ID, path);
	}
}
