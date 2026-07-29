/*
 * 4/25/24
 * Justus Folding
 * Class to draw the game in the TetrisWindow
 */

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TetrisDisplay extends JPanel{
    
    private TetrisGame game;
    private int start_x = 150;
    private int start_y = 60;
    private int cell_size = 15;
    private int delay = 300;
    private Timer timer;
    private boolean pause = false;
    private Color[] colors = new Color[] {Color.WHITE,Color.BLACK,
        new Color(0,255,255),new Color(255,255,0),new Color(128,0,128), 
        new Color(0,255,0),  new Color(255,0,0),  new Color(0,0,255), 
        new Color(255,127,0)};
        // 0 = white | 1 = black | 2 = cyan | 3 = yellow | 4 = purple |
        // 5 = green | 6 = red   | 7 = blue | 8 = orange
    
    public TetrisDisplay(TetrisGame game){
        
        this.game = game;
        
        timer = new Timer (delay, new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                cycleMove();
            }            
        });
        
        this.addKeyListener(new KeyAdapter(){
            public void keyPressed(KeyEvent ke){
                translateKey(ke);
            }
        });
        // Don't forget to bind the key listener to the keyboard
        this.setFocusable(true);
        this.setFocusTraversalKeysEnabled(false);
        
        timer.start();
    }
    
    public void paintComponent(Graphics g){
        
        super.paintComponent(g);
        
        drawWell(g);
        drawBackground(g);
        if (game.getState() == 1 || game.getState() == 0)
            drawFallingBrick(g);
        drawScore(g);
        if (game.getState() == -1)
            drawGameOver(g);
        
    }
    
    public void changeBrickColor(int brick, int color){
        
        //  Added 4/25/24 to UML by permission of C Anderson
        
        Color[] colorsCopy = new Color[] {Color.WHITE,Color.BLACK,
            new Color(0,255,255),new Color(255,255,0),new Color(128,0,128), 
            new Color(0,255,0),  new Color(255,0,0),  new Color(0,0,255), 
            new Color(255,127,0)};
        
        Color newColor = colorsCopy[color];
        
        colors[brick] = newColor;
    }
    
    private void drawFallingBrick(Graphics g){
                
        for (int seg=0; seg<game.getNumberSegs(); seg++){
            
            // start drawing in the center column
            int currentSegColumn = game.getSegCol(seg) * cell_size+ start_x;
            int currentSegRow = game.getSegRow(seg)*cell_size + start_y;
            
            g.setColor(colors [game.getFallingBrickColor()]);
            g.fillRect(currentSegColumn, currentSegRow, cell_size, cell_size);
            
            g.setColor(colors[1]);
            g.drawRect(currentSegColumn, currentSegRow, cell_size, cell_size);
            
            repaint();
        }
    }
    
    private void drawWell(Graphics g){
        
        int wellWidth = game.getCols()*cell_size;
        int wellDepth = game.getRows()*cell_size;
        int lWellWallX = start_x-cell_size;
        int WellWallY = wellDepth+cell_size;
        int rWellWallX = start_x+wellWidth;
        int wellBottomY = start_y+wellDepth;
        int wellBottomLength = wellWidth+cell_size;

        g.setColor(colors[0]);
        g.fillRect(start_x, start_y, wellWidth, wellDepth); // background

        g.setColor(colors[1]);
        g.fillRect(lWellWallX,start_y, cell_size, WellWallY); // left wall
        g.fillRect(rWellWallX, start_y, cell_size, WellWallY); // right wall
        g.fillRect(start_x, wellBottomY, wellBottomLength, cell_size); // bottom
    }
    
    private void drawScore(Graphics g){
        
        int scoreBoxWidth = 150;
        int scoreBoxHeight = 50;
        int scoreTextX = 25;
        int scoreTextY = 30;
        int fontSize = 20;
        String score = "Score: "+game.getScore();
        
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, scoreBoxWidth, scoreBoxHeight);
        
        g.setColor(Color.BLACK);
        g.drawRect(0, 0, scoreBoxWidth, scoreBoxHeight);
        
        Font scoreFont = new Font("Roboto",Font.PLAIN,fontSize);
        g.setFont(scoreFont);
        g.drawString(score, scoreTextX, scoreTextY);
        
    }
    
    private void drawGameOver(Graphics g){
        
        int gameOverBoxWidth = 275;
        int gameOverBoxHeight = 150;
        int gameOverStartX = 100;
        int gameOverStartY = 100;
        int gameOverTextX = 110;
        int gameOverTextY = 190;
        int gameOverFontSize = 50;
        int restartMessageFontSize = 10;
        Font gameOverFont = new Font ("Roboto", Font.PLAIN, gameOverFontSize);
        Font restartMessageFont = new Font("Roboto", Font.PLAIN, restartMessageFontSize);
        
        g.setColor(Color.WHITE);
        g.fillRect(gameOverStartX, gameOverStartY, gameOverBoxWidth, 
                gameOverBoxHeight);
        g.setColor(Color.BLACK);
        g.drawRect(gameOverStartX, gameOverStartY, gameOverBoxWidth, 
                gameOverBoxHeight);
        
        g.setColor(Color.BLACK);
        g.setFont(gameOverFont);
        g.drawString("Game Over",gameOverTextX,gameOverTextY);
        g.setFont(restartMessageFont);
        g.drawString("Press 'n' to play again",(gameOverTextX+80),(gameOverTextY+20));
        
    }
    
    private void translateKey(KeyEvent ke){
        
        int keyCode = ke.getKeyCode();
        switch(keyCode){
        
            case KeyEvent.VK_DOWN:
                game.makeMove('X');
                break;                
            case KeyEvent.VK_S:
                game.makeMove('X');
                break;
            case KeyEvent.VK_UP: // up to rotate
                game.makeMove('S'); // S for spin
                break;
            case KeyEvent.VK_W:
                game.makeMove('S');
                break;
            case KeyEvent.VK_RIGHT:
                game.makeMove('R');
                break;
            case KeyEvent.VK_D:
                game.makeMove('R');
                break;
            case KeyEvent.VK_LEFT:
                game.makeMove('L');
                break;
            case KeyEvent.VK_A:
                game.makeMove('L');
                break;
            case KeyEvent.VK_SPACE:
                determinePauseState();
                break;
            case KeyEvent.VK_N:
                game.newGame();
                timer.start();
                break;
            case KeyEvent.VK_P:
                game.makeMove('P');
                break;
            case KeyEvent.VK_O:
                game.makeMove('O');
                break;
        }
    }
    
    private void determinePauseState(){
        if (pause == false ){
            timer.stop();
            pause = true;
        }
        else if (pause = true){
            timer.start();
            pause = false;
        }
    }
    
    private void drawBackground(Graphics g){
        
        for (int row=0; row<game.getRows(); row++){
            for (int col=0; col<game.getCols(); col++){
            
                int backGroundColor = game.fetchBoardPosition(row,col);
                
                g.setColor(colors[backGroundColor]);
                g.fillRect(col*cell_size+start_x,row*cell_size+start_y,
                        cell_size,cell_size);
                
                if (col != 0 && game.fetchBoardPosition(row, col-1) != 0){
                    int prevCol = col-1;
                    int prevRow = row-1;
                    g.setColor(colors[1]);
                    g.drawRect(prevCol*cell_size+start_x,row*cell_size+start_y,
                            cell_size,cell_size);
                }
                
                if (row != 0 && game.fetchBoardPosition(row-1, col) != 0){
                    int prevCol = col-1;
                    int prevRow = row-1;
                    g.setColor(colors[1]);
                    g.drawRect(col*cell_size+start_x,prevRow*cell_size+start_y,
                            cell_size,cell_size);
                }
            } 
        }
    }
    
    private void cycleMove(){
        
        game.makeMove('D');
        
        if (game.getState() == -1){
            timer.stop();
        }
        if (game.getState() == 0)
            timer.stop();
        
        repaint();
    }
   
}
