# Flappy Bird

A 2D arcade game written in Java using Swing (JFrame / JPanel). The player controls a character that flaps through gaps between moving pipes. Built as an individual university project (Part B: Build Your Own Game).

**Author:** Muhammad Shabab Sayem  
**Student ID:** 11230321377  
**Course:** Computer Graphics Lab  
**Instructor:** Uma Datta

---

## About the Game

Press **SPACE** to flap and keep the character in the air. Fly through the gaps between the pipes to score points. Touching a pipe or the ground ends the game.

The game is based on the classic Flappy Bird idea. This version is being extended with its own game structure, difficulty levels and custom artwork.

---

## Requirements Checklist

| # | Minimum Requirement | Status |
|---|---------------------|--------|
| 1 | Graphical window (Swing) | Pending |
| 2 | Player-controlled object (keyboard) | Pending |
| 3 | Moving objects (pipes) | Pending |
| 4 | Collision detection | Pending |
| 5 | Score shown on screen | Pending |
| 6 | Game-over condition and screen with final score | Pending |
| 7 | Restart or quit option | Pending |

### Extra Features

- [ ] Game states (menu, playing, paused, game over)
- [ ] Start menu
- [ ] Two difficulty levels: Soft and Hard
- [ ] Pause option
- [ ] High score saved to a file

*(Tick each box as the feature is committed.)*

---

## Controls

| Screen | Key | Action |
|--------|-----|--------|
| Menu | UP / DOWN or 1 / 2 | Choose difficulty |
| Menu | ENTER | Start the game |
| Playing | SPACE | Flap |
| Playing | P | Pause / resume |
| Playing | ESC | Back to menu |
| Game over | R or SPACE | Restart |
| Game over | M | Back to menu |
| Menu / Game over | ESC | Quit |

---

## Difficulty Levels

| | Soft | Hard |
|-|------|------|
| Pipe speed | Slower | Faster |
| Gap size | Wider | Narrower |
| Gravity | Lower | Higher |

Each level keeps its own high score.

---

## How to Run

You need **JDK 11** or newer installed.

```bash
git clone <repository-url>
cd <repository-folder>
javac *.java
java App
```

---

## Project Structure

```
.
├── App.java          # Creates the window (JFrame) and starts the game
├── FlappyBird.java   # Game panel: game loop, logic, input, drawing
├── toppipe.png       # Pipe image (top)
├── bottompipe.png    # Pipe image (bottom)
├── flappybirdbg.png  # Default background
├── flappybird.png    # Default bird
├── face.png          # Custom bird image (optional)
├── background.png    # Custom background (optional)
├── highscores.txt    # Created automatically after the first high score
└── README.md
```

---

## Development Plan

The project is developed in stages, with commits along the way.

- [x] Week 1: Create the repository and the project file structure (App.java, FlappyBird.java, image files, README)
- [x] Week 2: Game starts and runs: window opens, everything is drawn (background, bird, pipes, score), game loop, collision and game over
- [x] Week 3: Game states and start menu
- [ ] Week 4: Soft / Hard difficulty levels
- [ ] Week 5: Pause option and high score saved to a file
- [ ] Week 6: Custom artwork, testing, bug fixes, final cleanup and documentation


## Technologies Used

- Java
- Java Swing (JFrame, JPanel, javax.swing.Timer)
- Java AWT (Graphics2D, KeyListener)
- java.io for saving high scores

---

## Acknowledgements

For educational use as a university project.
