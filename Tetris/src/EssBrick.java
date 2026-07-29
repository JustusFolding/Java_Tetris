/*
 * 3/23/24
 * Justus Folding
 * "S" shaped tetris brick
 */

public class EssBrick extends TetrisBrick{
    
    public EssBrick(int center_column){
        
        this.numSegments = super.numSegments;
        this.colorNum = 5;
    }
    
    public void initPosition(int center_column){
        
        this.position = new int[][]{ {0,center_column-1}, // left to right
                                     {0,center_column},   // as if reading  
                                     {1,center_column-2},
                                     {1,center_column-1} };
        this.orientaton = 0;
    }
    
    public void rotate(){
        
        int currentColumn = this.position[0][1];
        int currentrow = this.position[0][0];
        
        if (this.orientaton == 0){
            
            this.position = new int[][]{ {currentrow,currentColumn}, // center
                                         {currentrow+1,currentColumn},    // head
                                         {currentrow-1,currentColumn-1}, // tail
                                         {currentrow,currentColumn-1} }; // lower body
            this.orientaton += 1;
        }
        
        else if (this.orientaton == 1){
            
            this.position = new int[][]{ {currentrow,currentColumn}, // center
                                         {currentrow,currentColumn-1},    // head
                                         {currentrow-1,currentColumn+1}, // tail
                                         {currentrow-1,currentColumn} }; // lower body
            this.orientaton += 1;
        }
        
        else if (this.orientaton == 2){
            
            this.position = new int[][]{ {currentrow,currentColumn}, // center
                                         {currentrow-1,currentColumn},    // head
                                         {currentrow+1,currentColumn+1}, // tail
                                         {currentrow,currentColumn+1} }; // lower body
            this.orientaton += 1;
        }
        
        else{
            
            this.position = new int[][]{ {currentrow,currentColumn}, // center
                                         {currentrow,currentColumn+1},    // head
                                         {currentrow+1,currentColumn-1}, // tail
                                         {currentrow+1,currentColumn} }; // lower body
            this.orientaton = 0;
        }
    }
    
    public void unrotate(){
        
        this.rotate();
        this.rotate();
        this.rotate();
    }
}
