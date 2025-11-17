## EntityX

A lightweight optimization plugin for managing entities in Minecraft.

**Project metadata**

* Name: EntityX
* Version: 1.0.0
* Main: `com.yuuki.plugin.EntityX`
* Bukkit API version: 1.21
* Author: Yuuki

## Overview

EntityX currently focuses on efficiently stacking nearby identical item entities and updating their visible custom name to reflect the stack size (e.g., `16x Diamond`). This helps reduce entity clutter and makes item stacks clearer for players.

While its current scope is limited to item stacking, the plugin may be expanded in the future to handle additional entity-related optimizations, though no specific plans are guaranteed.

## Requirements

* A Minecraft server compatible with Bukkit/Spigot/Paper using API version 1.21
* Java JDK 21 (required to build the project)
* Gradle (the project includes a Gradle wrapper for building)

## Build

From the project root, build the plugin JAR using the Gradle wrapper:

```bash
./gradlew clean build
```

Then copy the produced JAR from `build/libs/` into your server's `plugins/` folder and start the server.

**Notes**

* Main class: `com.yuuki.plugin.EntityX` (see `src/main/resources/plugin.yml` for full metadata)
* Licensed under the MIT License.