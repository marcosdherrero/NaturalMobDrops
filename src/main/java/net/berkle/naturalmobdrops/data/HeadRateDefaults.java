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

/**
 * Mob-head base permille matches the vanilla 26.1.2 wither skeleton skull unenchanted chance
 * ({@link ModConstants#WITHER_SKELETON_SKULL_PERMILLE}). Mobs whose unique block skull already drops from a charged
 * creeper (see {@code data/minecraft/loot_table/charged_creeper/root.json}) still use that base, but extra NMD heads
 * are gated off until the charged-creeper vanilla-head group is enabled.
 * {@link #applyDefaults} assigns a base rate for every entity type except {@code minecraft:player} (player victim
 * heads are world on/off via saved data, not permille).
 */
public final class HeadRateDefaults {

	/**
	 * Entity ids that vanilla charged creepers drop a unique head for in 26.1.2
	 * ({@code data/minecraft/loot_table/charged_creeper/root.json}): piglin, creeper, skeleton, wither skeleton, zombie.
	 */
	private static final Set<Identifier> CHARGED_CREEPER_VANILLA_HEAD_MOBS = Set.of(
		Identifier.fromNamespaceAndPath("minecraft", "piglin"),
		Identifier.fromNamespaceAndPath("minecraft", "creeper"),
		Identifier.fromNamespaceAndPath("minecraft", "skeleton"),
		Identifier.fromNamespaceAndPath("minecraft", "wither_skeleton"),
		Identifier.fromNamespaceAndPath("minecraft", "zombie")
	);

	/**
	 * Pre-26.1.2-alignment NMD set that zeroed family stand-ins for vanilla skulls (husk, stray, …), used only to
	 * migrate stored 0‰ defaults.
	 */
	private static final Set<Identifier> LEGACY_CHARGED_CREEPER_STYLE_SKULL_MOBS = Set.of(
		Identifier.fromNamespaceAndPath("minecraft", "zombie"),
		Identifier.fromNamespaceAndPath("minecraft", "husk"),
		Identifier.fromNamespaceAndPath("minecraft", "drowned"),
		Identifier.fromNamespaceAndPath("minecraft", "zombie_villager"),
		Identifier.fromNamespaceAndPath("minecraft", "creeper"),
		Identifier.fromNamespaceAndPath("minecraft", "skeleton"),
		Identifier.fromNamespaceAndPath("minecraft", "stray"),
		Identifier.fromNamespaceAndPath("minecraft", "bogged"),
		Identifier.fromNamespaceAndPath("minecraft", "skeleton_horse"),
		Identifier.fromNamespaceAndPath("minecraft", "wither_skeleton"),
		Identifier.fromNamespaceAndPath("minecraft", "piglin"),
		Identifier.fromNamespaceAndPath("minecraft", "piglin_brute")
	);

	private HeadRateDefaults() {
	}

	public static boolean isChargedCreeperVanillaHead(Identifier entityId) {
		return CHARGED_CREEPER_VANILLA_HEAD_MOBS.contains(entityId);
	}

	public static Set<Identifier> chargedCreeperVanillaHeadMobs() {
		return CHARGED_CREEPER_VANILLA_HEAD_MOBS;
	}

	public static int baseFor(Identifier entityId, MobCategory category) {
		return ModConstants.WITHER_SKELETON_SKULL_PERMILLE;
	}

	/**
	 * Worlds saved with category-tier or charged-creeper-family 0‰ head defaults: replace stored values that still
	 * match those old bases with the current wither-skull permille.
	 */
	public static boolean migrateLegacyBases(Object2IntOpenHashMap<Identifier> headRates) {
		boolean dirty = false;
		for (Identifier id : new ArrayList<>(headRates.keySet())) {
			if (ModConstants.PLAYER_ENTITY_TYPE_ID.equals(id)) {
				continue;
			}
			EntityType<?> type = BuiltInRegistries.ENTITY_TYPE.get(id).map(Holder::value).orElse(null);
			if (type == null) {
				continue;
			}
			int legacy = legacyBaseFor(id, type.getCategory());
			int now = baseFor(id, type.getCategory());
			if (headRates.getInt(id) == legacy && legacy != now) {
				headRates.put(id, now);
				dirty = true;
			}
		}
		return dirty;
	}

	public static void applyDefaults(Object2IntMap<Identifier> out) {
		out.clear();
		for (EntityType<?> type : BuiltInRegistries.ENTITY_TYPE) {
			Identifier id = BuiltInRegistries.ENTITY_TYPE.getKey(type);
			if (id == null || ModConstants.PLAYER_ENTITY_TYPE_ID.equals(id)) {
				continue;
			}
			out.put(id, baseFor(id, type.getCategory()));
		}
	}

	private static int legacyBaseFor(Identifier entityId, MobCategory category) {
		if (LEGACY_CHARGED_CREEPER_STYLE_SKULL_MOBS.contains(entityId)) {
			return 0;
		}
		return scaleEggToHead(EggRateDefaults.legacyCategoryBaseFor(entityId, category));
	}

	private static int scaleEggToHead(int eggPermille) {
		if (eggPermille <= 0) {
			return 0;
		}
		int scaled = eggPermille / 10;
		return scaled > 0 ? scaled : 1;
	}
}
