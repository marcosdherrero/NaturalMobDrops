package net.berkle.naturalmobdrops.data;

import java.util.ArrayList;
import java.util.Set;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

import net.berkle.naturalmobdrops.ModConstants;
import net.berkle.naturalmobdrops.egg.SpawnEggItems;

/**
 * Spawn-egg base permille: player 1000‰ (100%); every other spawn-egg mob uses the vanilla 26.1.2 wither skeleton
 * skull unenchanted chance ({@link ModConstants#WITHER_SKELETON_SKULL_PERMILLE}).
 * {@link #applyDefaults} fills every entity type that has a matching {@code *_spawn_egg} item.
 */
public final class EggRateDefaults {

	private static final Identifier PLAYER = Identifier.fromNamespaceAndPath("minecraft", "player");
	private static final Set<Identifier> BOSS_IDS = Set.of(
		Identifier.fromNamespaceAndPath("minecraft", "ender_dragon"),
		Identifier.fromNamespaceAndPath("minecraft", "wither"),
		Identifier.fromNamespaceAndPath("minecraft", "warden"),
		Identifier.fromNamespaceAndPath("minecraft", "elder_guardian")
	);

	private EggRateDefaults() {
	}

	public static boolean isBossMob(Identifier entityId) {
		return BOSS_IDS.contains(entityId);
	}

	public static int baseFor(Identifier entityId, MobCategory category) {
		if (PLAYER.equals(entityId)) {
			return 1000;
		}
		return ModConstants.WITHER_SKELETON_SKULL_PERMILLE;
	}

	/**
	 * Category-tier egg bases used before wither-skull alignment (player 1000‰, passive 100‰, hostile 50‰, boss 10‰).
	 */
	static int legacyCategoryBaseFor(Identifier entityId, MobCategory category) {
		if (PLAYER.equals(entityId)) {
			return 1000;
		}
		if (BOSS_IDS.contains(entityId)) {
			return 10;
		}
		if (category == MobCategory.CREATURE || category == MobCategory.AMBIENT || category == MobCategory.WATER_CREATURE) {
			return 100;
		}
		return 50;
	}

	/**
	 * Worlds saved with category-tier egg defaults: replace stored values that still match the old base with the
	 * current wither-skull permille.
	 */
	public static boolean migrateLegacyCategoryBases(Object2IntOpenHashMap<Identifier> eggRates) {
		boolean dirty = false;
		for (Identifier id : new ArrayList<>(eggRates.keySet())) {
			EntityType<?> type = BuiltInRegistries.ENTITY_TYPE.get(id).map(Holder::value).orElse(null);
			if (type == null) {
				continue;
			}
			int legacy = legacyCategoryBaseFor(id, type.getCategory());
			int now = baseFor(id, type.getCategory());
			if (eggRates.getInt(id) == legacy && legacy != now) {
				eggRates.put(id, now);
				dirty = true;
			}
		}
		return dirty;
	}

	public static void applyDefaults(Object2IntMap<Identifier> out) {
		out.clear();
		for (EntityType<?> type : BuiltInRegistries.ENTITY_TYPE) {
			Identifier id = BuiltInRegistries.ENTITY_TYPE.getKey(type);
			if (id == null || !SpawnEggItems.hasForEntityType(id)) {
				continue;
			}
			out.put(id, baseFor(id, type.getCategory()));
		}
	}
}
