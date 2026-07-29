/*
 * 3/23/24
 * Justus Folding
 * "Z" shaped TetrisBrick
 */

public class ZeeBrick extends TetrisBrick{
    
    public ZeeBrick(int center_column){
        
        this.numSegments = super.numSegments;
        this.colorNum = 6;
    }
    
    public void initPosition(int center_column){
        
        this.position = new int[][]{ {0,center_column-2},     // left to right
                                     {0,center_column-1},       // as if reading  
                                     {1,center_column-1},
                                     {1,center_column} };  
        this.orientaton = 0;
    }
    
    public void rotate(){
        
        int currentCol = this.position[1][1];
        int currentRow = this.position[1][0];
        
        if (this.orientaton == 0){
            
            this.position = new int[][]{ {currentRow-1,currentCol},     // head
                                         {currentRow,currentCol},       // center  
                                         {currentRow,currentCol-1},
                                         {currentRow+1,currentCol-1} };  // tail
            this.orientaton += 1;
        }
        
        else if (this.orientaton ==1){
            
            this.position = new int[][]{ {currentRow,currentCol+1},     // head
                                         {currentRow,currentCol},       // center  
                                         {currentRow-1,currentCol},
                                         {currentRow-1,currentCol-1} };  // tail
            this.orientaton += 1;
        }
        
        else if (this.orientaton == 2){
            
            this.position = new int[][]{ {currentRow+1,currentCol},     // head
                                         {currentRow,currentCol},       // center  
                                         {currentRow,currentCol+1},
                                         {currentRow-1,currentCol+1} };  // tail
            this.orientaton += 1;
        }
        
        else{
            
            this.position = new int[][]{ {currentRow,currentCol-1},     // head
                                         {currentRow,currentCol},       // center  
                                         {currentRow+1,currentCol},
                                         {currentRow+1,currentCol+1} };  // tail
            this.orientaton = 0;
        }
    }
    
    public void unrotate(){
        
        this.rotate();
        this.rotate();
        this.rotate();
    }
}
