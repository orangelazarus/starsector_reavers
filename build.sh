#!/bin/bash
# Build script for Reavers mod

echo "Building Reavers mod..."

# Set your Starsector installation directory here
STARSECTOR_DIR="../../../starsector"

# Check if Starsector directory exists
if [ ! -d "$STARSECTOR_DIR" ]; then
    echo "ERROR: Starsector directory not found at $STARSECTOR_DIR"
    echo "Please edit build.sh and set STARSECTOR_DIR to your Starsector installation path"
    exit 1
fi

# Create jars directory if it doesn't exist
mkdir -p jars

# Compile Java sources
echo "Compiling Java sources..."
javac -cp "$STARSECTOR_DIR/starsector-core/starfarer.api.jar:$STARSECTOR_DIR/starsector-core/lwjgl.jar" \
    -d temp_classes \
    -sourcepath src \
    src/data/scripts/*.java \
    src/data/scripts/world/*.java \
    src/data/scripts/world/systems/*.java

if [ $? -ne 0 ]; then
    echo "ERROR: Compilation failed"
    exit 1
fi

# Create JAR
echo "Creating JAR file..."
cd temp_classes
jar -cf ../jars/reavers.jar data/
cd ..

# Clean up
rm -rf temp_classes

echo "Build complete! JAR file created at jars/reavers.jar"
echo ""
echo "To install:"
echo "1. Copy this entire mod folder to your Starsector/mods/ directory"
echo "2. Enable the mod in the Starsector launcher"
echo "3. Start a new game to see the Reaver faction"
