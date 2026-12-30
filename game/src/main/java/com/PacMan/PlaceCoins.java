package com.PacMan;

public class PlaceCoins extends InitializeBoard{

    @Override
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

        //ghost placement
        board[7][8] = 1;
        board[7][9] = 1;
        board[7][10] = 1;

        //player placement 
        board[10][9] = 1; 
    }

    public void coins(){
        for (int i = 0; i < row; i++){
            for(int j = 0; j < column; j++){
                if(board[i][j] != 1){
                    System.out.println(".");
                }
            }
        }
    }
}