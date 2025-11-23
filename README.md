# Rock-Paper-Scissors (Extended with Bomb)

This project is a simple Java implementation of a Rock-Paper-Scissors game, extended with an additional move (Bomb) and support for multiplayer mode. It is intentionally kept small and clear so beginners can explore and practice core object-oriented principles, and it can be easily extended or improved for further learning.
## Files

- **src/Game.java** — contains the full game logic, including:
  - Signal hierarchy (Rock, Paper, Scissors, Bomb)
  - Player record
  - Game engine supporting both 1v1 and multiplayer

## How to Compile

From the project root:

```
javac src/Game.java
```

## How to Run

```
java -cp src Game
```

## Design Principles Used

The code intentionally applies several clean, object-oriented principles:

- **Polymorphism**: Each move is represented as its own class (`Rock`, `Paper`, `Scissors`, `Bomb`) with its behavior defined in `winsAgainst()`.
- **Single Responsibility Principle**:  
  - `Signal` classes define rules.  
  - `Player` holds data.  
  - `Game` controls the flow of a match.
- **Open/Closed Principle**: New moves can be added without modifying existing game logic.
- **Encapsulation**: Move logic is hidden inside `Signal`, avoiding conditionals spread across the code.
- **Immutability**: `Player` is a `record`.

These make the project a good example for **junior developers** who want to study clean, simple, object-oriented design while keeping code readable and easy to extend.

## Description

The game supports:
- Traditional moves (Rock, Paper, Scissors)
- A custom move (Bomb) which beats all other moves
- Two-player mode
- Multiplayer mode where a player must beat all others to win

If no player beats all opponents, the result is a tie.
