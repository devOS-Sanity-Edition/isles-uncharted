package one.devos.isles_uncharted.block;

import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;
import one.devos.isles_uncharted.IslesUncharted;

public class IslesUnchartedBlockItemIds {
	public static final BlockItemId PARROT_CAGE = create("parrot_cage");

	private static BlockItemId create(String name) {
		Identifier id = IslesUncharted.id(name);
		return BlockItemId.create(id, id);
	}
}
