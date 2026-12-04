# Generator Architecture

This page gives a practical map of dungeon generator families in this repository.

## Maintenance Scope

For this fork, active development scope is intentionally limited to **Roguelike**.
Other generator families are documented for context but are currently out of scope for new feature work.

## Entry Point

- Generator dispatch is wired in `otd/world/DungeonTask.java`.
- Each `DungeonType` is mapped to one populator implementation.

## Generator Families

- `Roguelike`
  - Main codebase: `forge_sandbox/greymerk/roguelike`
  - Async wrapper: `otd/lib/async/AsyncRoguelikeDungeon.java`
  - Most complex pipeline in this repository.
- `Doomlike`
  - Main codebase: `forge_sandbox/jaredbgreat/dldungeons`
  - Populator wrapper: `otd/populator/DoomlikePopulator.java`
- `Smoofy (DungeonMaze)`
  - Main codebase: `otd/dungeon/dungeonmaze`
- `Draylar`
  - Main codebase: `otd/dungeon/draylar`
  - Resource-driven JSON tower layouts
- `BattleTower`
  - Main codebase: `otd/dungeon/battletower`
- `Aether`, `AntMan`, `Lich`, `Castle`
  - Additional imported generator families from legacy mod ecosystems

## Complexity Snapshot (approximate)

Measured from `src/main/java`:

- Roguelike: `360` Java files, `~32625` LOC
- Doomlike: `64` files, `~10676` LOC
- Smoofy: `50` files, `~8432` LOC
- Draylar: `3` files, `~729` LOC

Conclusion: **Roguelike is the deepest generator implementation** and should be treated as the primary integration surface for advanced structure evolution.
