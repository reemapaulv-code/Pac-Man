package com.PacMan;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Player{

    //player position 
    int row;
    int column; 
    int width;
    int height; 
    BufferedImage playerLeft;
    BufferedImage playerRight;
    BufferedImage playerUp;
    BufferedImage playerDown;


    public Player(){
        row = 10;
        column = 9; 
        loadSprite();
    }

    //loading player sprites from resource folder 
    public void loadSprite(){
        try {
            playerLeft = ImageIO.read(getClass().getResourceAsStream("/playerSprites/pacmanLeft.png"));
            playerRight = ImageIO.read(getClass().getResourceAsStream("/playerSprites/pacmanRight.png"));
            playerUp = ImageIO.read(getClass().getResourceAsStream("/playerSprites/pacmanUp.png"));
            playerDown = ImageIO.read(getClass().getResourceAsStream("/playerSprites/pacmanDown.png"));

        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Could not load player sprite!");
            e.printStackTrace();
        }
    }
}