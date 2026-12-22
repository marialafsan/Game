# WarriorGame

2D pixel-art game built in **Java** with **libGDX**, where a young hero travels through a snowy mountain forest at night and comes face to face with a montruous wolf.

> Generated with [gdx-liftoff](https://github.com/libgdx/gdx-liftoff) using **libGDX 1.14.2**. It runs on **desktop** (LWJGL3) and **Android**.


## Screenshots

### Exploring

![The hero and the wolf in the mountain forest](game_screenshots/screenshot.png)

### Encounter

![Encounter screen](game_screenshots/screenshot2.png)


## How to play

| Key       | Action                                    |
|-----------|-------------------------------------------|
| `←` `→`   | Move the hero left and right              |
| `Enter`   | Continue after an **encounter**           |

The wolf walks towards the hero. When they meet, the **Encounter!** screen appears and the game waits until the player presses `Enter`. Then both characters go back to their starting positions.


## Why

**Hands-on project** built to practice and demonstrate:

- The **game loop** of libGDX: `create()`, `render()` and `dispose()`
- Drawing **sprites** with `SpriteBatch`, keeping the **pixel art sharp** with the `Nearest` filter
- A **1920 × 1080 world** that keeps its proportions on any screen, using `FitViewport` and `OrthographicCamera`
- **Movement independent of the frame rate** using delta time
- Reading **keyboard input**
- **Collision detection** with `Rectangle` hitboxes
- **Game states**: exploring and encounter
- **Version control** using Git and GitHub


## Roadmap

### *Features*

> - [x] **First steps:** project generated with gdx-liftoff and version control on Git and GitHub
> - [x] **Background** that fits any screen without stretching
> - [x] **Hero** that moves with the keyboard, turns around and can't leave the screen
> - [x] **Wolf** that walks towards the hero
> - [x] **Hitboxes** and collision detection
> - [x] **Encounter pop-up** that closes with `Enter`
    >    - [x] First MVP



## Project structure

| Module     | Description                                                   |
|------------|---------------------------------------------------------------|
| `core`     | **Game logic** shared by all platforms (`Main.java`)          |
| `lwjgl3`   | **Desktop** launcher (1280 × 720 window)                      |
| `android`  | **Android** launcher. Needs the Android SDK                   |
| `assets`   | **Images** of the game: background, hero, wolf and pop-up     |


## Run it

Clone the repository and start the desktop version with the Gradle wrapper:

```bash
./gradlew lwjgl3:run        # Linux / macOS
gradlew.bat lwjgl3:run      # Windows
```

To build a runnable `.jar` (it gets saved in `lwjgl3/build/libs`):

```bash
./gradlew lwjgl3:jar
```
