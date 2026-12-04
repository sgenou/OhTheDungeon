# Roguelike Room Extension Guide

This guide explains how Roguelike rooms are stored and how to add new ones safely.

## How Room Definitions Are Stored

There are two layers:

1. **Code-defined room classes**
   - Room catalog enum and mapping live in:
     - `forge_sandbox/greymerk/roguelike/dungeon/base/DungeonRoom.java`
   - Each enum entry maps to a concrete room class in:
     - `forge_sandbox/greymerk/roguelike/dungeon/rooms/`

2. **Settings-driven selection and weighting**
   - Built-in room weighting by level is configured in:
     - `forge_sandbox/greymerk/roguelike/dungeon/settings/base/SettingsRooms.java`
   - Custom JSON settings are loaded from plugin data folder:
     - `plugins/Oh_the_dungeons_youll_go/forge_sandbox/roguelike/settings`
   - Resolver logic (inheritance + inclusives):
     - `forge_sandbox/greymerk/roguelike/dungeon/settings/SettingsResolver.java`

## Runtime Execution Pipeline

Roguelike generation runs as a staged task pipeline:

- layout
- encase
- tunnels
- rooms
- segments
- links
- tower
- filters
- loot
- after

Task registry:
- `forge_sandbox/greymerk/roguelike/dungeon/tasks/DungeonTaskRegistry.java`

Async entry point:
- `otd/lib/async/AsyncRoguelikeDungeon.java`

## Adding a New Room (Minimal Pattern)

1. Add a new room class in `.../dungeon/rooms/`.
2. Add a new enum entry in `DungeonRoom`.
3. Map enum entry to the new class in `DungeonRoom#getInstance`.
4. Add weighting in `SettingsRooms` (or in custom JSON settings).
5. Test generation and check logs for errors.
6. Run `/otd_audit_registry` and verify no unknown IDs.

## Adding New Modern Blocks

- Use modern Bukkit material names (`minecraft:*` compatible naming).
- Prefer extending existing room logic incrementally (small diffs).
- Validate by generating chunks in a clean test world before broader rollout.
