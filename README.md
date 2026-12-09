# Reavers - Terror from the Black

A Starsector mod that adds the Reavers from the Firefly/Serenity universe as a hostile faction.

## Overview

The Reavers are savage space cannibals who lurk in debris fields throughout the Sector, ambushing unsuspecting travelers. Driven by insane aggression and barbaric instincts, they attack without warning or mercy. Their ships are decorated with the remains of their victims, and they engage in self-mutilation and savage behavior.

## Features

### Reaver Behavior
- **Hostile to everyone**: Reavers attack all factions on sight
- **Debris field ambushes**: Reaver fleets spawn inside debris fields and attack players who venture too close
- **Aggressive AI**: Reavers are extremely aggressive with maximum pursuit behavior
- **No diplomacy**: Cannot negotiate or improve relations with Reavers

### Reaver Home System: Corpse Shroud
- A nightmare star system orbiting a dying red giant
- **Miranda Prime**: A dead, bombarded world that serves as the Reaver lair
- Multiple massive debris fields filled with wreckage
- Derelict stations and habitats
- Constant Reaver patrols throughout the system
- Located at the far edge of the Sector

### Fleet Composition
Reavers use stolen and salvaged ships from various factions:
- Prefer low-tech and midline hulls
- Heavy weaponry focused on ballistics and missiles
- Aggressive loadouts optimized for close combat
- Ships named with savage, brutal themes (e.g., "Deathtrap", "Bloodletter", "Corpsemaker")

## Installation

### Prerequisites
- Starsector 0.98a-RC8 or later
- Java Development Kit (JDK) 8 or later (for building from source)

### Option 1: Build from Source

1. **Edit the build script**:
   - Open `build.sh` (Linux/Mac) or `build.bat` (Windows)
   - Set `STARSECTOR_DIR` to point to your Starsector installation directory

2. **Run the build script**:
   - Linux/Mac: `./build.sh`
   - Windows: Double-click `build.bat`

3. **Install the mod**:
   - Copy the entire `starsector_reavers` folder to your `Starsector/mods/` directory
   - Rename it to just `reavers` (optional, for cleaner folder name)

4. **Enable in launcher**:
   - Start the Starsector Launcher
   - Go to the "Mods" tab
   - Check the box next to "Reavers - Terror from the Black"
   - Click "Save"

5. **Start a new game** to see the Reaver faction and their home system

### Option 2: Manual Installation

If you already have a pre-built JAR file:

1. Copy the entire mod folder to `Starsector/mods/`
2. Make sure `jars/reavers.jar` exists
3. Enable the mod in the Starsector launcher
4. Start a new game

## Graphics Setup

The mod requires faction graphics that are currently placeholders. To set up graphics:

### Quick Setup (Temporary)
1. Navigate to `graphics/factions/reavers/`
2. Read `GRAPHICS_README.txt` for instructions
3. Copy placeholder graphics from another faction and recolor them red

### Full Setup (Custom Graphics)
1. Create or commission:
   - `logo_reavers.png` (128x128) - Blood-red skull or savage emblem
   - `crest_reavers.png` (128x128) - Faction crest
2. Place in `graphics/factions/reavers/`

### Portrait Setup (Optional)
1. Navigate to `data/world/factions/reavers_portraits/`
2. Read `PORTRAITS_README.txt` for instructions
3. Add custom portrait images (128x128 PNG files)

## Gameplay Tips

### Surviving Reaver Encounters
- **Avoid debris fields** when possible, especially with weak fleets
- **Watch your sensors**: Reavers can appear suddenly when you enter debris fields
- **Be prepared**: Always have emergency burn fuel ready to escape
- **Travel in strength**: Reaver ambushes can be overwhelming for small fleets
- **No negotiation**: You cannot bribe or talk your way out - fight or flee

### Finding the Reaver Home System
- Look for "Corpse Shroud" in unexplored space at the sector's edge
- Coordinates: (20000, 20000) from galactic center
- **Warning**: The system is extremely dangerous with constant Reaver patrols
- Contains valuable salvage, but at great risk

### Lore Integration
The Reavers in this mod are inspired by the Firefly/Serenity universe:
- Created by exposure to the Pax behavioral modifier
- Represent 0.1% who had adverse reactions to the pacification chemical
- Driven by primal aggression and savage instincts
- Self-mutilating and cannibalistic
- Highly intelligent but completely insane

## Mod Structure

```
starsector_reavers/
├── mod_info.json                 # Mod configuration
├── build.sh / build.bat          # Build scripts
├── data/
│   ├── config/
│   │   └── factions.csv          # Faction registry
│   ├── world/
│   │   └── factions/
│   │       ├── reavers.faction   # Faction definition
│   │       └── reavers_names.txt # Ship names
│   └── strings/
│       └── descriptions.csv      # Planet descriptions
├── src/
│   └── data/scripts/
│       ├── ReaversModPlugin.java         # Main mod plugin
│       ├── ReaversDebrisSpawnPlugin.java # Debris field spawning
│       └── world/
│           ├── ReaversSectorGen.java     # Sector generator
│           └── systems/
│               ├── ReaverHomeSystem.java      # Home system
│               └── ReaverFleetSpawnScript.java # Fleet spawning
└── graphics/
    └── factions/reavers/         # Faction graphics (placeholders)
```

## Compatibility

- **Compatible** with most faction mods
- **Compatible** with most ship pack mods (Reavers will use any ships they have access to)
- **May conflict** with mods that heavily modify debris field mechanics
- **Requires new game** to generate the Reaver home system

## Known Issues

- Placeholder graphics need to be replaced with custom art
- Reavers currently use vanilla ship hulls (no custom ships yet)
- No unique Reaver ship skins with corpse decorations (planned feature)

## Future Plans

- Custom Reaver ship skins with blood stains and corpse decorations
- Unique Reaver capital ship
- More varied debris field spawn mechanics
- Additional Reaver systems or hidden bases
- Special Reaver weapons or hullmods
- Reaver boarding mechanics
- Custom sound effects (screams, savage communications)

## Credits

- **Based on**: Firefly/Serenity universe by Joss Whedon
- **Created for**: Starsector by Fractal Softworks
- **Mod Author**: Chewbaccabra

## Version History

### Version 1.0.0
- Initial release
- Reaver faction with aggressive behavior
- Debris field ambush mechanics
- Corpse Shroud home system
- Basic fleet compositions

## Sources & References

- [Reaver (Firefly) - Wikipedia](https://en.wikipedia.org/wiki/Reaver_(Firefly))
- [Firefly Database - Reavers](https://firefly.fandom.com/wiki/Reaver)
- [Starsector Modding Wiki](https://starsector.wiki.gg/wiki/Modding)
- [Creating a Custom Faction](https://starsector.wiki.gg/wiki/Creating_a_Custom_Faction)

## License

This is a fan-made mod for Starsector. The Firefly/Serenity universe and the Reavers are property of Joss Whedon and 20th Century Fox. This mod is not for commercial use.

## Support

For bugs, suggestions, or questions:
- Check the Known Issues section
- Review the Gameplay Tips for common problems
- Ensure you're running the correct Starsector version (0.98a-RC8+)
