package UI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import Board.SudokuBoard;
import Logic.SudokuLogic;


public class SudokuGUI {

    private SudokuBoard board = new SudokuBoard();
    private SudokuLogic logic = new SudokuLogic(board);
    private static Timer timer;
    private int seconds = 0;
    private boolean winShown = false;

    static JButton selectedCell = null;
    static JButton selectedNumberButton = null;
    static JButton[][] cells = new JButton[9][9];
    static JLabel timerLabel;
    static int selectRow = -1;
    static int selectCol = -1;


    static final Color BG_COLOR = new Color(16, 24, 39);
    static final Color CELL_COLOR = new Color(30, 41, 59);
    static final Color SELECT_COLOR = new Color(18, 70, 177);
    static final Color BORDER_COLOR = new Color(100, 116, 139);

    static final Color TEXT_COLOR = new Color(248, 250, 252);
    static final Color TEXT_COLOR_MEDIUM = new Color(226, 232, 240);

    static final Color ACCENT_COLOR = new Color(10, 137, 189);
    static final Color HIGHLIGHT_COLOR = new Color(51, 65, 85);
    static final Color SAME_NUMBER_COLOR = new Color(18, 70, 177);

    static final Color NUMBER_COLOR = new Color(251, 191, 36);

    static final Color COMPLETE_COLOR = new Color(52, 211, 153);
    static final Color COMPLETE_TEXT_COLOR = new Color(255, 255, 255);


    public SudokuGUI(){
        JFrame frame = new JFrame();
        frame.setTitle("Sudoku Game");
        frame.setSize(600, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(BG_COLOR);

        //Box panel create
        JPanel mainPanel = new JPanel(new BorderLayout());
        JPanel gridPanel = new JPanel(new GridLayout(9,9));
        JPanel topPanel = new JPanel(new FlowLayout());

        mainPanel.setBackground(BG_COLOR);
        gridPanel.setBackground(BG_COLOR);

        timerLabel = new JLabel("00:00");
        timerLabel.setFont(new Font("Arial", Font.BOLD, 22));
        timerLabel.setForeground(HIGHLIGHT_COLOR);

        JButton fullResetButton = new JButton("Full Reset");
        fullResetButton.addActionListener(e -> {
            logic.generatePuzzle();

            winShown = false;

            selectRow = -1;
            selectCol = -1;

            selectedCell = null;
            selectedNumberButton = null;

            updateBoardUI();
            updateCellHighlights();

            resetTimer();
        });

        topPanel.add(timerLabel);
        topPanel.add(fullResetButton);

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                JButton cell = new JButton();
                cell.setText("");
                cell.setFont(new Font("Arial", Font.BOLD, 22));
                cell.setBackground(CELL_COLOR);
                cell.setForeground(TEXT_COLOR);
                cell.setOpaque(true);
                cell.setFocusPainted(false);


                //3x3 border
                int top = (i % 3 == 0) ? 4 : 1;
                int left = (j % 3 == 0) ? 4 : 1;
                int bottom = (i == 8) ? 4 : 1;
                int right = (j == 8) ? 4 : 1;

                cell.setBorder(
                        BorderFactory.createMatteBorder(
                                top, left, bottom, right, BORDER_COLOR
                        )
                );

                cell.setFocusPainted(false);

                cells[i][j] = cell;

                int row = i;
                int col = j;

                cell.addActionListener(e -> {
                    selectedCell = cell;
                    selectRow = row;
                    selectCol = col;

                    updateCellHighlights();
                });

                gridPanel.add(cell);
            }
        }

