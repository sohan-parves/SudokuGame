package Logic;

import java.util.*;
import Board.SudokuBoard;

public class SudokuLogic {
    private SudokuBoard board;

    public SudokuLogic(SudokuBoard board){
        this.board = board;
    }

    public boolean isValid(int row, int col, int number) {
        //check Row
        for (int j = 0; j < 9; j++) {
            if (
                    j != col && board.getValue(row, j) == number
            ) {
                return false;
            }
        }

        //check Column
        for (int i = 0; i < 9; i++) {
            if (
                    i != row && board.getValue(i, col) == number
            ) {
                return false;
            }
        }

        //find 3x3 box position
        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;

        for (int i = startRow; i < startRow + 3; i++) {
            for (int j = startCol; j < startCol + 3; j++) {
                if (
                        (i != row || j != col) && board.getValue(i, j) == number
                ){
                    return false;
                }
            }
        }

        return true;
    }

    public void generatePuzzle(){
        board.resetBoard();

        Random random = new Random();

        List<Integer> rows = getRandomOrder(random);
        List<Integer> cols = getRandomOrder(random);
        List<Integer> numbers = new ArrayList<>();

        for (int i = 1; i <= 9; i++) {
            numbers.add(i);
        }

        Collections.shuffle(numbers, random);

        int[][] solution = new int[9][9];

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                int row = rows.get(i);
                int col = cols.get(j);

                int pattern = (row * 3 + row / 3 + col) % 9;
                solution[i][j] = numbers.get(pattern);
            }
        }

        List<Integer> positions = new ArrayList<>();

        for (int i = 0; i < 81; i++) {
            positions.add(i);
        }

        Collections.shuffle(positions, random);

        for (int i = 0; i < 40; i++) {
            int position = positions.get(i);

            int row = position / 9;
            int col = position % 9;

            board.setFixedValue(row, col, solution[row][col]);
        }
    }

    private List<Integer> getRandomOrder(Random random){
        List<Integer> groups = new ArrayList<>();

        groups.add(0);
        groups.add(1);
        groups.add(2);

        Collections.shuffle(groups, random);

        List<Integer> result = new ArrayList<>();

        for (int group : groups){
            List<Integer> inside = new ArrayList<>();

            inside.add(0);
            inside.add(1);
            inside.add(2);

            Collections.shuffle(inside, random);

            for (int value : inside){
                result.add(group * 3 + value);
            }
        }

        return result;
    }

    // Check Row Complete
    public boolean isRowComplete(int row) {

        boolean[] seen = new boolean[10];

        for (int j = 0; j < 9; j++) {

            int number = board.getValue(row, j);

            if (number == 0 || seen[number]) {
                return false;
            }

            seen[number] = true;
        }

        return true;
    }


    // Check Column Complete
    public boolean isColumnComplete(int col) {

        boolean[] seen = new boolean[10];

        for (int i = 0; i < 9; i++) {

            int number = board.getValue(i, col);

            if (number == 0 || seen[number]) {
                return false;
            }

            seen[number] = true;
        }

        return true;
    }


    // Check 3x3 Box Complete
    public boolean isBoxComplete(int startRow, int startCol) {

        boolean[] seen = new boolean[10];

        for (int i = startRow; i < startRow + 3; i++) {
            for (int j = startCol; j < startCol + 3; j++) {

                int number = board.getValue(i, j);

                if (number == 0 || seen[number]) {
                    return false;
                }

                seen[number] = true;
            }
        }

        return true;
    }


    // Check Game Won
    public boolean isBoardComplete() {

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {

                int number = board.getValue(i, j);

                if (number == 0 || !isValid(i, j, number)) {
                    return false;
                }
            }
        }

        return true;
    }
}
