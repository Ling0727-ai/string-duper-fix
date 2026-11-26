# String Duper Fix

A lightweight, dependency-free Fabric mod for **Minecraft 26.1.2** that restores the classic tripwire string duplication mechanic (patched in vanilla 1.21.2 under MC-59471 / MC-129055).

## Requirements

- **Minecraft**: `26.1.2`
- **Mod Loader**: Fabric Loader `>=0.18.0`
- **Java**: `25+`
- **Fabric API**: Not required

## How It Works

Uses a Mixin on `TripWireHookBlock#calculateState` (`TripWireHookBlockMixin`) to bypass the post-1.21.2 `Blocks.TRIPWIRE` / `Blocks.TRIPWIRE_HOOK` state check when syncing `ATTACHED` states along the tripwire line, allowing destroyed tripwire blocks (via shears or flowing water) to be re-placed as in pre-1.21.2 versions.

## Building from Source

```bash
./gradlew build
```

On Windows:

```powershell
.\gradlew.bat build
```

The compiled JAR will be output to `build/libs/string-duper-fix-<version>.jar`.

## License

This project is licensed under the [MIT License](LICENSE).
