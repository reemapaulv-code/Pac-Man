package com.PacMan;
import javax.swing.*;

public class App{
    public static void main(String[] args) {

        InitializeBoard board = new InitializeBoard();

        //GUI starting 
        SwingUtilities.invokeLater(() -> {
            board.frame(); 
        });
    }
}
