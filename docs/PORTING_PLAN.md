# Porting plan: Subterrous → Forge 1.20.1

## Current source baseline

- Upstream: https://github.com/Heccology/Subterrous
- Pinned upstream commit: `8c53b2604e15362f45d7ae9cd6544d81493a109e` (2026-12-19)
- Minecraft upstream: 1.21.1
- Upstream Java target: 21
- Upstream NeoForge: 21.1.268
- Upstream Fabric: 0.116.19+1.21.1
- Target: Minecraft 1.20.1, Forge 47.x, Java 17

The upstream tree contains 7,067 files: 386 Java files in `common`, 29 in `neoforge`, and 39 in `fabric`. It is a MultiLoader Gradle project, not a standalone NeoForge source tree.

## Non-negotiable rule: source first, decompile only as a fallback

There is no reliable process that reconstructs the original source code 100% from a JAR. Compilation discards information such as comments, formatting, some local variable names, original file organization, and parts of the source-level structure. A decompiler produces readable Java equivalent to the bytecode as closely as possible, not the exact original source.

For Subterrous, use the Git submodule at `upstream/Subterrous`. Do not decompile the project's own JAR while its source is available.

### JAR inspection / decompilation fallback

Use this only for dependencies or binaries whose source is unavailable.

1. Identify the exact JAR version and runtime target. Record its SHA-256 and keep the original unchanged.
2. List and extract the archive:
   ```powershell
   jar tf .\input.jar > .\jar-contents.txt
   New-Item -ItemType Directory -Force .\work\extracted | Out-Null
   Push-Location .\work\extracted
   jar xf ..\..\input.jar
   Pop-Location
   ```
3. Preserve non-class resources exactly as extracted. Do not treat decompiled classes as replacements for JSON, mixin configs, access wideners/transformers, metadata, or assets.
4. Decompile class files with CFR:
   ```powershell
   java -jar .\tools\cfr.jar .\input.jar --outputdir .\work\decompiled --silent true
   ```
5. Supply the exact dependency classpath when needed. Use mappings that match the binary's Minecraft and loader version before interpreting mapped names. Never guess mappings across versions.
6. For questionable classes, inspect bytecode and descriptors:
   ```powershell
   javap -classpath .\input.jar -p -c -s -v fully.qualified.ClassName
   ```
7. Compare class counts, public/protected signatures, annotations, field descriptors, method descriptors, and resource paths. Compile the reconstructed project against the same compatible API where possible.
8. Mark the result as reconstructed/decompiled. Do not claim source fidelity or 100% recovery.

## Port sequence

### 0. Freeze the baseline

- Keep the upstream submodule pinned; do not edit files inside it.
- Make all port changes in this repository.
- Record the exact source commit used for each port milestone.
- Build a clean Forge 1.20.1 / Java 17 MDK baseline before adding content.

### 1. Create the target build

- Replace the upstream MultiLoader build with one Forge 1.20.1 build.
- Use ForgeGradle and Forge 47.x mappings for Minecraft 1.20.1.
- Remove Fabric Loom and NeoForge ModDev Gradle plugins from the target build.
- Keep the mod id and package namespace stable unless a concrete conflict requires a change.
- Do not carry over Java 21-only syntax or libraries without checking Java 17 compatibility.

### 2. Port shared code in dependency order

Use `common/src/main/java` as the primary source reference. Port in small compilable groups:

1. Constants, utility classes, attributes, components, enums, registries.
2. Blocks, block states, block entities, items, tools, armor, menus and recipes.
3. Entities, AI, attributes, spawn rules and loot.
4. Particles, sounds, renderers, screens, models and client handlers.
5. Commands, compatibility integrations and optional APIs.

Do not bulk-copy the NeoForge module. Its loader code is for NeoForge 1.21.1 and must be translated to Forge 1.20.1 APIs.

### 3. Replace loader integration

Create Forge-specific equivalents for:

- Main mod entry point and client initialization.
- Deferred registries and registry event wiring.
- Common/client/server event subscribers.
- Networking and payload registration.
- Config registration.
- Platform helper implementations.
- Creative tabs, POIs, spawn placement and loot integration.
- Mixin bootstrap/configuration and every injection point.

Use the upstream NeoForge implementation as a behavioral reference and the Fabric implementation as a second reference where the two differ. Check each API against Forge 1.20.1 rather than assuming NeoForge and Forge are interchangeable.

### 4. Port world generation and data

- Port dimension/biome/placed-feature/configured-feature registrations.
- Translate NeoForge biome modifiers to the Forge 1.20.1 biome-modifier and datapack mechanisms.
- Check configured and placed feature codecs, carvers, noise settings, placement modifiers, spawn settings and biome tags.
- Port structures and structure sets if present.
- Validate every resource JSON against Minecraft 1.20.1's data-pack format.
- Preserve registry names and references where possible; update only incompatible schemas.

### 5. Resolve dependencies

The upstream build declares NexusLib `1.2.3`, optional JEI compile-time integration, Sodium compatibility hooks, Mixin `0.8.5`, and MixinExtras `0.3.5`. These are not proof that compatible Forge 1.20.1 artifacts exist.

For every dependency:
- Find a real Forge 1.20.1 artifact with a compatible API.
- If none exists, port or replace only the used API surface.
- Keep optional integrations isolated so the base mod can compile without them.
- Never silently substitute a different library version.

### 6. Port client rendering and effects

Check render layers/types, particles, custom block/entity renderers, item model hooks, screen rendering, shader/light hooks and mixins individually. A class compiling does not prove that its rendering behavior is correct.

### 7. Verify in layers

After each group:

1. Compile.
2. Launch a Forge 1.20.1 client.
3. Launch a dedicated server.
4. Test registries and world loading.
5. Create fresh worlds and inspect each biome and feature.
6. Test block/entity interactions, redstone behavior, inventory/menu flows, loot and networking.
7. Inspect latest.log for missing registries, codec failures, mixin failures and client/server classloading errors.

Do not call the port complete because it compiles. World generation, dedicated-server startup and gameplay behavior require separate checks.

## Initial high-risk areas

Based on the source layout and declared dependencies, audit these early:

- Worldgen and NeoForge biome modifiers.
- Loader entry points and platform helpers.
- Mixins touching light, item stacks, rendering, pistons and game mode.
- Data components and any 1.20.5+ APIs (these do not exist in the same form in 1.20.1).
- NexusLib compatibility.
- Dynamic registries and generated resources.

## License and redistribution note

The upstream README explicitly asks that unofficial ports not be publicly released and disallows reuse of Subterrous models/textures in separate projects. This repository is intended for personal compatibility work. Keep upstream files in the submodule; do not copy or redistribute upstream assets or a built port without the author's permission.
