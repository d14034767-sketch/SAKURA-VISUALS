# SAKURA VISUALS — prototype 0.1.0

Target: Minecraft Java 1.21.11, Fabric Loader 0.18.1, Java 21.

## What is actually included
- A client-side custom Sakura-pink crosshair drawn through Fabric's 1.21.11 HUD element API.
- Gradle/Loom project structure and a GitHub Actions build workflow.

## Not included yet
The B menu, color picker, custom sky, first-person hand/item transforms, animated hotbar, and persistent user settings are **not implemented in this prototype**. This is not the promised full release.

## Build
Push the project contents to the `main` branch or run the workflow manually in GitHub Actions. The build artifact is uploaded as `SAKURA-VISUALS-prototype`. The output JAR should be in `build/libs/`.

## Compatibility note
This source package has been aligned with the Fabric 1.21.11 HUD API documented by Fabric. It has not been compiled or tested in Minecraft in this environment.
