/*
 * 4/25/24
 * Justus Folding
 * The logic of the Tetris Game
 */

import java.util.*;
import java.io.*;
import javax.swing.*;

public class TetrisGame {
    
    private TetrisBrick fallingBrick;
    private int[][] background;
    private int rows;
    private int cols;
    private int numBrickTypes = 6;
    private Random randomGen;
    private int state = 1;
    private int score;
    
    public TetrisGame(int rows, int cols){
        
        this.rows = rows;
        this.cols = cols;
        
        initBoard();
        
        randomGen = new Random();
        
        spawnBrick();   
    }
    
    public void initBoard(){
        
        this.background = new int[rows][cols];
        
    }
    
    public void newGame(){
        
        initBoard();
        spawnBrick();
        state = 1;
        score = 0;
    }
    
    public int fetchBoardPosition(int row, int col){
    
        return background[row][col];
    }
    
    private void transferColor(){
                
        for (int row=0; row<rows; row++){
            for (int col=0; col<cols; col++){
                for (int seg=0; seg<fallingBrick.numSegments; seg++){
                    
                    int segmentRow = fallingBrick.position[seg][0];
                    int segmentCol = fallingBrick.position[seg][1];
                    
                    if (row == segmentRow && col == segmentCol){
                        
                        background[row][col] = fallingBrick.getColorNumber();
                    }
                }
            }
        }
    }

    private void spawnBrick(){
        
        int randomNewBrick = 2+randomGen.nextInt(numBrickTypes+1);

        int center_column = cols/2 + 1;

        switch (randomNewBrick)
        {
            case 2:
                fallingBrick = new LongBrick(center_column);
                break;
            case 3:
                fallingBrick = new SquareBrick(center_column);
                break;
            case 4:
                fallingBrick = new StackBrick(center_column);
                break;
            case 5:
                fallingBrick = new EssBrick(center_column);
                break;
            case 6:
                fallingBrick = new ZeeBrick(center_column);
                break;
            case 7:
                fallingBrick = new JayBrick(center_column);
                break;
            case 8:
                fallingBrick = new ElBrick(center_column);
                break;
        }
        
        fallingBrick.initPosition(center_column);
        
        if (validateMove() == false)
            endGame();

    }
        
    public void makeMove(char moveCode){
        
        if (moveCode == 'D'){
            fallingBrick.moveDown();
            if (validateMove() == false){
                fallingBrick.moveUp();
                transferColor();
                calculateFullRows();
                spawnBrick();
            }
        }
        
        if (moveCode == 'R'){
            fallingBrick.moveRight();
            if (validateMove() == false)
                fallingBrick.moveLeft();
        }
        
        if (moveCode == 'L'){
            fallingBrick.moveLeft();
            if (validateMove() == false)
                fallingBrick.moveRight();
        }
        
        if (moveCode == 'S'){
            fallingBrick.rotate();
            if (validateMove() == false)
                fallingBrick.unrotate();
        }
        
        if (moveCode == 'X')
            sonicDrop();
        
        if (moveCode == 'P')
            saveToFile();
        
        if (moveCode == 'O')
            retrieveFromFile();
    }
    
    private void calculateFullRows(){

        int topRow = findBrickTopRow();
        int lowRow = findBrickLowRow();
        int deletedRows = 0;
            
        while(topRow<=lowRow){
            
            if (isRowFull(topRow) == true){
                clearRow(topRow);
                deletedRows += 1;
                copyAboveRowsDown(topRow);
            }
            topRow ++;
        }
        incrementPoints(deletedRows);
    }
    
    private int findBrickTopRow(){
        
        int rowVal = getSegRow(0);
        
        for(int seg=0; seg<getNumberSegs(); seg++){ // from 0 to 3
            if (getSegRow(seg) < rowVal)
                rowVal = getSegRow(seg);
        }
        return rowVal;        
    }
    
    private int findBrickLowRow(){
        
        int rowVal = getSegRow(0);
        
        for (int seg=0; seg<getNumberSegs(); seg++){ // from 0 to 3
            if (getSegRow(seg) > rowVal)
                rowVal = getSegRow(seg);
        }
        return rowVal;
    }
    
    private boolean isRowFull(int curRow){
        
        boolean isFull = true;
        
        for (int col=0; col<cols; col++){
            if (background[curRow][col] == 0)
                isFull = false;
        }
        return isFull;
    }
    
    private void clearRow(int curRow){
        
        for(int col=0; col<cols; col++){
            background[curRow][col] = 0;
        }
    }
    
    private void copyAboveRowsDown(int curRow){
        
        for (int row=curRow; row>0; row--){ // from bottom to top / high to low
            
            int nextRow = row-1;
            for (int col=0; col<cols; col++){ // from left to right
                
                background[row][col] = background[nextRow][col];
            }
            clearRow(nextRow);
        }
    }
    
    private void incrementPoints(int rowsDeleted){
        
        int once = 100;
        int twice = 300;
        int thrice = 600;
        int tetris = 1200;
        
        
        switch(rowsDeleted){
            
            case 1:
                score += once;
                break;
            case 2:
                score += twice;
                break;
            case 3:
                score += thrice;
                break;
            case 4: 
                score += tetris;
                break;
            default:
                score += 0;
                break;
        }
    }
    
