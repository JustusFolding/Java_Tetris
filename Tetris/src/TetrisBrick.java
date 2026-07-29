/*
 * 4/24/24
 * Justus Folding
 * Abstract class for all other tetris bricks
 */

import java.awt.*;

abstract class TetrisBrick {
    
    protected int numSegments = 4;
    protected int[][] position = new int[numSegments][2];
    protected Color color;
    protected int colorNum;
    protected int orientaton;
    
    public TetrisBrick (){
        
    }
    
    public int getColorNumber(){
        
        return colorNum;
    }
    
    public abstract void initPosition(int center_column);
    
    public abstract void rotate();
    
    public abstract void unrotate();
    
    public void moveLeft(){
        
        for (int seg=0; seg<this.numSegments; seg++){
            
            // subtract 1 from the column
            this.position[seg][1] -= 1;
        }
    }
    
    public void moveRight(){
        
        for (int seg=0; seg<this.numSegments; seg++){
            
            // add 1 to the column
            this.position[seg][1] += 1;
        }
    }
    
    public void moveDown(){
        
        for (int seg=0; seg<this.numSegments; seg++){
            
            // add 1 to the row
            this.position[seg][0] += 1;
        }
    }
    
    public void moveUp(){
        
        for (int seg=0; seg<this.numSegments; seg++){
            
            // subtract 1 from the column
            this.position[seg][0] -= 1;
        }
    }
    
    public String toString(){
        String data = ""+colorNum+" "+orientaton+"\n";
        
        for (int row=0; row<numSegments; row++){
            for (int col=0; col<2; col++){
                data += position[row][col]+" ";
            }
            data += "\n";
        }
        
        return data;
    }
}
