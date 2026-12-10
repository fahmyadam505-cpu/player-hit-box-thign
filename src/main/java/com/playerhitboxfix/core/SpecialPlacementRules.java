package com.playerhitboxfix.core;

import java.util.Set;

public final class SpecialPlacementRules {
	private static final Set<String> ENTITY_IGNORING_BLOCKS = Set.of(
		"minecraft:cobweb",
		"minecraft:rail",
		"minecraft:powered_rail",
		"minecraft:detector_rail",
		"minecraft:activator_rail"
	);

	private static final Set<String> ENTITY_IGNORING_ITEMS = Set.of(
		"minecraft:cobweb",
		"minecraft:rail",
		"minecraft:powered_rail",
		"minecraft:detector_rail",
		"minecraft:activator_rail",
		"minecraft:minecart",
		"minecraft:chest_minecart",
		"minecraft:furnace_minecart",
		"minecraft:tnt_minecart",
		"minecraft:hopper_minecart",
		"minecraft:command_block_minecart"
	);

	private SpecialPlacementRules() {
	}

	public static boolean shouldIgnoreEntityHitboxForBlock(String id) {
		return ENTITY_IGNORING_BLOCKS.contains(id);
	}

	public static boolean shouldIgnoreEntityHitboxForItem(String id) {
		return ENTITY_IGNORING_ITEMS.contains(id);
	}
}
