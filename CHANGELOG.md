# Changelog

All notable changes to the Reavers mod will be documented in this file.

## [1.0.0] - 2026-12-08

### Fixed
- Code now compiles against the Starsector 0.98a API (debris fields, mod plugin, ambush script)
- Faction is registered in `data/world/factions/factions.csv` so it actually loads
- Faction uses vanilla pirate crest/logo and portraits instead of missing images
- Replaced nonexistent ship variants (hound, valkyrie, hammerhead) and invalid music IDs

## [1.0.0-draft] - 2026-03-07

### Added
- Initial release of Reavers mod
- Reaver faction based on Firefly/Serenity universe
- Hostile-to-all faction behavior
- Debris field ambush mechanics
  - Reavers spawn inside debris fields
  - 10% chance per check when player is near debris
  - Fleets immediately pursue player
- Corpse Shroud home system
  - Miranda Prime dead world
  - Multiple massive debris fields
  - Derelict stations
  - Constant Reaver patrols (3-5 fleets)
- Reaver fleet compositions
  - Uses low-tech and midline hulls
  - Aggressive officer skills
  - Savage ship names
- Faction files and configuration
  - reavers.faction with full ship roles
  - factions.csv entry
  - Ship name list (30 savage names)
  - Custom descriptions for Miranda Prime
- Build system
  - build.sh for Linux/Mac
  - build.bat for Windows
- Documentation
  - Comprehensive README.md
  - Graphics setup guides
  - Portrait setup guides

### Known Issues
- Placeholder graphics need replacement
- No custom Reaver ship skins yet
- Uses vanilla ship hulls only

### Planned Features
- Custom Reaver ship skins with corpse decorations
- Unique Reaver capital ship
- More varied spawn mechanics
- Special weapons/hullmods
- Boarding mechanics
- Custom sound effects
