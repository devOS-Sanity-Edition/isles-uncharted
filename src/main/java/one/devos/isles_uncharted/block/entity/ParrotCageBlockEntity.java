package one.devos.isles_uncharted.block.entity;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import one.devos.isles_uncharted.registry.IslesUnchartedRegistries;
import one.devos.isles_uncharted.registry.ParrotPersonalityRegistry.ParrotPersonalityRegistryEntry;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

public class ParrotCageBlockEntity extends BlockEntity {
	private static final Codec<ResourceKey<ParrotPersonalityRegistryEntry>> KEY_CODEC =
			ResourceKey.codec(IslesUnchartedRegistries.PARROT_PERSONALITIES);

	@Nullable
	private ResourceKey<ParrotPersonalityRegistryEntry> personality;

	public ParrotCageBlockEntity(BlockPos pos, BlockState state) {
		super(IslesUnchartedBlockEntities.PARROT_CAGE, pos, state);
	}

	public void assignPersonalityIfMissing(Level level) {
		if (level.isClientSide() || personality != null) return;

		level.registryAccess()
				.lookupOrThrow(IslesUnchartedRegistries.PARROT_PERSONALITIES)
				.getRandom(level.getRandom())
				.ifPresent(holder -> {
					personality = holder.key();
					setChanged();
				});
	}

	public Optional<ParrotPersonalityRegistryEntry> getPersonality(Level level) {
		if (personality == null) return Optional.empty();

		return level.registryAccess()
				.lookupOrThrow(IslesUnchartedRegistries.PARROT_PERSONALITIES)
				.getOptional(personality);
	}

	@Override
	protected void saveAdditional(ValueOutput output) {
		super.saveAdditional(output);
		output.storeNullable("personality", KEY_CODEC, personality);
	}

	@Override
	protected void loadAdditional(ValueInput input) {
		super.loadAdditional(input);
		personality = input.read("personality", KEY_CODEC).orElse(null);
	}

	private int ticksUntilSpeak = -1;

	public static void serverTick(Level level, BlockPos pos, BlockState state,
								  ParrotCageBlockEntity cage) {
		if (!(level instanceof ServerLevel serverLevel)) return;

		cage.assignPersonalityIfMissing(level);

		cage.getPersonality(level).ifPresent(entry -> {
			if (cage.ticksUntilSpeak < 0) {
				cage.ticksUntilSpeak = nextDelay(entry.frequency(), level.getRandom());
			}

			if (--cage.ticksUntilSpeak <= 0) {
				cage.speak(serverLevel, entry);
				cage.ticksUntilSpeak = nextDelay(entry.frequency(), level.getRandom());
			}
		});
	}

	private static int nextDelay(int frequency, RandomSource random) {
		int variance = frequency / 5;
		int delay = frequency - variance + random.nextInt(variance * 2 + 1);
		return Math.max(1, delay);
	}

	private void speak(ServerLevel level, ParrotPersonalityRegistryEntry entry) {
		if (personality == null || entry.lines() < 1) return;

		int line = level.getRandom().nextInt(entry.lines()) + 1;
		Component message = Component.translatable(
				"block.isles_uncharted.parrot_cage."
						+ personality.identifier().getPath() + "." + line);

		for (ServerPlayer player : level.players()) {
			player.sendSystemMessage(message);
		}
	}
	// TODO: Implement Chat mimicking
}
