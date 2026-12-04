# Structure and Loot Playbook (Roguelike Scope)

This playbook explains how to:

1. generate new structures,
2. add modern items into loot systems.

It is intentionally scoped to the Roguelike generator for this fork.

## 1) Generate New Structures

## Path: Roguelike room classes

Use this when you need deep procedural integration.

### Flow

1. Add a new room class in:
   - `src/main/java/forge_sandbox/greymerk/roguelike/dungeon/rooms/`
2. Register enum + instantiation mapping in:
   - `src/main/java/forge_sandbox/greymerk/roguelike/dungeon/base/DungeonRoom.java`
3. Add selection weighting in:
   - `src/main/java/forge_sandbox/greymerk/roguelike/dungeon/settings/base/SettingsRooms.java`
4. Validate generation task pipeline:
   - `src/main/java/forge_sandbox/greymerk/roguelike/dungeon/tasks/DungeonTaskRooms.java`
5. Test generation with:
   - `/otd_place roguelike`

## 2) Add New Items to Loot

Roguelike uses `loot_rules` / providers.

### Files

- Settings parser for `loot_rules` and `loot_tables`:
  - `src/main/java/forge_sandbox/greymerk/roguelike/dungeon/settings/DungeonSettings.java`
- Rule execution:
  - `src/main/java/forge_sandbox/greymerk/roguelike/treasure/loot/LootRuleManager.java`
- Item provider factory:
  - `src/main/java/forge_sandbox/greymerk/roguelike/treasure/loot/Loot.java`
- Fallback weighted item parser:
  - `src/main/java/forge_sandbox/greymerk/roguelike/treasure/loot/WeightedRandomLoot.java`

### Practical rule

- Prefer adding/adjusting `loot_rules` in Roguelike settings JSON.
- For brand-new loot behavior types, extend providers in `loot/provider/*` and register in `Loot.get(...)`.

## 3) Safe Validation Sequence

1. Restart or reload config/scripts as needed.
2. Generate Roguelike manually:
   - `/otd_place roguelike`
3. Run:
   - `/otd_audit_registry`
4. Confirm no unknown IDs and no stack traces.
