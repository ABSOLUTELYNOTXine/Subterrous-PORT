# Subterrous Forge 1.20.1

In-progress Forge compatibility port targeting:

- Minecraft 1.20.1
- Minecraft Forge 47.4.28
- Java 17

## Layout

The original 1.21.1 MultiLoader project is retained as a reference:

- `common/` — shared source
- `neoforge/` — NeoForge source
- `fabric/` — Fabric source

The Forge 1.20.1 implementation is being built in `src/main/java` and `src/main/resources`. Original reference modules are not compiled as Forge code.

## Build

Windows:

```powershell
.\gradlew.bat build
.\gradlew.bat runClient
.\gradlew.bat runServer
```

## Port status

The ForgeGradle bootstrap and mod entry point are in place. Gameplay code has not yet been ported. See [PORTING_PLAN.md](PORTING_PLAN.md) for the compatibility map and port order.

This repository is a development workspace, not a completed mod release.
