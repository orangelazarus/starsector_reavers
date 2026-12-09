# Quick Start Guide

## Building the Mod

### Step 1: Set Your Starsector Path

**Linux/Mac:**
```bash
# Edit build.sh
nano build.sh

# Change this line to your Starsector installation:
STARSECTOR_DIR="../../../starsector"
```

**Windows:**
```batch
REM Edit build.bat
notepad build.bat

REM Change this line to your Starsector installation:
set STARSECTOR_DIR=..\..\..\starsector
```

### Step 2: Build

**Linux/Mac:**
```bash
./build.sh
```

**Windows:**
```batch
build.bat
```

### Step 3: Install

1. Copy the entire `starsector_reavers` folder to `[Starsector]/mods/`
2. Optional: Rename to just `reavers`

### Step 4: Add Graphics (Temporary)

Until you have custom graphics:

```bash
cd graphics/factions/reavers/

# Create simple placeholder (Linux/Mac with ImageMagick):
convert -size 128x128 xc:"rgb(255,50,50)" -gravity center \
  -pointsize 24 -annotate +0+0 "REAVER" logo_reavers.png
cp logo_reavers.png crest_reavers.png

# OR manually create 128x128 red squares with any image editor
```

**Windows:** Use Paint or any image editor to create 128x128 red images.

### Step 5: Enable and Play

1. Launch Starsector
2. Go to Mods tab
3. Check "Reavers - Terror from the Black"
4. Save
5. **Start a NEW game** (required for new factions/systems)

## Testing the Mod

### Finding Reavers

**Method 1: Debris Field Ambush**
- Start a new game
- Find any debris field in explored systems
- Fly into or near the debris field
- Wait ~30-60 seconds
- Reavers should spawn and attack

**Method 2: Visit Home System**
- Open star map
- Use console commands (if enabled): `tp corpse shroud`
- Or navigate to coordinates (20000, 20000)
- Enter the system
- Multiple Reaver patrols will be present

### Console Commands for Testing

If you have Console Commands mod installed:

```
# Teleport to Reaver home system
tp corpse shroud

# Spawn a Reaver fleet nearby
nex_spawnFleet reavers 30

# Make yourself stronger for testing
god

# Add reputation (will still attack - they hate everyone)
setrelation reavers player 100
```

## Troubleshooting

### Mod doesn't appear in launcher
- Check that `mod_info.json` exists in the mod folder
- Check that `jars/reavers.jar` was created by build script
- Verify Starsector version is 0.98a-RC8 or later

### Compilation errors
- Verify JDK 8+ is installed: `java -version` and `javac -version`
- Check that STARSECTOR_DIR path is correct
- Ensure Starsector installation has `starsector-core/starfarer.api.jar`

### Reavers don't spawn in debris fields
- Must start a NEW game after enabling mod
- Spawning is chance-based (10% per check every 5-10 seconds)
- Only spawns when player is within ~500 units of debris field edge
- Won't spawn if Reavers already nearby

### Can't find Corpse Shroud system
- Must start a NEW game
- System is at far edge: (20000, 20000)
- May need to explore to discover it
- Use sensor upgrades or surveying ships

### Graphics missing
- See `graphics/factions/reavers/GRAPHICS_README.txt`
- Mod will run without graphics but won't look great
- Use placeholders from base game as temporary solution

## Next Steps

1. **Test the debris field ambushes** - Most important feature
2. **Visit Corpse Shroud system** - Check home system generation
3. **Try combat** - Verify Reaver fleets are properly equipped
4. **Create custom graphics** - Replace placeholders
5. **Balance testing** - Adjust spawn rates, fleet strength

## Making Changes

After modifying Java files:
1. Run build script again
2. Restart Starsector completely (close and reopen)
3. Load your save or start new game if needed

After modifying data files (.csv, .faction, etc.):
1. Usually just restart Starsector
2. Some changes may require new game

## Performance Tips

If Reaver spawns cause lag:
- Edit `ReaversDebrisSpawnPlugin.java`
- Change `checkInterval = new IntervalUtil(5f, 10f)` to higher values like `(10f, 20f)`
- Reduce spawn chance from `0.1f` to `0.05f`
- Rebuild mod

## Share Your Mod

When ready to share:
1. Create custom graphics
2. Test thoroughly
3. Update README with screenshots
4. Host on Starsector forums or GitHub
5. Update `reavers.version` with proper URLs
