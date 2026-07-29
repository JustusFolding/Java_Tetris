/*
 * 3/11/24
 * Justus Folding
 * "[]" shaped TetrisBrick
 */

public class SquareBrick extends TetrisBrick{
    
    public SquareBrick(int center_column){
        
        this.numSegments = super.numSegments;
        this.colorNum = 3;
    }
    
    public void initPosition(int center_column){
        
        this.position = new int[][]{ {0,center_column-1},     // left to right
                                     {0,center_column},   // as if reading  
                                     {1,center_column-1},
                                     {1,center_column} };
        this.orientaton = 0;
    }
    
    public void rotate(){
        
        //this.position = this.position;
        //does not change when rotated
    }
    
    public void unrotate(){
        
        // does not do anything
    }
}
