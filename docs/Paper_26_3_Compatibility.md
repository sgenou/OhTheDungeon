# Paper 26.3 Compatibility Notes

This document tracks the compatibility work required to run this fork on modern Paper.

## Target

- Server: Paper `1.21.11` (protocol family `26.3`)
- Java runtime for server: `25`
- Build target: Java `21` bytecode

## Key Migration Points

1. Keep the final plugin artifact compatible with Paper runtime classes.
2. Keep shaded dependencies in the packaged JAR.
3. Use resilient parsing for modern registry IDs (`minecraft:*`) for materials and entities.

## Runtime Validation Checklist

1. Build:
   - `mvn -DskipTests clean package`
2. Deploy JAR to `plugins/`.
3. Boot Paper and validate:
   - plugin enables successfully
   - no `NoClassDefFoundError` during startup
   - `/otd_audit_registry` returns `unknown=0`

## Known Good Baseline

- Plugin loads on Paper `26.3-273`
- Registry audit reports:
  - `materials=1003`
  - `entities=87`
  - `potions=9`
  - `unknown=0`
