# Subterrous Forge 1.20.1 port plan

## Target baseline

- Minecraft: 1.20.1
- Forge: 47.4.28
- Java: 17
- ForgeGradle: 6.x
- Gradle wrapper: 8.10

The original MultiLoader source is kept intact as a reference:

- `common/`: shared 1.21.1 implementation
- `neoforge/`: NeoForge 1.21.1 adapter
- `fabric/`: Fabric 1.21.1 adapter

The new Forge 1.20.1 implementation starts in `src/main/java` and `src/main/resources`. Do not edit the reference modules just to make them compile against Forge 1.20.1.

## Current port status (verified by CI)

Main-branch baseline: GitHub Actions run #61, commit `42d83c7fc9ba42e4aad7911ac46120bc2a8abcf3`. The separate draft port branch `port/noncombat-worldgen-and-foundation` passed the full Windows Forge build in CI #106 at commit `3ddd63c67600e182dd364d5ad1786b69784fb869`.

- ForgeGradle 6.x build targets Minecraft 1.20.1, Forge 47.4.28 and Java 17.
- Windows 2022 CI completed `clean build` successfully.
- The root Forge target has no NexusLib dependency. `verifyNoLib` checks the target `src/main/java` source set for NexusLib imports.
- Local No-Lib foundations are present: Forge DeferredRegisters, platform detection, SimpleChannel transport, ItemStack NBT helpers, math helper and block-family builder.
- Initial block catalog is registered through Forge: rootwood/virid building families, several stone families, marlstone variants, amethyst/citrine/ametrine decorative families, wolfram ore/block, marl, grus and pillar blocks.
- Basic sound and simple-particle registration is present.

Still unported: most of the original custom block/entity catalog, the broader item and recipe catalog, geological strata/geodes and structures, redstone devices, fog/render hooks, GUI, and compatibility integrations. The draft branch now contains several complete non-combat vertical slices described below; compile success does not imply that the remainder of the mod is ported.

The original 1.21.1 modules under `common/`, `fabric/` and `neoforge/` remain source references and are not part of the root Forge compilation. Complex classes were deliberately not copied into the Forge source set before their 1.20.1 dependencies and APIs are ported.

The current implementation scope is non-combat content and infrastructure. Weapon/projectile systems and explosive gameplay are not part of this port pass.

## Port order

1. **Bootstrap:** ForgeGradle, Java 17, `mods.toml`, mod entry point, client/server launch.
2. **Compatibility layer:** replace 1.21.1-only Minecraft APIs and the loader-specific service layer.
3. **Registration:** blocks, items, block entities, entities, attributes, sounds, particles, recipes and creative tab.
4. **Data and world generation:** tags, loot, configured/placed features, geodes, biome definitions, structures and biome injection.
5. **Gameplay systems:** redstone devices, inventories, screens, custom block interactions and non-combat entity behaviour.
6. **Client systems:** renderers, particles, fog/lighting hooks, GUI, sounds and mixins.
7. **Verification:** client launch, dedicated-server launch, fresh-world generation, interaction tests and log review.

Each group must compile before the next group is added. Do not mark a subsystem complete just because its classes compile.

## Known compatibility breaks

- **Java 21 → Java 17:** check syntax and dependency bytecode before copying classes.
- **Data Components:** `net.minecraft.core.component.DataComponentType` and `ItemStack` component operations are from the newer item-data system. Forge 1.20.1 needs a deliberate NBT/capability-backed replacement; do not mechanically rename these calls.
- **ResourceLocation:** replace 1.21.1 factory methods with the 1.20.1 constructors and validate every resource identifier.
- **Networking:** NeoForge payload registration and payload codecs must be replaced with Forge 1.20.1 SimpleChannel registration and message encoders/decoders.
- **Registries/events:** replace `net.neoforged.*` registration, event and platform APIs with their Forge 47 equivalents.
- **World generation:** port biome modifiers and codecs to the Forge 1.20.1 data/registry model. Keep 1.21.1 worldgen JSON out of the runtime resources until each schema is checked.
- **Mixins/access transformers:** verify every target class, method descriptor and injection point against 1.20.1. The 1.21.1 configs are references, not drop-in files.

## No-Lib policy and dependency audit

