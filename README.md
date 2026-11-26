# String Duper Fix

A lightweight, dependency-free Fabric mod that restores the classic tripwire string duplication mechanic (patched in vanilla 1.21.2 under MC-59471 / MC-129055).

## Downloads / Supported Versions

| File | Minecraft Versions | Fabric Loader | Java |
| --- | --- | --- | --- |
| `string-duper-fix-<ver>+mc26.1-26.3.jar` | `26.1` – `26.3` (`26.x`) | `>=0.18.0` | `>=25` |
| `string-duper-fix-<ver>+mc1.21.2-1.21.11.jar` | `1.21.2` – `1.21.11` | `>=0.16.9` | `>=21` |

- **Fabric API**: Not required.
- **Environment**: Client & Server (server-side only works for vanilla clients as well).

## How It Works

Uses a Mixin on `TripWireHookBlock#calculateState` (`TripWireHookBlockMixin`) to bypass the post-1.21.2 `Blocks.TRIPWIRE` / `Blocks.TRIPWIRE_HOOK` check when syncing `ATTACHED` states along the tripwire line, allowing destroyed tripwire blocks (via shears or flowing water) to be re-placed as in pre-1.21.2 versions.

## Project Structure

- `mc26/` — Non-obfuscated build targeting Minecraft `26.1+`
- `mc1_21/` — Intermediary-remapped build targeting Minecraft `1.21.2` – `1.21.11`

## Building from Source

```bash
./gradlew build collectJars
```

On Windows:

```powershell
.\gradlew.bat build collectJars
```

Both compiled JARs will be collected into `build/libs/`.

## License

This project is licensed under the [MIT License](LICENSE).
