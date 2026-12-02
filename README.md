# Breakout Game

## Overview
A simple Breakout arcade game developed in Java using Swing.

The player controls a paddle to bounce the ball and destroy all bricks. Each destroyed brick increases the score by 100 points.

## Technologies
- Java 17
- Java Swing
- IntelliJ IDEA
- No external libraries required

## Features
- 40 bricks arranged in 5 rows and 8 columns
- Paddle movement using keyboard controls
- Ball movement and collision detection
- Different bounce angles depending on paddle contact position
- Score and lives system
- Win and Game Over states
- High score tracking during the current application session
- Neon arcade visual theme
- Restart functionality
- Three initial lives
- Game window size of 800 × 600 pixels
- Multi-hit bricks: each brick requires two hits to be destroyed.
- Damaged bricks have a different visual appearance.
- High score storage can be switched at runtime using the S key.
- Supports both in-memory and file-based high score storage.
- File-based high scores persist between application runs.

## Controls

| Key | Action |
|---|---|
| Left Arrow | Move paddle left |
| Right Arrow | Move paddle right |
| Space | Launch the ball |
| P | Pause / Resume |
| R | Restart the game
|S  |  Change high score storage method|


## Project Architecture

The project follows the MVC (Model-View-Controller) architecture.

- **Model:** Contains the game objects and game data, including Ball, Paddle, Brick and GameModel.
- **View:** BreakoutCanvas is responsible for displaying the game.
- **Controller:** GameEngine handles keyboard input, game updates and collision detection.
- **Storage:** HighScoreStorage and InMemoryScoreStorage manage high score data.

## How to Run

1. Open the project in IntelliJ IDEA.
2. Make sure Java 17 is configured.
3. Run the `breakout.Main` class.
4. Press Space to start playing.

## Scoring
Each destroyed brick gives the player 100 points.

The game ends when all lives are lost or all bricks are destroyed.