- **NexusLib is intentionally not used by the root Forge 1.20.1 target.** The root `build.gradle` has no NexusLib dependency, and the root `settings.gradle` does not include the copied MultiLoader projects. The upstream reference files `common/build.gradle` and `neoforge/build.gradle` still contain their original NexusLib declarations; they are reference-only and are not part of the target build. Do not add NexusLib to the root Forge dependency graph.
- Replace only the library functionality Subterrous actually calls with small, local Forge 1.20.1 implementations. The first local foundation is `STRegistries`; the remaining areas are listed below.
- Optional third-party integrations (JEI, Sodium, Farmer's Delight, Bountiful Fares, Caverns & Chasms, etc.) must be isolated. The base mod must launch without them.
- **Lithostitched:** the upstream NeoForge metadata declares it as required. Audit actual worldgen usage before deciding whether to port the behavior internally or make the integration optional. Do not assume a Forge 1.20.1 artifact exists.

### NexusLib functionality to replace locally

1. Registry helpers: blocks/items/block items, entities, block entities, sounds, particles, effects, POIs, recipe serializers, structures, features, criteria and creative tabs.
2. Platform detection: Forge `ModList` and `FMLEnvironment`/`FMLLoader` checks.
3. Networking: replace payload helpers with Forge 1.20.1 `SimpleChannel` messages and explicit `FriendlyByteBuf` codecs.
4. Block-family generation: implement only the stairs/slabs/walls/doors/trapdoors/fences/wood families and mineable-tag bookkeeping actually used by Subterrous.
5. Tool actions, dripstone conversions, fluid interactions, fuel registration and resource-pack registration through Forge events and registries.
6. Client rendering: cutout/translucent render-layer assignment, model bake hooks, item property overrides, shader/fog hooks and selected-item tooltip behaviour.
7. Compatibility manager: replace with isolated optional integrations guarded by `ModList`; no general dependency framework is required.
8. Feature replacement and palette/template matrix hooks: port the behavior locally only where Subterrous uses it; otherwise remove dead hooks without changing default world generation.
9. Data components: Minecraft 1.20.1 has no 1.21 item Data Component API. Migrate each used value to namespaced ItemStack NBT (or a Forge capability only where data sharing requires it), with explicit serialization and client/server sync.

The port must not retain `net.hecco.nexuslib` imports in its Forge source set. The original `common/`, `fabric/`, and `neoforge/` trees remain reference material only.


## Non-combat port work in progress

The draft branch `port/noncombat-worldgen-and-foundation` tracks additional Forge 1.20.1 work independently from the verified main baseline. Its current scope is limited to non-combat content.

### Rootwood vegetation

- Forge DeferredRegister entries for rootwood and upside-down rootwood feature types, configured-feature keys and target-version `AbstractTreeGrower` adapters.
- Target-version configured/placed data preserves the source weighted count and the directional environment scan for finding floor or ceiling support.
- Rootwood trunk, four cardinal branch levels, vertical continuations, tertiary branches, fruit and hanging-root generation use the feature context's deterministic random source.
- Root fruit block states, shapes, orientation, growth, bonemeal behaviour and age-gated explosion-decay loot.
- Rootwood rootlet floor/ceiling placement, support validation, bonemeal growth and source-compatible tree-grower selection.
- Existing shared/generated rootwood assets are carried forward rather than replaced with placeholder models.

### Conferva and Moss Setae

- Conferva has a Forge block registration and water-placeable item, with its source loot table and the matching lush-caves world-generation feature.
- Its biome modifier uses the local config-gated Forge serializer and `generation.conferva_can_generate`.
- Moss Setae and Tall Moss Setae use dedicated block classes, source plantable-on tags, source loot behaviour and the shared vegetation assets.
- The bonemeal spread implementation is bounded to 32 placement attempts; it does not use the upstream unbounded retry loop.

### Cave lichen

- Forge registrations for glow isidia and the ochre, rufous, verdant and bice lichen/isidia variants.
- Target-version waterlogged IsidiaBlock and reusable lichen-growth feature/configuration.
- Configured and placed feature data for all five source variants, with block loot tables.
- The plain glow-lichen modifier is converted to Forge `forge:add_features`.
- Colored lichen modifiers use a local Forge `BiomeModifier` serializer with the source temperature ranges: ochre 1.5–5.0, rufous 0.85–1.5, verdant 0.4–0.85 and bice -5–0.4.
- A Forge common config value `generation.colored_lichens_generate` preserves the source `coloredLichensGenerate` switch and defaults to enabled; it requires a world restart.
- Configured/placed features, waterlogged isidia and source-style face-count loot tables are included.

### Glimmering Rosebud and Citrine Rose

- Added Glimmering Rosebud crop states, its Lush Caves configured/placed feature, config-gated Forge biome modifier, support tag, potted variant and loot tables.
- Glimmering Rosebud grows only on budding Citrine/Ametrine blocks, advances through the three source visual stages, and becomes a fully charged Citrine Rose.
- Citrine Rose and its potted form retain the source 0–8 charge state, daylight-based charging, light-level output and the charge-dependent glimmer/bloom particles.
- The source `CitrineRoseBlockEntity` also searches for tagged entities and applies fire damage. That entity-targeting/damage system is deliberately **not ported** in this non-combat branch. Consequently the rose has no entity-targeting radius, ignition/depletion loop or source use-trigger advancement; its charge remains a visual/growth state.
- The potted rose charges independently using the same daylight rules and retains the source potted blockstate/model variants.
- Obtain advancements for the two plant stages are included using the 1.20.1 item-predicate and icon schema.

### Citrine and Ametrine crystal growth

- Registered Citrine and Ametrine base blocks, budding variants, facing/waterlogged crystal buds, and final clusters.
- Budding Citrine advances through small, medium, large and cluster stages; budding Ametrine can grow either vanilla amethyst or Citrine clusters, matching the source growth sequence.
- Ametrine block conversion is gated by the source `buddingAmetrineCanConvert` setting. The target condition applies the setting to both Citrine and vanilla amethyst conversion paths; this avoids the upstream operator-precedence bug that could convert amethyst even when the option was disabled.
- Added the two configured geodes and their placed features with the original layer providers, weighted inner Ametrine composition, crack chances, rarity and height ranges.
- Added the `citrine_shard` item and 1.20.1 loot tables for all ten crystal blocks. Budding blocks remain non-dropping, growth buds require Silk Touch, and the final Citrine Cluster preserves its shard-count/Fortune behaviour.
- Ported 25 crafting and stonecutting recipes for Citrine/Ametrine blocks, chiseled variants, cut blocks, stairs and slabs. Recipe result entries were converted from the 1.21.1 `id` field to the 1.20.1 `item` field.
- Added config-gated Forge biome modifiers for both geode families in Overworld biomes, preserving the source `citrineGeodesCanGenerate` and `ametrineGeodesCanGenerate` switches.
- Existing shared/generated blockstates, models, textures, loot tables and language names are reused.

### Raw materials and basic processing

- Registered standalone `raw_wolfram`, `wolfram_ingot`, `wolfram_nugget`, `marl_ball` and `gray_brick` items. These do not require the optional Caverns & Chasms integration.
- Ported safe crafting, smelting and blasting recipes for raw Wolfram blocks, Wolfram blocks, ingots and nuggets, plus Marl Ball to Gray Brick smelting.
- Ported ore loot with Silk Touch preservation and Fortune-aware Raw Wolfram drops; Raw Wolfram and Wolfram storage blocks drop themselves. Marl drops four Marl Balls without Silk Touch and the block with Silk Touch.
- Added a reduced root mining advancement and the Raw Wolfram obtain advancement. The upstream Throwing Pick criterion is omitted because that item belongs to the excluded weapon/projectile system.
- The upstream recipe that smelts broken Wolfram tools and armour into nuggets is deliberately omitted with combat equipment.

### Geological strata and marl deposits

- Registered Forge biome modifiers for dacite and gabbro in Overworld biomes, shale in Dripstone Caves, and config-gated arkose strata in Dripstone Caves.
- Registered Forge biome modifiers for marl and green marlstone in Lush Caves, marlstone patches on Stony Peaks, and shale on Stony Shore.
- Added the source configured/placed features for dacite, gabbro, shale, arkose strata, marl, green marlstone, and the two marl disk variants.
- The arkose strata feature uses the existing 1.20.1 `StrataOreFeature` implementation and the source's `dripstoneCavesArkoseStrataCanGenerate` setting.
- Marl disks retain separate underwater and deep-ocean placement rules. The ocean disk uses its own configured feature in the Forge target.
- Source geological JSON and the new Forge biome modifiers were parsed and cross-checked for referenced placed-feature IDs. The remaining target biome/feature graph still needs runtime validation in a fresh world.

### Lush Caves azaleas and lilies

- Added the white and yellow azalea block variants, matching leaves and potted blocks, plus pink/white/yellow azalea lilies.
- The lily item preserves the source placement flow for floor blocks and source water. Flower amount and facing variants are retained in configured-feature state providers.
- White and yellow tree growers resolve their own configured features, which use the shared virid trunk and their respective leaf providers.
- The source Perlin-noise selector is registered as a Forge feature. Its configured feature chooses pink, white or yellow azalea patches and a separate selector chooses the three lily colours.
- The source noise seed is a 64-bit value (2585292682354); the Forge port decodes it as a long, avoiding truncation through the source's narrower Codec.INT.
- Config-gated Forge biome modifiers preserve `overhauledLushCavesVegetation` and `azaleaLiliesCanGenerate`. The source temperature-colour selector remains separate.
- Original replaceable-block tags, azalea/lily loot tables, and the existing generated block/item models and textures are included. A source loot-table typo that made white azalea leaves drop yellow leaves was corrected.

### Food, item presentation and configuration

- Golden Root Fruit preserves the source rarity, food values and effects, with shaped recipe, recipe unlock advancement and consumption advancement.
- The dedicated creative tab exposes the currently ported non-combat content.
- Forge common config options preserve the source switches for coloured lichens, Conferva patches, overhauled lush-caves vegetation and azalea lilies.

### Crystal torches

- Ported the six source crystal torch families (amethyst, citrine, quartz, emerald, diamond and lapis) with both standing and wall-mounted block states.
- The Forge implementation uses the 1.20.1 `TorchBlock` constructor with each source gleam particle; wall variants preserve the source support-face checks, direction, collision shapes and custom particle offset.
- Each family uses the original generated blockstates and models from the common generated-assets source, plus the original textures, particles and gem-torch sound events. The Forge resource root deliberately does not shadow those existing generated assets.
- Added one dual-placement `StandingAndWallBlockItem` per family and exposed all six in the dedicated creative tab.
- Ported all six shaped recipes and their recipe-unlock advancements to the 1.20.1 data layout and schema. The recipes retain the original four-torch-plus-gem pattern and yield four matching crystal torches.
- Added Forge-target 1.20.1 block loot tables for both standing and wall variants, preserving the source survives-explosion condition and dropping the matching torch item.
- Runtime placement, support loss, particles, sound, recipe unlocking and drops still need in-game verification.

### Verification state

- Windows GitHub Actions CI #163: `clean build` passed for the current Forge branch after the calibrated daylight detector integration, using Java 17 and Forge 47.4.28. The calibrated daylight detector changes below are newer and await their own validation.
- The JSON resources for azalea selectors, configured/placed features, biome modifiers, tags, glass-bulb variants and crystal torches were parsed before commit.
- 1N0F CI #590 passed the engine build and unit tests, but the extracted generated-Subterrous compiler report records **FAILED: 1,591 diagnostics across 216 Java files**. The workflow's diagnostic-capture step still concluded successfully; that must not be read as a successful generated-mod compile. No generated Forge JAR was produced.
- Since CI #585, the 1N0F profile removed five unsupported `GlobalPos` constructors and one exact `Block MapCodec` field/getter pair. The other 1,591 generated-source errors remain unresolved. The MapCodec rule is limited to reviewed benign block classes and leaves all other subclasses untouched.

## Glass bulb port

- Ported the source glass bulb block behaviour to Forge 1.20.1: directional shape, six facing states, redstone power/lit state, waterlogging, activation and ambient sounds.
- Registered the clear bulb plus all sixteen dye variants through the Forge block/item registry and included them in the Subterrous creative tab.
- Added Forge 1.20.1 data resources for all 17 variants: recipes, recipe-unlock advancements, explosion-aware block loot tables, and the `glass_bulbs` block tag. The dye recipes use the matching vanilla stained-glass ingredient and preserve the source three-bulb output.
- Reused the original generated blockstates, models, item models, textures, sounds and translations from the common resource roots. The generated 1.21.1 data output is converted separately to Forge 1.20.1 recipe, advancement, loot-table and block-tag paths.
- Omitted the source 1.21.1 MapCodec field and `codec()` override because the Forge 1.20.1 target does not use that block codec API.
- Redstone timing, waterlogging, drops and all dye variants still require in-game verification.

## Lucent Glass port

- Added the full Lucent Glass block and pane pair with a shared BlockEntity type, retaining the per-block texture identity.
- Registered the BlockEntity through Forge's DeferredRegister. The generic helper now resolves valid block suppliers inside the deferred factory instead of calling `.get()` before block registration.
- Added an isolated client-only renderer subscriber, so dedicated servers do not load client renderer classes.
- Ported the custom translucent blend layer without reflection. Since its required vanilla state constants are protected in Forge 1.20.1, the access is contained in a small RenderStateShard subclass.
- Added client settings for the additional glow pass (enabled by default) and its render distance (128 blocks by default; configurable from 16 to 256).
- Reused original common generated models, blockstates, textures, and sound assets. Converted the two crafting recipes, two recipe-unlock advancements, and silk-touch loot tables to Forge 1.20.1 paths and predicates.
- The client renderer, visual blending, block culling, and config behaviour still require in-game validation on a client; block entity registration also needs a dedicated-server smoke test.

## Calibrated daylight detector

- Ported the 12-slot time selector and inversion behaviour to Forge 1.20.1's `BaseEntityBlock` and the 1.20.1 `use(..., InteractionHand, ...)` interaction API.
- Added a server-side BlockEntity ticker that refreshes the day-time slot every 200 game ticks; signal strength still accounts for sky brightness and dimension sky-darkening.
- Registered the block and BlockEntity, added it to the dedicated creative tab, and retained the upstream axe mining tag.
- Reused the common resource blockstate, 24 directional/time models, item model and translation. Converted the shaped recipe, recipe-unlock advancement and explosion-aware loot table to 1.20.1 data paths and schema.
- Day/night switching, north/south time selection, inversion, light-level output and saved-world behaviour still need in-game verification.

## Chiseled Amethyst

- Added the missing decorative block using the vanilla Amethyst Block property profile and the existing pickaxe mining category.
- Reused the common generated blockstate, cube model, item model, texture and translation; no duplicate asset overrides were added.
- Ported the source two-slab shaped recipe, recipe-unlock advancement and explosion-aware loot table to Forge 1.20.1 data paths and schema.
- Placement, mining tags, recipe unlock and drop behaviour still need in-game verification.



## Current no-lib target state

The root Forge source set contains local compatibility foundations rather than a NexusLib dependency:

- `STRegistries`: Forge DeferredRegister-backed registry entry points.
- `STBlockFamilyCreator`: local block-family construction and tag bookkeeping.
- `Mineables` and `MinMiningToolTier`: local mining-category metadata.
- `STPlatform`: Forge mod-presence and development-environment checks.
- `STNetwork`: Forge 1.20.1 SimpleChannel wrapper.
- `STItemData`: NBT-backed item data helpers for the pre-Data-Components target.
- `STSounds`, `STParticles`, and `STMath`: local content and utility foundations.

These are infrastructure pieces, not proof that all Subterrous content has been ported. Each copied gameplay class still needs its 1.20.1 API migration, local-library call-site replacement, and build/runtime verification. The original MultiLoader source trees remain references and are not compiled by the root Forge build.

## NexusLib call-site inventory

The first pass through the main common registration classes confirms that the dependency is not a single helper import. The Forge-side compatibility layer will need equivalents for these used API families:

- `NLServices.REGISTRY`: block/item registration, block-without-item registration, entity types, default entity attributes, particles, sounds, recipe serializers, features, structures, structure pieces, POIs, criterion triggers, command argument types, creative tabs and item-group additions.
- `NLServices.PLATFORM`: loaded-mod checks and development-environment checks.
- Block-family helpers: `BlockFamilyCreator`, mining tiers/mineables and public block base classes.
- Interaction registries: tool actions, dripstone conversions and fluid interactions.
- Client integrations: item-model overrides, model-loading hooks and post-process shader registration.
- Other shared systems: command registration, mod compatibility/integration, feature replacement, palette-template-matrix events and selected-item name tags.

This is an initial inventory from the core registration classes, not a claim that every NexusLib call site has already been enumerated. Implement the Forge 1.20.1 compatibility surface from actual call sites; do not copy the incompatible NeoForge 1.21.1 binary into the build.

## Resource handling

- Common and generated **assets** are included for the bootstrap.
- Original 1.21.1 **data** resources are deliberately excluded from the initial runtime build. Port each data folder to the 1.20.1 schema before enabling it.
- The Forge 1.20.1 pack metadata uses pack format 15.
- The original Fabric access widener and NeoForge metadata are not Forge metadata.

## JAR inspection and decompilation

Prefer source code. Decompilation is only a fallback for a dependency whose source is unavailable.

There is no 100% source reconstruction from a JAR: comments, formatting, some local names and source structure are not preserved in bytecode.

For a binary-only dependency:

1. Record its exact version and SHA-256.
2. List and extract it with `jar tf` and `jar xf`.
3. Preserve JSON, metadata, mixin configs and assets separately from class files.
4. Run CFR against the JAR to reconstruct readable Java.
5. Use `javap -p -c -s -v` for ambiguous methods and descriptors.
6. Match mappings to the exact Minecraft and loader version.
7. Compare public signatures and compile the reconstructed code against a matching classpath.
8. Treat the output as reconstructed code, never as the original source.

## Completion checks

- `gradlew clean build` succeeds.
- Client starts with Forge 1.20.1 and Java 17.
- Dedicated server starts without loading client-only classes.
- New worlds generate without codec or registry errors.
- Each biome and feature is tested in a fresh world.
- Block entities, inventories, recipes, redstone and network sync are tested separately.
- `latest.log` is checked for missing registry entries, failed data codecs, mixin failures and classloading errors.
