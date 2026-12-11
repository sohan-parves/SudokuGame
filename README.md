# Sudoku Game

A desktop Sudoku game built with **Java Swing**. The project separates the graphical interface, Sudoku board data, and game logic into different Java packages.

## Features

- **Random Puzzle Generation:** Generates a new Sudoku puzzle whenever the game starts or Full Reset is clicked.
- **Fixed Clues:** Each generated puzzle starts with 40 fixed numbers.
- **Sudoku Validation:** Checks rows, columns, and 3×3 boxes before accepting a number.
- **Keyboard Input:** Enter numbers using the top-row number keys (`1–9`) or Numpad (`1–9`).
- **Cell Clearing:** Use `Backspace`, `Delete`, or `0` to clear the selected editable cell.
- **On-screen Controls:** Use the number buttons and Clear button below the Sudoku grid.
- **Highlighting:** Highlights the selected cell, its row, column, 3×3 box, matching numbers, and completed rows, columns, or boxes.
- **Game Timer:** Tracks the time spent solving the puzzle.
- **Full Reset:** Generates a new puzzle, clears the current selection, and restarts the timer.
- **Win Message:** Displays a congratulations message and stops the timer when the board is correctly completed.

## Project Structure

```text
src/
├── Main.java
├── UI/
│   └── SudokuGUI.java
├── Board/
│   └── SudokuBoard.java
└── Logic/
    └── SudokuLogic.java
```

### Package Responsibilities

| File | Responsibility |
|---|---|
| `Main.java` | Starts the application on the Swing Event Dispatch Thread. |
| `UI/SudokuGUI.java` | Builds the Swing interface and handles user input, highlighting, and the timer. |
| `Board/SudokuBoard.java` | Stores the 9×9 Sudoku values and tracks fixed cells. |
| `Logic/SudokuLogic.java` | Validates moves, generates puzzles, and checks completed rows, columns, boxes, and the full board. |

## Requirements

- Java Development Kit (JDK) 8 or later.
- An IDE such as IntelliJ IDEA, Eclipse, or VS Code with Java support is optional.

The project uses Java's built-in Swing and AWT libraries. No external dependencies are required.

## Run the Project

Open a terminal in the project root directory (the directory containing `src/`).

### Compile

```bash
javac -d out src/Main.java src/UI/SudokuGUI.java src/Board/SudokuBoard.java src/Logic/SudokuLogic.java
```

### Run

```bash
java -cp out Main
```

You can also open the project in a Java IDE and run `Main.java`.

## Controls

| Input | Action |
|---|---|
| Click an empty cell | Select the cell |
| Keyboard `1–9` | Enter a number in the selected cell |
| Numpad `1–9` | Enter a number in the selected cell |
| Click an on-screen number | Enter that number |
| `Backspace` | Clear the selected editable cell |
| `Delete` | Clear the selected editable cell |
| `0` | Clear the selected editable cell |
| Click **Clear** | Clear the selected editable cell |
| Click **Full Reset** | Generate a new puzzle and restart the timer |

Fixed clue cells cannot be edited or cleared.

## How Puzzle Generation Works

The game creates a valid completed Sudoku arrangement using a standard Sudoku pattern. It randomizes row and column ordering while preserving the 3×3 group structure, and shuffles the digit mapping. It then selects 40 random positions as fixed clues.

**Note:** The current generator creates a valid Sudoku puzzle, but it does not check whether the puzzle has exactly one possible solution.

## Notes

- The game validates entries against the current board. It does not provide a solver or automatic hints.
- The timer starts when the game window opens and stops when the board is correctly completed.
- Full Reset starts a new randomly generated puzzle.

## License

No license has been specified for this project yet.
# SudokuGame
