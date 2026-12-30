# Conway's Game of Life

A Java-based desktop application implementing Conway's Game of Life using Java Swing.

## Features

- Interactive 40 × 40 cellular grid
- Clickable cells to toggle between alive and dead
- Automatic simulation using Conway's rules
- Start and Pause controls
- Single-generation Step control
- Randomize grid
- Clear grid
- Adjustable simulation speed
- Generation counter

## Technologies Used

- Java
- Java Swing
- Java AWT
- Object-Oriented Programming
- Git and GitHub

## Conway's Game of Life Rules

1. A living cell with fewer than two neighbours dies.
2. A living cell with two or three neighbours survives.
3. A living cell with more than three neighbours dies.
4. A dead cell with exactly three neighbours becomes alive.

## Project Structure

```text
GameOfLife/
├── src/
│   ├── Main.java
│   ├── GameBoard.java
│   ├── GameEngine.java
│   └── GameEngineTest.java
├── README.md
└── .gitignore
```

## How to Run

Make sure Java JDK is installed.

Navigate to the `src` directory:

```bash
cd src
```

Compile the application:

```bash
javac Main.java GameBoard.java GameEngine.java
```

Run the application:

```bash
java Main
```

## Running Tests

Compile the test class:

```bash
javac GameEngine.java GameEngineTest.java
```

Run the tests:

```bash
java GameEngineTest
```

## Controls

| Control | Function |
|---|---|
| Start | Start simulation |
| Pause | Pause simulation |
| Step | Advance one generation |
| Clear | Clear all cells |
| Randomize | Generate random cells |
| Speed Slider | Adjust simulation speed |

## Author

Created as a Java programming project to practise GUI development, object-oriented programming, event handling, and algorithm implementation.
