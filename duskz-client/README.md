# DuskZ Client v0.3.0 — GUI port and module catalogue

Target: Minecraft Java 1.21.11 · Fabric Loader 0.19.2 · Java 21

## Ported interface
- Ported the supplied six-column ClickGUI into the existing DuskZ Stage 2 codebase and connected it to the central module registry.
- Search filters module names, descriptions, and categories. Scroll to reach lower rows; click a row to toggle it.
- F6 opens the supplied custom-background in-game DuskZ home overlay. Right Shift opens the ClickGUI; H hides/shows the HUD; Escape closes the current screen.
- Black / electric-purple / cyan styling retained to match the Stage 2 DuskZ identity.
- Module toggles save to `config/duskz/modules.properties`.

## Registered modules
Combat: CPS Counter, Hit Counter, Combo Counter, Attack Indicator.
Movement: Sprint Status, Speed Display, Toggle Sneak, Freecam, Freelook.
Player: Armor HUD, Durability, Potion Effects, Coordinates, Totem Counter.
Visual: Player ESP, Mob ESP, Item ESP, Tracers, Storage ESP, Custom Crosshair.
CPvP: Crystal Practice HUD, Crystal Counter, Crystal ESP, Hole ESP, Obsidian Highlight, Explosion Damage Preview.
World: Keystrokes, FPS Counter, Ping Display, Direction, Light Level, Nether Calculator.

## Functional scope
The HUD currently implements coordinates/dimension, facing, FPS, CPS, sprint state, horizontal speed, inventory totem/crystal counts, Nether/Overworld coordinate conversion, and local block light. The remaining catalogue entries are visible, searchable, toggleable, and saved, but are labelled as placeholders where their actual game behavior is not implemented. In particular, ESP, tracers, freecam/freelook, and combat automation are not implemented. No automated attacks, aim assistance, movement exploits, packet manipulation, or anti-cheat bypasses are included.

## Build
Run `./gradlew build` using JDK 21 and network access to download the Gradle distribution and dependencies. Compilation and in-game testing were not possible in the previous environment because Gradle distribution download failed on DNS resolution; verify with a local build before using in-game.

## Attribution
The custom interface port is adapted from the user-supplied `DuskzClient-custom-ui` source archive. Its included MIT license is preserved at `licenses/DuskzClient-custom-ui-MIT.txt`.
