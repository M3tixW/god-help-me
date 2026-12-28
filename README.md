# Simple Finder (Minecraft Java 26.2 / Fabric)

## Build on GitHub Actions

1. Create a GitHub repository.
2. Upload the **contents** of this folder (not the ZIP file itself) to the repository root.
3. Open the **Actions** tab and select **Build Simple Finder**.
4. Run the workflow with **Run workflow**, or push a commit to trigger it.
5. When the workflow finishes successfully, open its run and download the `simplefinder-1.0.0` artifact.
6. Extract the downloaded artifact. The `.jar` inside `build/libs` is the mod file; put it in the Minecraft `mods` folder alongside Fabric API.

## Target versions

- Minecraft Java Edition: 26.2
- Java: 25
- Fabric Loader: 0.20.1
- Fabric API: 0.161.2+26.2
- Fabric Loom: 1.19-SNAPSHOT

## Important testing note

The GitHub workflow compiles the project and reports the result. A successful compile does not by itself prove every in-game feature behaves correctly. Test in a separate world/server first. Anti-Lag intentionally hides distant player models locally when enabled; it does not improve network ping or server performance.
