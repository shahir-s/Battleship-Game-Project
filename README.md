# Battleship (Java)

A console-based Battleship game written in Java. You play against a computer opponent on a grid, trying to sink all of its ships before it sinks yours. The project is built around object-oriented design: inheritance, abstract classes, enums, and polymorphism.

## Features

- Three difficulty levels that change the grid size, number of ships, and how smart the AI is
- Ships placed randomly on both boards
- Turn rules where a player keeps attacking after a hit and the turn passes on a miss
- Input validation for bad or repeated coordinates
- Play-again option after each game
- A simple built-in test suite (no external libraries)

## How to Play

1. Choose a difficulty: Easy, Medium, or Hard.
2. Each turn, enter a coordinate to attack, such as `B3` (row letter, then column number).
3. If you hit, you attack again. If you miss, the enemy takes its turn.
4. The first side to sink every opposing ship wins.

### Board Symbols

| Symbol | Meaning |
|--------|---------|
| `~` | Unknown water |
| `S` | Your ship (visible on your board only) |
| `X` | Hit |
| `O` | Miss |

### Difficulty Levels

| Difficulty | Grid | Ships | AI behavior |
|-----------|------|-------|-------------|
| Easy | 5x5 | Battleship (4), Cruiser (3), Submarine (2) | Attacks random squares |
| Medium | 7x7 | Adds Destroyer (3) | After a hit, 75% of the time attacks next to the most recent hit; forgets the hit after a miss |
| Hard | 10x10 | Adds Carrier (5) | Always hunts around all hits on ships that are not yet sunk |

## Running the Project

Requires a JDK (Java 8 or newer). The classes are in the package `Projects.GameProject`, so compile and run from the folder that contains `Projects`:

```
javac Projects/GameProject/*.java
java Projects.GameProject.Main
```

To run the tests:

```
java Projects.GameProject.BattleshipTests
```

## Project Structure

| File | Purpose |
|------|---------|
| `Main.java` | Entry point; difficulty menu and play-again loop |
| `Game.java` | Game flow: setup, turns, win detection, end messages |
| `Player.java` | Abstract base class: owns a grid, places ships, receives attacks |
| `HumanPlayer.java` | Extends `Player`; reads attack coordinates from the keyboard |
| `AI.java` | Extends `Player`; chooses attacks based on difficulty |
| `Grid.java` | The board: ship placement, attack recording, text display |
| `Cell.java` | A single square (optional ship, attacked flag) |
| `Ship.java` | A ship with its squares and hit count |
| `ShipType.java` | Enum of ship types with names and sizes |
| `Difficulty.java` | Enum of difficulty settings (grid size and ship list) |
| `Coordinate.java` | A row/column pair; prints as e.g. `A1` |
| `BattleshipTests.java` | Self-contained tests for `Coordinate`, `Ship`, and `Grid` |

## Design Notes

- **Inheritance:** `Player` is abstract with an abstract `chooseAttack` method. `HumanPlayer` (keyboard input) and `AI` (computer logic) each implement it, so only the human player holds a `Scanner`.
- **Polymorphism:** `Game` works with `Player` references and does not need to know which kind of player it is talking to.
- **Encapsulation:** `Ship.getCoordinates()` returns a copy, and `ShipType` and `Difficulty` hold their settings in one place.
