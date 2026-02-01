# Arithmetic Training Mod

A Minecraft mod for arithmetic training.

## Features

*   **Number Items**: When breaking logs, there is a chance to find "Number" items (1-10).
*   **Target Numbers**: Standard wooden tools (Pickaxe, Axe, Shovel, Sword, Hoe) are assigned a random "Target Number" (11-100) on world creation.
*   **Crafting**: You must craft the tools using Number items.
    *   Recipe Shape:
        ```
        [A] [B]
        [C]
        ```
        (A and B in top row, C in bottom-left).
    *   Formula: `A * B + C = Target Number`.
    *   Example: If Wooden Pickaxe requires 50, you can use 7, 7, and 1 (7*7+1=50).
*   **Goals**: When joining a world, you will receive a chat message listing the required numbers for each tool.

## Build Instructions

1.  **Prerequisites**:
    *   Java 21 (JDK 21).
    *   Minecraft 1.21 compatible environment.

2.  **Building**:
    Run the following command in the project root:
    ```bash
    ./gradlew build
    ```
    (On Windows use `gradlew.bat build`)

3.  **Output**:
    The compiled mod `.jar` file will be in `build/libs/`. Look for the one ending in `.jar` (not `-sources.jar`).

## Installation

1.  Install Fabric Loader for Minecraft 1.21.
2.  Install Fabric API (place it in the `mods` folder).
3.  Place the built `arithmeticmod-1.0.0.jar` into your Minecraft `mods` folder.
4.  Launch the game.

## Development

*   Setup IDE: `./gradlew genSources` (for IntelliJ/Eclipse).
