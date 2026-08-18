# Changelog

Newest first. Jars look like `naturalmobdrops-1.0.1-Minecraft26.2.jar`. GitHub tags: `v1.0.1-mc26.2` and `v1.0.1-mc26.1.2`.

Feature version stayed **1.0.1** for the 26.2 port — same drop rules, new Minecraft APIs.

## Minecraft version notes

Natural Mob Drops shipped on **Minecraft 26.1.2** (Java 25, Fabric Loader 0.19.2) and was retargeted to **26.2** (Loader 0.19.3, Fabric API `0.157.0+26.2`).

**For players / pack makers:**

- Use the jar whose Minecraft number matches the instance.
- 26.2 does not change default drop rates. Eggs and heads still default to the vanilla wither-skeleton skull chance (2.5% / 25‰). Player eggs stay at 100%. Charged-creeper vanilla heads stay off unless you turn them on.
- Commands are still `/naturalmobdrops` (see `/naturalmobdrops help`).

**For developers (code / API):**

- 26.2 Ender Dragon checks use `EntityTypes.ENDER_DRAGON` (Mojang `EntityTypes` constants), not the older `EntityType.ENDER_DRAGON` style.
- Official Mojang names, `Identifier`, permille (‰) stored in world `SavedData`. Existing worlds on the old higher category defaults migrate to 25‰ on 1.0.1.

---

## Mod versions

### 1.0.1 (Minecraft 26.2)

GitHub: [v1.0.1-mc26.2](https://github.com/marcosdherrero/NaturalMobDrops/releases/tag/v1.0.1-mc26.2) · jar `naturalmobdrops-1.0.1-Minecraft26.2.jar`

**For players:**

- Same 1.0.1 drop rates as 26.1.2, built for Minecraft 26.2.
- Enable extra heads on vanilla charged-creeper kills with `/naturalmobdrops heads charged_creeper_vanilla true`.

**For developers:**

- Gradle / Fabric API retarget to 26.2. Dragon podium / kill paths compare against `EntityTypes.ENDER_DRAGON`.

### 1.0.1 (Minecraft 26.1.2)

GitHub: [v1.0.1-mc26.1.2](https://github.com/marcosdherrero/NaturalMobDrops/releases/tag/v1.0.1-mc26.1.2)

**For players:**

- Egg and head defaults now match the vanilla wither-skeleton skull chance (**2.5% / 25‰**). They were dropping too often before.
- Player spawn eggs stay at **1000‰ (100%)**.
- Charged-creeper vanilla heads (piglin, creeper, skeleton, wither skeleton, zombie) no longer get an extra Natural Mob Drops head on top of vanilla. Turn that back on with `/naturalmobdrops heads charged_creeper_vanilla true`.
- Worlds that still had the old higher category defaults migrate to 25‰.

**For developers:**

- Category default permille aligned to wither-skull chance. Charged-creeper vanilla unique heads are a separate default-off group so those five mobs are not double-headed.

### 1.0.0 (Minecraft 26.1.2)

Initial public release (git `d57c3a0`). No `v1.0.0` GitHub tag — **1.0.1** is the first tagged release.

**For players:**

- Player-credited kills can drop spawn eggs and mob heads. Optional silk-touch spawner drops. Configurable Ender Dragon podium rewards. World-wide `/naturalmobdrops` commands.

**For developers:**

- Fabric 26.1.2, official Mojang names. Drop rolls on player-credited kills; rates in permille via world SavedData.
