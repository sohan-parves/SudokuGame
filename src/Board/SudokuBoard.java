package Board;

public class SudokuBoard {
    private int[][] board = new int[9][9];
    private boolean[][] fixCells = new boolean[9][9];

    public void setValue(int row, int col, int number) {
        if (!fixCells[row][col]) {
            board[row][col] = number;
        }
    }

    public int getValue(int row, int col){
        return board[row][col];
    }

    public boolean isEmpty(int row, int col){
        return board[row][col] == 0;
    }

    public void setFixedValue(int row, int col, int nimber){
        board[row][col] = nimber;
        fixCells[row][col] = true;
    }
    public boolean isFixCells(int row, int col){
        return fixCells[row][col];
    }

    public void resetBoard(){
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                board[i][j] = 0;
                fixCells[i][j] = false;
            }
        }
    }
}
