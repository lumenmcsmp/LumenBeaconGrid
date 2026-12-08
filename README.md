# LumenBeaconGrid

![LumenBeaconGrid](docs/thumbnail.png)

**Report issues to:** https://github.com/lumenmcsmp/LumenBeaconGrid/issues

A small client-side overlay for planning beacon placement for Minecraft 26.3 (Fabric, Java 25).
It draws a grid of beacon cells on the ground, marks where each beacon goes, and tints the cell
you are standing in. The radius is configurable, so it works for non-vanilla ranges.

A beacon with radius `r` covers `2r + 1` blocks per axis, so beacons placed `2r + 1` apart tile
the plane with no gaps and no overlap. Vanilla level 4 is `r = 50`, spacing 101.

**Requires [LumenUI](https://github.com/lumenmcsmp/LumenUI)** (shared GUI library) next to this mod in `mods/`. To build from source, put `lumenui-<version>+26.3.jar` (built from the LumenUI repo) in `libs/`.

## Use

Open the settings from Mod Menu, or bind **Open settings** in Controls. Bind **Toggle grid overlay** there too. Keybinds are now unbound by default; assign them in Controls.

1. Set the **beacon radius** (vanilla: 20, 30, 40, 50). The spacing is shown next to it.
2. Stand where one beacon goes and press **Beacon at my feet**, or type the X and Z.
3. Follow the markers.

To cover a known rectangle with the fewest beacons, enter two corners and press **Cover this
area**. It centres the grid on the area and shows the beacon count.

The language (English or Spanish) is a button at the bottom of the settings. Everything is also in `config/lumenbeacongrid.json`. Mod Menu is optional.

## Renamed from BeaconGrid (0.3.0)

The mod id is now `lumenbeacongrid` and it needs LumenUI 0.3.0 (was LeivurUI). On first start `config/beacongrid.json` is copied to `config/lumenbeacongrid.json` (the old file is kept). Key bindings and any saved button positions from the old id are reset.

## Changelog

### 0.3.2

- An unreadable `config/lumenbeacongrid.json` is no longer replaced with the defaults on start (copy kept as `.broken`).
- `NaN` in the line settings no longer crashes the game on start.
- Spanish wording fix.

### 0.3.1

Keybinds are now unbound by default; assign them in Controls.

## Build

`./gradlew build` with JDK 25. Output is in `build/libs/`.
