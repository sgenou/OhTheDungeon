# Roguelike Provenance and History

This note tracks where the Roguelike generator code appears to come from and what history is preserved in this repository.

## What We Can Confirm in This Repository

- The local Roguelike code lives under:
  - `src/main/java/forge_sandbox/greymerk/roguelike/`
- File-level history in this repository starts with:
  - commit `9d8e958` (`8.0`) for the original import snapshot
  - commit `a6085ea` (`18_Summer_Vacation`) for major repository restructuring
- This means the full upstream commit-by-commit history is **not fully preserved** here.

## Upstream Project (Likely Origin)

The package naming and class structure strongly match Greymerk's Roguelike Dungeons project:

- https://github.com/Greymerk/minecraft-roguelike

Examples of matching fingerprints:

- `DungeonRoom` enum naming patterns (`PYRAMIDSPAWNER`, `PYRAMIDCORNER`, etc.)
- `greymerk/roguelike` package lineage (adapted here to `forge_sandbox.greymerk.roguelike`)

## Practical Workflow to Investigate Upstream History

1. Browse upstream tags and commit history around the matching classes.
2. Compare key classes side-by-side:
   - room catalog
   - settings resolver
   - task pipeline
3. Port changes in small, reviewable commits into this fork.

## Useful Local Commands

```bash
# full local history for one roguelike file in this fork
git --no-pager log --follow -- src/main/java/forge_sandbox/greymerk/roguelike/dungeon/base/DungeonRoom.java

# inspect import/restructure commits
git --no-pager show --name-status 9d8e958
git --no-pager show --name-status a6085ea
```
