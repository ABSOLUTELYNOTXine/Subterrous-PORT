# Subterrous Forge 1.20.1

No-Lib compatibility port targeting:

- Minecraft 1.20.1
- Minecraft Forge 47.4.28
- Java 17
- NexusLib: not used

## Layout

The original 1.21.1 MultiLoader source remains as reference material:

- `common/` — shared 1.21.1 source
- `neoforge/` — NeoForge 1.21.1 adapter
- `fabric/` — Fabric 1.21.1 adapter

The active Forge 1.20.1 code is in `src/main/java` and `src/main/resources`. Reference modules are not compiled as part of the root Forge build.

## Build

Windows:

```powershell
.\gradlew.bat clean build
.\gradlew.bat runClient
.\gradlew.bat runServer
```

## Verified baseline

GitHub Actions Build #61 passed on Windows 2022 with Java 17 and Forge 47.4.28. The current compiled scope is the No-Lib foundation and the initial decorative/resource block families.

This is not a complete or playable Subterrous port yet. World generation, custom block entities, item/entity catalogs, redstone devices, client effects and other gameplay systems remain to be ported. See [PORTING_PLAN.md](PORTING_PLAN.md).

The current port pass focuses on non-combat content; weapon/projectile systems and explosive gameplay are excluded.