        JPanel numberPanel = new JPanel();
        numberPanel.setLayout(new GridLayout(1, 10));
        numberPanel.setBackground(BG_COLOR);
        numberPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 5, 10, 5)
        );

        for (int i = 1; i <= 9; i++) {
            int number = i;

            JButton btn = new JButton(String.valueOf(i));
            btn.setFont(new Font("Arial", Font.BOLD, 18));
            btn.setBackground(ACCENT_COLOR);
            btn.setForeground(TEXT_COLOR);
            btn.setBorder(
                    BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(TEXT_COLOR,2),
                            BorderFactory.createEmptyBorder(20, 5,20,5)
                    )

            );
            btn.setOpaque(true);
            btn.setContentAreaFilled(true);
            btn.setFocusPainted(false);

            btn.addActionListener(e -> {
                if (selectedNumberButton != null) {
                    selectedNumberButton.setBackground(ACCENT_COLOR);
                }
                selectedNumberButton = btn;
                selectedNumberButton.setBackground(CELL_COLOR);
                selectedNumberButton.repaint();

                enterNumber(number, frame);
            });

            numberPanel.add(btn);

        }

        JButton clearButton = new JButton("Clear");
        clearButton.setFont(new Font("Arial", Font.BOLD, 18));
        clearButton.setBackground(ACCENT_COLOR);
        clearButton.setForeground(TEXT_COLOR);
        clearButton.setOpaque(true);
        clearButton.setContentAreaFilled(true);
        clearButton.setFocusPainted(false);

        clearButton.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(TEXT_COLOR, 2),
                        BorderFactory.createEmptyBorder(20, 5,20,5)
                )

        );

        clearButton.addActionListener(e -> {
            if(selectedNumberButton != null){
                selectedNumberButton.setBackground(ACCENT_COLOR);
            }

            selectedNumberButton = clearButton;
            selectedNumberButton.setBackground(CELL_COLOR);
            clearButton.repaint();

            clearSelectedCell();
        });


        logic.generatePuzzle();
        winShown = false;
        updateBoardUI();
        numberPanel.add(clearButton);
        mainPanel.add(gridPanel, BorderLayout.CENTER);
        mainPanel.add(numberPanel, BorderLayout.SOUTH);
        mainPanel.add(topPanel, BorderLayout.NORTH);
        startTimer();
        setupKeyboardInput(frame);
        frame.add(mainPanel);
        frame.setVisible(true);
    }

    private void enterNumber(int number, JFrame frame) {

        // Check cell selected
        if (selectRow == -1 || selectCol == -1) {
            return;
        }

        // Check fixed cell
        if (board.isFixCells(selectRow, selectCol)) {
            return;
        }

        // Check valid number
        if (logic.isValid(selectRow, selectCol, number)) {

            board.setValue(selectRow, selectCol, number);

            updateBoardUI();
            updateCellHighlights();

            checkWin();

        } else {
            JOptionPane.showMessageDialog(
                    frame,
                    "Invalid Move! Number already exists."
            );
        }
    }

    private void clearSelectedCell() {

        if (selectRow == -1 || selectCol == -1) {
            return;
        }

        if (board.isFixCells(selectRow, selectCol)) {
            return;
        }

        board.setValue(selectRow, selectCol, 0);

        updateBoardUI();
        updateCellHighlights();

        checkWin();
    }

    private void setupKeyboardInput(JFrame frame) {

        InputMap inputMap = frame.getRootPane().getInputMap(
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );

        ActionMap actionMap = frame.getRootPane().getActionMap();

        // Number keys 1-9
        for (int i = 1; i <= 9; i++) {

            final int number = i;

            String actionName = "number" + i;

            inputMap.put(
                    KeyStroke.getKeyStroke(KeyEvent.VK_0 + i, 0),
                    actionName
            );

            actionMap.put(actionName, new AbstractAction() {
                @Override
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    enterNumber(number, frame);
                }
            });

            // Numpad keys 1-9
            String numpadAction = "numpad" + i;

            inputMap.put(
                    KeyStroke.getKeyStroke(KeyEvent.VK_NUMPAD0 + i, 0),
                    numpadAction
            );

            actionMap.put(numpadAction, new AbstractAction() {
                @Override
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    enterNumber(number, frame);
                }
            });
        }

        // Clear using Backspace
        inputMap.put(
                KeyStroke.getKeyStroke(KeyEvent.VK_BACK_SPACE, 0),
                "clearCell"
        );

        // Clear using Delete
        inputMap.put(
                KeyStroke.getKeyStroke(KeyEvent.VK_DELETE, 0),
                "clearCell"
        );

        // Clear using 0
        inputMap.put(
                KeyStroke.getKeyStroke(KeyEvent.VK_0, 0),
                "clearCell"
        );

        actionMap.put("clearCell", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                clearSelectedCell();
            }
        });
    }

    private void updateCellHighlights() {

        // Reset all cells
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {

                cells[i][j].setBackground(CELL_COLOR);

                if (board.isFixCells(i, j)) {
                    cells[i][j].setForeground(NUMBER_COLOR);
                } else {
                    cells[i][j].setForeground(TEXT_COLOR);
                }
            }
        }

        if (selectedCell != null) {

            String selectNumber = selectedCell.getText();

            int startRow = (selectRow / 3) * 3;
            int startCol = (selectCol / 3) * 3;

            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 9; j++) {

                    // Selected Row and Column
                    if (i == selectRow || j == selectCol) {
                        cells[i][j].setBackground(HIGHLIGHT_COLOR);
                    }

                    // Selected 3x3 Box
                    if (i >= startRow && i < startRow + 3 &&
                            j >= startCol && j < startCol + 3) {

                        cells[i][j].setBackground(HIGHLIGHT_COLOR);
                    }

                    // Same Number Highlight
                    if (!selectNumber.isEmpty() &&
                            cells[i][j].getText().equals(selectNumber)) {

                        cells[i][j].setBackground(SAME_NUMBER_COLOR);
                    }
                }
            }
        }

        // Completed Rows
        for (int i = 0; i < 9; i++) {

            if (logic.isRowComplete(i)) {

                for (int j = 0; j < 9; j++) {
                    cells[i][j].setBackground(COMPLETE_COLOR);
                    cells[i][j].setForeground(COMPLETE_TEXT_COLOR);
                }
            }
        }

        // Completed Columns
        for (int j = 0; j < 9; j++) {

            if (logic.isColumnComplete(j)) {

                for (int i = 0; i < 9; i++) {
                    cells[i][j].setBackground(COMPLETE_COLOR);
                    cells[i][j].setForeground(COMPLETE_TEXT_COLOR);
                }
            }
        }

        // Completed 3x3 Boxes
        for (int row = 0; row < 9; row += 3) {
            for (int col = 0; col < 9; col += 3) {

                if (logic.isBoxComplete(row, col)) {

                    for (int i = row; i < row + 3; i++) {
                        for (int j = col; j < col + 3; j++) {

                            cells[i][j].setBackground(COMPLETE_COLOR);
                            cells[i][j].setForeground(COMPLETE_TEXT_COLOR);
                        }
                    }
                }
            }
        }

        // Selected Cell
        if (selectedCell != null) {
            selectedCell.setBackground(SELECT_COLOR);
        }
    }

    private void updateBoardUI(){
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                int number = board.getValue(i, j);

                if (number == 0){
                    cells[i][j].setText("");
                }else {
                    cells[i][j].setText(String.valueOf(number));

                    if (board.isFixCells(i, j)){
                        cells[i][j].setForeground(NUMBER_COLOR);
                    }else {
                        cells[i][j].setForeground(TEXT_COLOR);
                    }
                }
            }
        }
    }

