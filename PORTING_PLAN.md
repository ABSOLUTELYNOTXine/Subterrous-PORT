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

## Dependency blockers

- **NexusLib:** upstream currently publishes 1.21/1.21.1 builds for Fabric and NeoForge, not a Forge 1.20.1 artifact. Do not add the 1.21.1 JAR to this build. Audit the actual Subterrous call sites, then port only the required library APIs into a local compatibility package or replace them with small Forge-native helpers.
- **Lithostitched:** it is declared as a required NeoForge-side dependency in the original metadata. Verify whether its required behavior is used by Subterrous and whether a Forge 1.20.1 equivalent exists before adding a dependency.
- JEI and Sodium integrations are optional. They must not prevent the base mod from compiling or launching without those mods.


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
