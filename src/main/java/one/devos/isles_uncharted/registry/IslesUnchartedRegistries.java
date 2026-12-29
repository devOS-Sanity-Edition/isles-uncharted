package one.devos.isles_uncharted.registry;

import net.fabricmc.fabric.api.event.registry.DynamicRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import one.devos.isles_uncharted.IslesUncharted;

public class IslesUnchartedRegistries {
	public static final ResourceKey<Registry<ParrotPersonalityRegistry.ParrotPersonalityRegistryEntry>> PARROT_PERSONALITIES =
			ResourceKey.createRegistryKey(IslesUncharted.id("parrot_personality"));

	public static void init() {
		DynamicRegistries.register(PARROT_PERSONALITIES, ParrotPersonalityRegistry.ParrotPersonalityRegistryEntry.CODEC);
	}
}
