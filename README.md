<p align="center">
  <img src="docs/media/banner.svg" alt="Bloock Crusher" width="100%"/>
</p>

Bloock Crusher is an Arkanoid-style brick breaker we made in plain Java and Swing as a team project for university (May 2024, five of us; see the commit history). It has 9 levels, each set in front of a wonder of the world, power-ups, user profiles with a ranking, and colour modes for colourblind players.

<p align="center">
  <img src="docs/media/gameplay.gif" alt="Levels 1, 6 and 9 being played" width="900"/>
  <br/><sub>Levels 1, 6 and 9. Recorded from the real game, with a small script moving the paddle.</sub>
</p>

## What's in it

- 9 levels with their own brick layout and music. Each one unlocks when you clear the previous one, and the time per level is saved.
- Power-ups that drop from bricks: bigger or smaller paddle, faster or slower ball, and multi-ball.
- 3 lives, score, pause with <kbd>Esc</kbd>, and a difficulty slider that changes the ball's speed.
- Mouse or keyboard: move with the mouse or <kbd>←</kbd> <kbd>→</kbd>, launch with a click or <kbd>Space</kbd>.
- User profiles and a ranking, saved with Java serialization in `Usuarios.dat`.

Under the hood it's MVC (`modelos/`, `vistas/`, `controladores/`), with the game itself in `bloockbreaker/`: a fixed-timestep loop at 60 FPS on its own thread, ball/brick and ball/paddle collisions (the bounce angle depends on where the ball hits the paddle), and the power-ups as a small class hierarchy under `premios/`. No external libraries.

<p align="center">
  <img src="docs/media/screens.png" alt="Login, main menu, options, ranking and level select" width="100%"/>
</p>

## Levels

Sagrada Família, London Eye, Colosseum, Taj Mahal, Christ the Redeemer, Chichén Itzá, Petra, the Great Wall and Machu Picchu.

<p align="center">
  <img src="docs/media/levels.png" alt="The nine level backgrounds" width="100%"/>
</p>

## Colourblind modes

All the sprites go through `FiltroModoDaltonico`, which applies a colour matrix for the selected mode (protanopia, deuteranopia or tritanopia).

<p align="center">
  <img src="docs/media/colorblind-modes.png" alt="The same moment of level 5 in Normal, Protanopia, Deuteranopia and Tritanopia" width="100%"/>
</p>

## Running it

You only need a JDK, 17 or newer. Run it from the repository root, since the music is loaded from `assets/` relative to the working directory:

```bash
javac -encoding UTF-8 -d out $(find . -name "*.java" -not -path "./out/*")
java -cp "out:." Main        # on Windows: java -cp "out;." Main
```

Or open the folder in IntelliJ IDEA and run `Main`.

## Code

| Folder | Content |
|---|---|
| `bloockbreaker/` | The game: `Juego` (loop, collisions, drawing), `Pelota`, `Raqueta`, `Ladrillo`, `Usuario`, `FiltroModoDaltonico` |
| `premios/` | Power-ups: `Acelerador`, `Freno`, `Expansor`, `Reductor`, `MasPelotas` |
| `controladores/` | Controllers for login, main menu, settings, level select and ranking |
| `vistas/` | The Swing screens |
| `modelos/` | `ModeloAjustes` (colour mode and difficulty) |
| `assets/` | Constants, images and sounds |