    private boolean validateMove(){
        
        for(int seg=0; seg<fallingBrick.numSegments; seg++){
            
            int segmentRow = getSegRow(seg);
            int segmentCol = getSegCol(seg);
            
            if (segmentRow == rows || segmentRow < 0){
                return false;
            } 
            if (segmentCol >= cols  || segmentCol < 0){
                return false;
            }
                      
           for (int row=0; row<rows; row++){
                for (int col=0; col<cols; col++){
                    
                    if (background[row][col] != 0 
                            && segmentRow == row && segmentCol == col)
                        return false;
                }
           }
        }
        return true;
    }
    
    private void endGame(){
        
        state = -1;
        
        TetrisLeaderboard leaderboard = new TetrisLeaderboard();
        
        if (score > leaderboard.fetchLowScore()){
            
            leaderboard.addScore(score);
            
        }
    }
    
    private void sonicDrop(){
        
        for (int seg=0; seg < fallingBrick.numSegments; seg++){
            for (int row=getSegRow(seg); row < rows; row++){
                
                fallingBrick.moveDown();
                if (validateMove() == false)
                    fallingBrick.moveUp();
            }
        }
    }
    
    public int getFallingBrickColor(){
        
        return fallingBrick.getColorNumber(); 
    }
    
    public int getNumberSegs(){
        
        return fallingBrick.numSegments;
    }
    
    public int getSegRow(int segNumber){
        
        return fallingBrick.position[segNumber][0];   
    }
    
    public int getSegCol(int segNumber){
        
        return fallingBrick.position[segNumber][1];
    }

    public int getRows() {
        
        return rows;
        
    }

    public int getCols() {
        
        return cols;
        
    }

    public int getNumBrickTypes() {
        return numBrickTypes;
    }
    
    public int getState(){
        return state;
    }
    
    public int getScore(){
            return score;
    }
    
    public String toString(){

        String data  = ""+rows+" "+cols+" "+score+"\n\n";
        
        data += fallingBrick.toString()+"\n";
        
        for (int row=0; row<rows; row++){
            for (int col=0; col<cols; col++){
                data += background[row][col]+" ";
            }
            data +="\n";
        }
        return data;
    }
    
    public void saveToFile(){
        
        state = 0;
        
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.showSaveDialog(fileChooser);
        
        try{
            
            FileWriter dataWriter = 
                    new FileWriter(fileChooser.getSelectedFile()+".tet");
            dataWriter.write(toString());
            dataWriter.close();
            
        }
        catch(IOException ioe){
            String error = "Error writing file";
            JOptionPane.showMessageDialog(null, error, 
                    "JFolding: Can't read file",
                    JOptionPane.ERROR_MESSAGE,null);
        }
        
        state = 1;
    }
    
    public void retrieveFromFile(){
        
        state = 0;
        
        JFileChooser chooseFile = new JFileChooser();
        chooseFile.showOpenDialog(chooseFile);
        
        try{
            
            File file = chooseFile.getSelectedFile();
            
            Scanner dataReader = new Scanner(file);
            dataReader.useDelimiter(" |\\n");
            
            while(dataReader.hasNext()){
                
                rows = dataReader.nextInt();
                cols = dataReader.nextInt();
                score = dataReader.nextInt();
                String skip = dataReader.next();
                int colorNum = dataReader.nextInt();
                int orientation = dataReader.nextInt();
                
                int center_column = cols/2 + 1;
                
                switch(colorNum){
                    
                    case 2:
                        fallingBrick = new LongBrick(center_column);
                        break;
                    case 3:
                        fallingBrick = new SquareBrick(center_column);
                        break;
                    case 4:
                        fallingBrick = new StackBrick(center_column);
                        break;
                    case 5:
                        fallingBrick = new EssBrick(center_column);
                        break;
                    case 6:
                        fallingBrick = new ZeeBrick(center_column);
                        break;
                    case 7:
                        fallingBrick = new JayBrick(center_column);
                        break;
                    case 8:
                        fallingBrick = new ElBrick(center_column);
                        break;
                }
                
                fallingBrick.orientaton = orientation;
                fallingBrick.colorNum = colorNum;                
                
                for (int seg=0; seg<fallingBrick.numSegments; seg++){
                    for (int col = 0; col<2; col++){
                        
                        fallingBrick.position[seg][col] = dataReader.nextInt();
                    }
                    skip = dataReader.next();
                }
                skip = dataReader.next();
                
                for (int row=0; row<rows; row++){
                    for (int col=0; col<cols; col++){
                        
                        background[row][col] = dataReader.nextInt();
                    }
                    skip = dataReader.next();
                }
            }
            
            dataReader.close();
            state = 1;
        }
        catch(FileNotFoundException e){
            
            String noSaveFile = "Cannot find last save file";
            
            JOptionPane.showMessageDialog(null, noSaveFile, 
                    "JFolding: No Save File", JOptionPane.ERROR_MESSAGE);
        }
        catch(NullPointerException e){
            
            String error = "No File Selected";
            JOptionPane.showMessageDialog(null, error, 
                    "JFolding: No File Selected",JOptionPane.ERROR_MESSAGE,                         null);
        }
        
    }
}