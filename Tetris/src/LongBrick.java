/*
 * 3/23/24
 * Justus Folding
 * "|" shaped TetrisBrick
 */

public class LongBrick extends TetrisBrick{
    
    public LongBrick(int center_column){
        
        this.numSegments = super.numSegments;
        this.colorNum = 2;
    }
    
    public void initPosition(int center_column){
        
        this.position = new int[][]{ {0,center_column-2}, // left to right
                                     {0,center_column-1},   // as if reading  
                                     {0,center_column},
                                     {0,center_column+1} };
        this.orientaton = 0;
    }
    
    public void rotate(){
        
        int currentCol = this.position[2][1];
        int currentRow = this.position[2][0];
        
        if (this.orientaton == 0){
            
            this.position = new int[][]{ {currentRow-2,currentCol}, // left to right
                                     {currentRow-1,currentCol},   // as if reading  
                                     {currentRow,currentCol},
                                     {currentRow+1,currentCol} };
            this.orientaton += 1;
        }
        
        else if(this.orientaton == 1){
            
            this.position = new int[][]{ {currentRow,currentCol+2}, // left to right
                                     {currentRow,currentCol+1},   // as if reading  
                                     {currentRow,currentCol},
                                     {currentRow,currentCol-1} };
            this.orientaton += 1;
            
        }
        
        else if(this.orientaton == 2){
            
            this.position = new int[][]{ {currentRow+2,currentCol}, // left to right
                                     {currentRow+1,currentCol},   // as if reading  
                                     {currentRow,currentCol},
                                     {currentRow-1,currentCol} };
            this.orientaton += 1;
        }
        
        else {
            
            this.position = new int[][]{ {currentRow,currentCol-2}, // left to right
                                     {currentRow,currentCol-1},   // as if reading  
                                     {currentRow,currentCol},
                                     {currentRow,currentCol+1} };
            this.orientaton = 0;
        }
    }
    
    public void unrotate(){
        
        this.rotate();
        this.rotate();
        this.rotate();
    }
}
