<p align="center">
  <img src="docs/media/banner.svg" alt="Bloock Crusher: an Arkanoid-style brick-breaker in Java Swing with 9 world-wonder levels, power-ups, rankings and colorblind modes" width="100%"/>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-17+-ED8B00?logo=openjdk&logoColor=white" alt="Java 17+"/>
  <img src="https://img.shields.io/badge/UI-Swing-5382A1" alt="Swing"/>
  <img src="https://img.shields.io/badge/architecture-MVC-f7768e" alt="MVC"/>
  <img src="https://img.shields.io/badge/dependencies-none-3fb950" alt="No dependencies"/>
  <img src="https://img.shields.io/badge/accessibility-4_colour_modes-bb9af7" alt="Colorblind modes"/>
</p>

<p align="center">
  <b>Bloock Crusher</b> is a brick-breaker in the spirit of the arcade classics, written from scratch in <b>plain Java + Swing</b>:<br/>
  its own game loop at 60 FPS, collision physics, power-ups, user profiles, a ranking, level unlocking and <b>colorblind-safe palettes</b>.
</p>

<p align="center">
  <img src="docs/media/gameplay.gif" alt="Three levels being played at once: Sagrada Família, Chichén Itzá and Machu Picchu backgrounds, the ball breaking bricks" width="900"/>
  <br/><sub>Levels 1, 6 and 9 being played (real in-game recordings, the paddle driven by a small recording script).</sub>
</p>

---

## ✨ Features

<table>
<tr>
<td width="50%" valign="top">

**🎮 Gameplay**
- **9 levels**, each one set in front of a wonder of the world, with its own brick layout and music
- Levels **unlock** as you clear them; time per level is recorded
- **Power-ups** fall from broken bricks: expand / shrink the paddle, speed up / slow down the ball, **multi-ball**
- 3 lives, score, pause with <kbd>Esc</kbd>
- **Difficulty** slider: changes the ball's launch speed
- Mouse **or** keyboard: move with the mouse or <kbd>←</kbd> <kbd>→</kbd>, launch with a click or <kbd>Space</kbd>

</td>
<td width="50%" valign="top">

**🛠️ Under the hood**
- **MVC**: `modelos/`, `vistas/`, `controladores/`, with the game itself in `bloockbreaker/`
- Hand-written **fixed-timestep loop** (`FPS = 60`) on its own thread
- Ball-brick and ball-paddle collisions; the bounce angle depends on where the ball hits the paddle
- **Power-ups** as a small class hierarchy (`premios/Premio` and its five subclasses)
- **User profiles and ranking** persisted with Java serialization (`Usuarios.dat`)
- **Colorblind filter** applied to every sprite through colour-transform matrices

</td>
</tr>
</table>

## 🖼️ Screens

<p align="center">
  <img src="docs/media/screens.png" alt="Login, main menu, options with colorblind modes and difficulty, ranking and level select (locked levels shown with a padlock)" width="100%"/>
</p>

## 🌍 Nine levels, nine wonders

<p align="center">
  <img src="docs/media/levels.png" alt="Level backgrounds: Sagrada Família, London Eye, Colosseum, Taj Mahal, Christ the Redeemer, Chichén Itzá, Petra, Great Wall, Machu Picchu" width="100%"/>
</p>

## ♿ Colorblind modes

Every sprite (bricks, ball, hearts, paddle) goes through `FiltroModoDaltonico`, which applies the colour-transform matrix of the selected mode.

<p align="center">
  <img src="docs/media/colorblind-modes.png" alt="The same moment of level 5 rendered in Normal, Protanopia, Deuteranopia and Tritanopia modes" width="100%"/>
</p>

## 🚀 Run it

Only a JDK (17 or newer) is needed; there are no external dependencies. From the repository root (the game loads its music from `assets/` relative to the working directory):

```bash
# compile
javac -encoding UTF-8 -d out $(find . -name "*.java" -not -path "./out/*")

# run (Linux / macOS)
java -cp "out:." Main
```

```powershell
# run (Windows)
java -cp "out;." Main
```

Or open the folder in IntelliJ IDEA and run `Main`.

## 🗂️ Project structure

```mermaid
flowchart LR
  Main --> IS["InicioSesion<br/>(login)"]
  IS --> MB["MenuBienvenida<br/>(main menu)"]
  MB --> MA["MenuAjustes<br/>(colour mode, difficulty)"]
  MB --> RK["Ranking"]
  MB --> SN["SeleccionarNivel<br/>(level unlocks)"]
  SN --> J["Juego<br/>game loop · physics · rendering"]
  J --> P["Pelota"] & R["Raqueta"] & L["Ladrillo"] & PR["Premio<br/>+5 power-ups"]
  J --> F["FiltroModoDaltonico"]
  J --> U[("Usuarios.dat<br/>profiles · scores")]
```

| Folder | Content |
|---|---|
| `bloockbreaker/` | The game: `Juego` (loop, collisions, rendering), `Pelota`, `Raqueta`, `Ladrillo`, `Usuario`, `FiltroModoDaltonico` |
| `premios/` | Power-ups: `Acelerador`, `Freno`, `Expansor`, `Reductor`, `MasPelotas` |
| `controladores/` | Screens' controllers: login, main menu, settings, level select, ranking |
| `vistas/` | Swing views for each screen |
| `modelos/` | `ModeloAjustes` (colour mode and difficulty) |
| `assets/` | Constants, images (levels, sprites) and sounds |

## 👥 Credits

Built as a **team project** in May 2024 by five contributors (see the commit history). The game code is plain Java with no third-party libraries.

<p align="center"><sub>Published by <a href="https://github.com/GonzalixX">@GonzalixX</a></sub></p>
