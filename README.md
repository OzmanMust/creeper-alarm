# CreeperAlarm

A tiny Fabric mod for Minecraft Java Edition 26.3.

Every online player gets a creeper spawned at their position every 30 seconds.
The creeper is set to target that player immediately.

## Requirements

- Minecraft Java Edition 26.3
- Fabric Loader 0.20.1 or newer
- Fabric API 0.166.0+26.3 or compatible
- Java 25 JDK
- Gradle 9.8 or newer

## Build

From this project directory, run:

```bash
gradle build
```

The mod JAR will be created in `build/libs/`.

## Install

Put the built `creeperalarm-1.0.0.jar` into your Minecraft instance's `mods` folder.
Install Fabric API in the same instance.

## Notes

- The timer runs on server ticks, so it pauses when the integrated server is paused.
- In multiplayer, the mod must be installed on the server. It works for every online player.
- Back up worlds before testing gameplay mods.
