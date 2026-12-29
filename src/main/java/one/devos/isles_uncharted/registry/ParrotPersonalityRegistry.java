package one.devos.isles_uncharted.registry;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import java.util.Optional;

public class ParrotPersonalityRegistry {
	public record ParrotPersonalityRegistryEntry(int lines, int frequency, Optional<Boolean> mimicChat) {
		public static final Codec<ParrotPersonalityRegistryEntry> CODEC = RecordCodecBuilder.create(instance ->
				instance.group(
						Codec.INT.fieldOf("line_count").forGetter(ParrotPersonalityRegistryEntry::lines),
						Codec.INT.fieldOf("speak_frequency").forGetter(ParrotPersonalityRegistryEntry::frequency),
						Codec.BOOL.optionalFieldOf("mimics_chat").forGetter(ParrotPersonalityRegistryEntry::mimicChat)
				).apply(instance, ParrotPersonalityRegistryEntry::new)
		);
	}
}
