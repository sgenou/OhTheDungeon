# Roguelike Class Mapping (Local Fork vs Upstream Lineage)

This document maps the local Roguelike package layout to the expected upstream lineage naming.

## Mapping Rule

- Local fork namespace:
  - `forge_sandbox.greymerk.roguelike.*`
- Upstream lineage namespace (expected):
  - `greymerk.roguelike.*`

In most cases, class names are preserved and only the package prefix changed for embedding.

## Core Mapping Table

| Local class/package | Upstream lineage equivalent |
|---|---|
| `forge_sandbox.greymerk.roguelike.dungeon.Dungeon` | `greymerk.roguelike.dungeon.Dungeon` |
| `forge_sandbox.greymerk.roguelike.dungeon.settings.DungeonSettings` | `greymerk.roguelike.dungeon.settings.DungeonSettings` |
| `forge_sandbox.greymerk.roguelike.dungeon.settings.SettingsResolver` | `greymerk.roguelike.dungeon.settings.SettingsResolver` |
| `forge_sandbox.greymerk.roguelike.dungeon.base.DungeonRoom` | `greymerk.roguelike.dungeon.base.DungeonRoom` |
| `forge_sandbox.greymerk.roguelike.dungeon.tasks.*` | `greymerk.roguelike.dungeon.tasks.*` |
| `forge_sandbox.greymerk.roguelike.treasure.loot.*` | `greymerk.roguelike.treasure.loot.*` |
| `forge_sandbox.greymerk.roguelike.monster.*` | `greymerk.roguelike.monster.*` |
| `forge_sandbox.greymerk.roguelike.theme.*` | `greymerk.roguelike.theme.*` |
| `forge_sandbox.greymerk.roguelike.worldgen.*` | `greymerk.roguelike.worldgen.*` |

## Notable Local Integration Layer

These are local wrappers/adapters around the embedded Roguelike core:

- `otd/lib/async/AsyncRoguelikeDungeon.java`
- `otd/populator/RoguelikePopulator.java`

They are fork-specific integration surfaces, not direct upstream copies.

## Local Historical Anchors

- `9d8e958` (`8.0`): early import snapshot in this repository
- `a6085ea` (`18_Summer_Vacation`): large structural migration/reorganization

Because of snapshot-based imports, full upstream commit granularity is not fully retained in this fork.
