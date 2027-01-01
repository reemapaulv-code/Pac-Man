package com.PacMan;
import java.awt.Graphics;
//to process gifs 
import java.awt.Image;
import javax.swing.ImageIcon;

public class Ghosts extends Player{

    //pinky's attributes 
    int pinkyRow; 
    int pinkyColumn;
    Image pinkyLeft; 
    Image pinkyRight;
    Image pinkyUp;
    Image pinkyDown;
    Image currentPinky; 

    //blinky's attributes 
    int blinkyRow;
    int blinkyColumn; 
    Image blinkyLeft; 
    Image blinkyRight;
    Image blinkyUp;
    Image blinkyDown;
    Image currentBlinky;

    //inky's attributes 
    int inkyRow;
    int inkyColumn; 
    Image inkyLeft; 
    Image inkyRight;
    Image inkyUp;
    Image inkyDown;
    Image currentInky;


    public Ghosts(){
        //pinky location
        pinkyRow = 7;
        pinkyColumn = 8;
        //blinky location 
        blinkyRow = 7;
        blinkyColumn = 9; 
        //inky location 
        inkyRow = 7;
        inkyColumn = 10;  

        loadSprite();
    }

    //loading pinky ghost sprites from resource folder 
    @Override
    public void loadSprite(){
            //pinky gifs
            pinkyLeft = new ImageIcon(getClass().getResource("/ghostSprites/Arcade - Pac-Man - General Sprites - Pinky (Left).gif")).getImage();
            pinkyRight = new ImageIcon(getClass().getResource("/ghostSprites/Arcade - Pac-Man - General Sprites - Pinky (Right).gif")).getImage();
            pinkyUp = new ImageIcon(getClass().getResource("/ghostSprites/Arcade - Pac-Man - General Sprites - Pinky (Up).gif")).getImage();
            pinkyDown = new ImageIcon(getClass().getResource("/ghostSprites/Arcade - Pac-Man - General Sprites - Pinky (Down).gif")).getImage();

            //blinky gifs 
            blinkyLeft = new ImageIcon(getClass().getResource("/ghostSprites/Arcade - Pac-Man - General Sprites - Blinky (Left).gif")).getImage();
            blinkyRight = new ImageIcon(getClass().getResource("/ghostSprites/Arcade - Pac-Man - General Sprites - Blinky (RIght).gif")).getImage();
            blinkyUp = new ImageIcon(getClass().getResource("/ghostSprites/Arcade - Pac-Man - General Sprites - Blinky (Up).gif")).getImage();
            blinkyDown = new ImageIcon(getClass().getResource("/ghostSprites/Arcade - Pac-Man - General Sprites - Blinky (Down).gif")).getImage();

            //inky gifs 
            inkyLeft = new ImageIcon(getClass().getResource("/ghostSprites/Arcade - Pac-Man - General Sprites - Inky (Left).gif")).getImage();
            inkyRight = new ImageIcon(getClass().getResource("/ghostSprites/Arcade - Pac-Man - General Sprites - Inky (RIght).gif")).getImage();
            inkyUp = new ImageIcon(getClass().getResource("/ghostSprites/Arcade - Pac-Man - General Sprites - Inky (Up).gif")).getImage();
            inkyDown = new ImageIcon(getClass().getResource("/ghostSprites/Arcade - Pac-Man - General Sprites - Inky (Down).gif")).getImage();

            //set default ghosts  
            currentPinky = pinkyLeft;
            currentBlinky = blinkyLeft;
            currentInky = inkyLeft;
    }
}