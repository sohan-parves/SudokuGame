import javax.swing.*;
import java.awt.*;
import UI.SudokuGUI;

public class Main{
    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
            new SudokuGUI();
        });
    }
}