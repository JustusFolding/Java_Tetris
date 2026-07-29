/*
 * 3/23/24
 * Justus Folding
 * "L" shaped Tetris Brick
 */

public class ElBrick extends TetrisBrick{
    
    public ElBrick(int center_column){
        
        this.numSegments = super.numSegments;
        this.colorNum = 8;
    }
    
    public void initPosition(int center_column){
        
        this.position = new int[][]{ {0,center_column-1}, // left to right
                                     {1,center_column-1},   // as if reading  
                                     {2,center_column-1},
                                     {2,center_column} };
        this.orientaton = 0;
    } 
    
    public void rotate(){
        
        int currentCol = this.position[1][1];
        int curentRow = this.position[1][0];
        
        if (this.orientaton == 0){
            
            this.position = new int[][]{ {curentRow,currentCol+1}, 
                                         {curentRow,currentCol},   // center 
                                         {curentRow,currentCol-1},
                                         {curentRow+1,currentCol-1} }; // panhandle
            
            this.orientaton += 1;
        }
        
        else if (this.orientaton == 1){
            
            this.position = new int[][]{ {curentRow+1,currentCol}, 
                                         {curentRow,currentCol},   // center 
                                         {curentRow-1,currentCol},
                                         {curentRow-1,currentCol-1} }; // panhandle
            
            this.orientaton += 1;
        }
        
        else if (this.orientaton == 2){
            
            this.position = new int[][]{ {curentRow,currentCol-1}, 
                                         {curentRow,currentCol},   // center 
                                         {curentRow,currentCol+1},
                                         {curentRow-1,currentCol+1} }; // panhandle
            
            this.orientaton += 1;
        }
        
        else{
            
            this.position = new int[][]{ {curentRow-1,currentCol}, 
                                         {curentRow,currentCol},   // center 
                                         {curentRow+1,currentCol},
                                         {curentRow+1,currentCol+1} }; // panhandle
            
            this.orientaton = 0;
        }
    }
    
    public void unrotate(){
        
        this.rotate();
        this.rotate();
        this.rotate();
    }
    
}
