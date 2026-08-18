package net.berkle.naturalmobdrops;

import net.minecraft.resources.Identifier;

/** Shared permille scale for egg and head rolls. */
public final class ModConstants {

	private ModConstants() {
	}

	/** Permille scale: 1000 = 100% chance. */
	public static final int PERMILLE_MAX = 1000;

	/**
	 * Vanilla 26.1.2 wither skeleton skull chance when unenchanted ({@code random_chance_with_enchanted_bonus}
	 * {@code unenchanted_chance} 0.025). NMD does not apply Looting; {@code experience_modifier} is the optional bonus.
	 */
	public static final int WITHER_SKELETON_SKULL_PERMILLE = 25;

	/** Max multiplier for {@code change_drop_rate} (0 = never, 1 = natural, 5 = 5× natural). */
	public static final int DROP_RATE_MULTIPLIER_MAX = 5;

	/** {@link net.minecraft.world.entity.EntityType#PLAYER}; excluded from head permille (victim heads use {@code PlayerHeadDrops} only). */
	public static final Identifier PLAYER_ENTITY_TYPE_ID = Identifier.fromNamespaceAndPath("minecraft", "player");

	public static int clampPermille(int value) {
		return Math.max(0, Math.min(PERMILLE_MAX, value));
	}
}
