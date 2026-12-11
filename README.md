<div align="center">

# 🎮 Sudoku Game

### A Desktop Sudoku Puzzle Game Built with Java Swing

A dark-themed Sudoku application featuring randomized puzzles, keyboard controls, live validation, completion highlighting, and a game timer.

[![Java](https://img.shields.io/badge/Java-8%2B-orange?logo=openjdk&logoColor=white)](https://www.java.com/)
[![GUI](https://img.shields.io/badge/GUI-Java%20Swing-blue)](https://docs.oracle.com/javase/tutorial/uiswing/)
[![Platform](https://img.shields.io/badge/Platform-Desktop-lightgrey)](#)


## 🎮 Live Demo

[Play Sudoku Game](https://sohan-parves.github.io/SudokuGame/)
---

</div>

## 📸 Screenshots

> Add your two application screenshots to the `screenshots/` folder using the filenames shown below.

| Gameplay | Victory |
|:---:|:---:|
| ![Sudoku gameplay](screenshots/gameplay.png) | ![Sudoku victory screen](screenshots/victory.png) |
| Main game interface | Congratulations message after solving the puzzle |

---

## ✨ Features

- **Random puzzle generation** — creates a new randomized Sudoku puzzle when the application starts or Full Reset is selected.
- **Fixed clues** — generated puzzles begin with 40 pre-filled, non-editable cells.
- **Move validation** — checks rows, columns, and 3×3 boxes before accepting a number.
- **Keyboard input** — enter numbers using the top-row number keys or numeric keypad.
- **Quick clearing** — clear the selected editable cell with `Backspace`, `Delete`, `0`, or the on-screen Clear button.
- **On-screen number pad** — enter numbers using the buttons below the board.
- **Smart highlighting** — highlights the selected cell, its row, column, 3×3 box, matching numbers, and completed groups.
- **Game timer** — tracks the time spent solving the current puzzle.
- **Full Reset** — generates a new puzzle, clears the current selection, and restarts the timer.
- **Victory message** — displays a congratulations message and stops the timer when the puzzle is correctly completed.

## ⌨️ Controls

| Input | Action |
|:---|:---|
| Click a cell | Select a cell |
| `1`–`9` | Enter a number in the selected cell |
| Numpad `1`–`9` | Enter a number in the selected cell |
| `Backspace` / `Delete` / `0` | Clear the selected editable cell |
| On-screen number button | Enter the selected number |
| **Clear** button | Clear the selected editable cell |
| **Full Reset** button | Generate a new puzzle and restart the timer |

Fixed clue cells cannot be edited or cleared.

## 🧱 Project Structure

```text
SudokuGame/
├── src/
│   ├── Board/
│   │   └── SudokuBoard.java
│   ├── Logic/
│   │   └── SudokuLogic.java
│   ├── UI/
│   │   └── SudokuGUI.java
│   └── Main.java
├── screenshots/
│   ├── gameplay.png
│   └── victory.png
├── .gitignore
└── README.md
```

### Architecture

| Class | Responsibility |
|:---|:---|
| `Main.java` | Application entry point |
| `SudokuBoard.java` | Stores the 9×9 board values and tracks fixed cells |
| `SudokuLogic.java` | Handles move validation, puzzle generation, and completion checks |
| `SudokuGUI.java` | Builds the Swing interface and handles user interaction, highlighting, and timer |

The code is organized into separate packages to keep the user interface, board data, and game logic independent.

## 🛠️ Built With

- **Java** — application programming language
- **Java Swing** — desktop graphical user interface
- **AWT** — layouts, colors, fonts, and keyboard event support

No external libraries are required.

## 🚀 Getting Started

### Requirements

- JDK 8 or later
- IntelliJ IDEA, Eclipse, VS Code, or another Java IDE (optional)

### Run from the terminal

Clone the repository:

```bash
git clone https://github.com/sohan-parves/SudokuGame.git
cd SudokuGame
```

Compile the source files:

```bash
javac -d out src/Main.java src/UI/SudokuGUI.java src/Board/SudokuBoard.java src/Logic/SudokuLogic.java
```

Run the application:

```bash
java -cp out Main
```

You can also open the project in a Java IDE and run `Main.java`.

## 🧩 Puzzle Generation Note

The current generator builds a valid completed Sudoku pattern, randomizes valid row and column ordering while preserving the 3×3 group structure, shuffles the digit mapping, and selects 40 positions as fixed clues.

**Current limitation:** the generator does not verify that each generated puzzle has exactly one solution.

## 🗺️ Possible Future Improvements

- Difficulty levels (Easy, Medium, Hard)
- Puzzle solution uniqueness checking
- Notes / pencil marks
- Pause and resume timer
- Hint system
- Save and resume game progress
- Score and best-time tracking

## 👨‍💻 Author

**Sohan Parves**

- GitHub: [@sohan-parves](https://github.com/sohan-parves)

---

<div align="center">

Made with ☕ and Java.

</div>
