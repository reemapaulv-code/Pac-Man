package com.PacMan;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.Timer;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class InitializeBoard extends JPanel implements KeyListener, ActionListener{

    int row;
    int column;
    int tileSize; 
    int boardHeight;
    int boardWidth; 
    int[][] board;

    //players & ghosts default direction 
    String playerCurrentDir = "";

    //timer
    Timer gameLoop; 

    //player class object
    Player player = new Player();

    //ghost class object 
    Ghosts ghost = new Ghosts();

    //constructor to initialize 
    public InitializeBoard(){
        row = 20;
        column = 18; 
        tileSize = 32;
        boardHeight = 728; 
        boardWidth = 655; 
        board = new int[row][column];
        setBoard();
        setFocusable(true);
        addKeyListener(this);
        gameLoop = new Timer(150, this); //number decides the speed of the player
        gameLoop.start();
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
        this.requestFocus();

    }

    //setting the walls 
    public void setBoard(){
        for (int i = 0; i < row; i++){
            for(int j = 0; j < column; j++){
                //fill all outer rows 
                board[0][j] = 1;
                board[19][j] = 1;
                //fill all outer columns
                board[i][0] = 1;
                board[i][17] = 1;
            }
        }

        //other wall placements - manual placements 
        board[2][2] = 1;
        board[2][3] = 1;
        board[2][7] = 1;
        board[2][8] = 1;
        board[2][9] = 1;
        board[2][10] = 1;
        board[2][14] = 1;
        board[2][15] = 1;
        board[4][2] = 1;
        board[4][3] = 1;
        board[4][4] = 1;
        board[4][5] = 1;
        board[4][12] = 1;
        board[5][2] = 1;
        board[5][8] = 1;
        board[5][9] = 1;
        board[5][10] = 1;
        board[5][11] = 1;
        board[5][12] = 1;
        board[5][15] = 1;
        board[5][16] = 1;
        board[6][2] = 1;
        board[7][2] = 1;
        board[7][3] = 1;
        board[7][4] = 1;
        board[7][5] = 1;
        board[8][7] = 1;
        board[8][8] = 1;
        board[8][9] = 1;
        board[8][10] = 1;
        board[8][11] = 1;
        board[8][15] = 1;
        board[9][9] = 1;
        board[9][15] = 1;
        board[10][2] = 1; 
        board[10][5] = 1; 
        board[10][13] = 1;
        board[11][2] = 1; 
        board[11][5] = 1; 
        board[11][6] = 1; 
        board[11][7] = 1; 
        board[11][8] = 1; 
        board[11][9] = 1; 
        board[11][10] = 1; 
        board[11][11] = 1; 
        board[11][12] = 1; 
        board[11][13] = 1; 
        board[12][1] = 1; 
        board[12][2] = 1; 
        board[12][3] = 1; 
        board[12][15] = 1; 
        board[13][14] = 1;
        board[13][15] = 1;
        board[13][16] = 1;
        board[14][3] = 1;
        board[14][4] = 1;
        board[14][5] = 1;
        board[14][6] = 1;
        board[14][10] = 1;
        board[14][12] = 1;
        board[15][6] = 1;
        board[15][10] = 1;
        board[15][12] = 1;
        board[16][6] = 1;
        board[16][10] = 1;
        board[16][11] = 1;
        board[16][12] = 1;
        board[17][2] = 1;
        board[17][3] = 1;
        board[17][6] = 1;
        board[17][14] = 1;
        board[17][15] = 1;
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);

        for (int i = 0; i < row; i++){
            for(int j = 0; j < column; j++){
                //drawing of the wall
                if (board[i][j] == 1){
                    g.setColor(Color.BLUE);
                    g.fillRect(j*tileSize, i*tileSize, tileSize, tileSize);
                }else {
                    g.setColor(Color.BLACK);
                    g.fillRect(j*tileSize, i*tileSize, tileSize, tileSize);
                }
                //skip coins on the location of player & ghosts
                if ( (i == 7 && j == 8) || (i == 7 &&  j == 9) || (i == 7 && j == 10) || (i == 10 && j == 9)){
                    continue; 
                }
                //draw coins 
                if (board[i][j] == 0 ) {
                    g.setColor(Color.WHITE);
                    g.fillOval(j*tileSize +7, i*tileSize +7, 10, 10);
                }
            }
        }
        //load player (png) sprite 
        g.drawImage(player.currentPlayer, player.column*tileSize, player.row*tileSize, tileSize, tileSize, null);
        //load ghost pinky (gif) sprite 
        g.drawImage(ghost.pinkyLeft, ghost.pinkyColumn*tileSize, ghost.pinkyRow*tileSize, tileSize, tileSize, this);
        //load ghost blinky (gif) sprite 
        g.drawImage(ghost.blinkyUp, ghost.blinkyColumn*tileSize, ghost.blinkyRow*tileSize, tileSize, tileSize, this);
        //load ghost inky (gif) sprite 
        g.drawImage(ghost.inkyLeft, ghost.inkyColumn*tileSize, ghost.inkyRow*tileSize, tileSize, tileSize, this);
    }

    //add the 3 required methods for keylistener 
    //Method handles player sprite change and processes keyboard inputs
    @Override 
    public void keyPressed(KeyEvent e){
        int keyCode = e.getKeyCode();

        if (keyCode == KeyEvent.VK_UP) { 
            //upKey = true;
            playerCurrentDir = "UP";
            player.playerDirection("UP");
        }
        if (keyCode == KeyEvent.VK_DOWN) {
            //downKey = true;
            playerCurrentDir = "DOWN";
            player.playerDirection("DOWN");

        }
        if (keyCode == KeyEvent.VK_LEFT) {
            //leftKey = true;
            playerCurrentDir = "LEFT";
            player.playerDirection("LEFT");
        }
        if (keyCode == KeyEvent.VK_RIGHT) {
            //rightKey = true;
            playerCurrentDir = "RIGHT";
            player.playerDirection("RIGHT");
        }
        repaint();
    }

    @Override 
    public void keyReleased(KeyEvent e){
        //Key release has no impact on the player - method not needed
    }

    @Override 
    public void keyTyped(KeyEvent e){
        //do nothing - not needed
    }

    //method for actionlister - code that automatically runs when the user interacts with a GUI (ex. pressing a button)
    //Method handles actions from keyboard input
    @Override 
    public void actionPerformed(ActionEvent e) {
        if (playerCurrentDir.equals("UP")) {
            if(board[player.row - 1][player.column] == 0){
                player.row--;
            }
        }
        else if (playerCurrentDir.equals("DOWN")) {
            if(board[player.row + 1][player.column] == 0){
                player.row++;
            }
        }
        else if (playerCurrentDir.equals("RIGHT")){
            if(board[player.row][player.column + 1] == 0){
                player.column++;
            } 
        }
        else if (playerCurrentDir.equals("LEFT")){
            if(board[player.row][player.column - 1] == 0){
                player.column--;
            }
        }
        repaint();
    }
}