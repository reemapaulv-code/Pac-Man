package com.PacMan;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;

//set board 
public class InitializeBoard extends JPanel{

    int row;
    int column;
    int tileSize; 
    int boardHeight;
    int boardWidth; 
    int[][] board;

    //constructor to initialize 
    public InitializeBoard(){
        row = 20;
        column = 18; 
        tileSize = 32;
        boardHeight = tileSize * row; 
        boardWidth = tileSize * column; 
        board = new int[row][column];
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);

        //drawing of the wall - blue block
        g.setColor(Color.BLUE);
        g.fillRect(0, 0, boardWidth, boardHeight);
    }

    public void setBoard(){
        for (int i = 0; i < row; i++){
            for(int j = 0; j < column; j++){

            }
        }
    }

    //Frame 
    public void frame(){

        JFrame frame = new JFrame("Pac-Man"); //frame object

        //connect JFrame and JPanel 
        frame.add(this);
        //close application 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //set frame size
        frame.setSize(boardWidth, boardHeight);
        //display frame 
        frame.setVisible(true);

    }
}