//    private void loadPuzzle() {
//
//        board.setFixedValue(0, 0, 5);
//        board.setFixedValue(0, 1, 3);
//        board.setFixedValue(0, 4, 7);
//
//        board.setFixedValue(1, 0, 6);
//        board.setFixedValue(1, 3, 1);
//        board.setFixedValue(1, 4, 9);
//        board.setFixedValue(1, 5, 5);
//
//        board.setFixedValue(2, 1, 9);
//        board.setFixedValue(2, 2, 8);
//        board.setFixedValue(2, 7, 6);
//    }

    private void startTimer(){
        timer = new Timer(1000, e -> {
            seconds++;

            int minuets = seconds / 60;
            int reminingSeconds = seconds % 60;

            timerLabel.setText(
                    String.format("%02d:%02d", minuets, reminingSeconds)
            );
        });
        timer.start();
    }

    private void resetTimer(){

        seconds = 0;
        timerLabel.setText("00:00");

        if (timer != null) {
            timer.restart();
        }
    }

    private void checkWin() {

        if (logic.isBoardComplete() && !winShown) {

            winShown = true;

            timer.stop();

            JOptionPane.showMessageDialog(
                    null,
                    "Congratulations!\n\n" +
                            "You solved the Sudoku puzzle!\n" +
                            "Excellent Work!",
                    "You Win!",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }
}
