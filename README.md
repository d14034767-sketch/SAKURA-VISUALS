# SAKURA VISUALS

Client-side Fabric mod for Minecraft Java 1.21.11.

## Current milestone (0.2.0)
- Open the Sakura settings screen with **B**.
- Toggle the custom crosshair.
- Cycle crosshair style: off, dot, cross.
- Adjust crosshair size and thickness.
- Cycle through a small built-in color palette.
- Settings are saved in `config/sakura_visuals.properties`.

## Not implemented yet
Custom sky color/HEX picker, hand and item transforms, animated hotbar, and full custom color picker are not included in this milestone. They need separate rendering integration and will be added after this build is verified in-game.

## Build
Use Java 21 and run `gradle build`. The distributable JAR is in `build/libs/`.
