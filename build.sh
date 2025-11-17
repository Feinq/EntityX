#!/usr/bin/env bash

# Set your project and server paths
PLUGIN_PROJECT_PATH="$HOME/mcserv/EntityX"
MC_SERVER_PATH="$HOME/mcserv/"

# Go to the plugin project
cd "$PLUGIN_PROJECT_PATH" || exit 1

# Build the plugin
echo "Building plugin..."
./gradlew build || { echo "Build failed!"; exit 1; }

# Find the built JAR (usually in build/libs)
JAR_FILE=$(find build/libs -name "*.jar" | head -n 1)

if [ ! -f "$JAR_FILE" ]; then
    echo "Could not find built JAR!"
    exit 1
fi

# Copy the JAR to the server plugins folder
echo "Copying $JAR_FILE to server plugins folder..."
cp "$JAR_FILE" "$MC_SERVER_PATH/plugins/" || { echo "Copy failed!"; exit 1; }

echo "Plugin deployed successfully!"

echo "Done."