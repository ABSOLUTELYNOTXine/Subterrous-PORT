# Subterrous Forge 1.20.1 Port

Personal compatibility port of [Subterrous](https://github.com/Heccology/Subterrous) for Minecraft 1.20.1 Forge.

## Upstream source

The original project is linked as a Git submodule at `upstream/Subterrous`, pinned to:

- Repository: https://github.com/Heccology/Subterrous
- Commit: `8c53b2604e15362f45d7ae9cd6544d81493a109e`
- Upstream layout: `common/`, `fabric/`, `neoforge/`

Clone with the upstream source:

```bash
git clone --recurse-submodules https://github.com/ABSOLUTELYNOTXine/Subterrous-PORT.git
```

If already cloned:

```bash
git submodule update --init --recursive
```

## Target

- Minecraft: 1.20.1
- Loader: Forge
- Java: 17

## Porting status

Initial repository setup only. No ported code or successful build is claimed yet.

See [PORTING_PLAN.md](docs/PORTING_PLAN.md) for the source-first porting workflow and JAR inspection/decompilation fallback.

## Attribution and assets

Subterrous is authored by Hecco and contributors. The upstream repository and its asset restrictions remain authoritative. The upstream README asks that unofficial ports not be publicly released. This repository is for personal compatibility work; do not redistribute upstream assets or a ported build without the author's permission.

Upstream: https://github.com/Heccology/Subterrous
