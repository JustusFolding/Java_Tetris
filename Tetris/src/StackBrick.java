/*
 * 3/23/24
 * Justus Folding
 * "T" shaped TetrisBrick
 */

public class StackBrick extends TetrisBrick{
    
    public StackBrick(int center_column){
        
        this.numSegments = super.numSegments;
        this.colorNum = 4;
    }
    
    public void initPosition(int center_column){
        
        this.position = new int[][]{ {0,center_column-2},     // Left arm
                                     {0,center_column-1},     // Body
                                     {0,center_column},       // Right arm
                                     {1,center_column-1} };   // Legs
        this.orientaton = 0;
    }
    
    public void rotate(){
        
        int currentColumn = this.position[1][1];
        int currentRow = this.position[1][0];
        
        if (this.orientaton == 0){
            
            this.position = new int[][]{ {currentRow-1,currentColumn},   // Left arm
                                         {currentRow,currentColumn},     // Body
                                         {currentRow+1,currentColumn},   // Right arm
                                         {currentRow,currentColumn-1} };   // Legs
            this.orientaton += 1;
            
        }
        else if (this.orientaton == 1){
            
            this.position = new int[][]{ {currentRow,currentColumn+1},   // Left arm
                                         {currentRow,currentColumn},     // Body
                                         {currentRow,currentColumn-1},   // Right arm
                                         {currentRow-1,currentColumn} };   // Legs
            this.orientaton += 1;
            
        }
        else if (this.orientaton == 2){
            
            this.position = new int[][]{ {currentRow+1,currentColumn},   // Left arm
                                         {currentRow,currentColumn},     // Body
                                         {currentRow-1,currentColumn},   // Right arm
                                         {currentRow,currentColumn+1} };   // Legs
            this.orientaton += 1;
            
        }
        else{
            
            this.position = new int[][]{ {currentRow,currentColumn-1},   // Left arm
                                         {currentRow,currentColumn},     // Body
                                         {currentRow,currentColumn+1},   // Right arm
                                         {currentRow+1,currentColumn} };   // Legs
            this.orientaton = 0;
        }
        
    }
    
    public void unrotate(){
        
        this.rotate();
        this.rotate();
        this.rotate();
    }
}
