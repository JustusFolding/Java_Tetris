/*
 * 4/25/24 | JCFolding | Leaderboard Class to track and register high scores
 * Launched by the game class when a new score qualifies
 */

import java.io.*;
import java.util.*;
import javax.swing.*;

public class TetrisLeaderboard {
    
    private int numHighScores = 10;
    private int[] scores = new int[numHighScores];
    private String[] names = new String[numHighScores];
    
    public TetrisLeaderboard(){
        
        String fileName = "TetrisLeaderboard.txt";
        
        File leaderboardFile = new File(fileName);
        
        try{
            Scanner fileReader = new Scanner (leaderboardFile);

            while (fileReader.hasNext()){
                               
                int position = fileReader.nextInt()-1;
                
                int scoreVal = fileReader.nextInt();
                
                String name = fileReader.next();
                
                
                scores[position] = scoreVal;
                names[position] = name;
                
            }
        }
        catch(FileNotFoundException e){
            scores = new int[numHighScores];
            names = new String[numHighScores];
        }
    }
    
    public void addScore(int newScore){
        
        int nameLength = 3;
        
        int scoreToEnter = newScore;
        int scoreInRotation = 0;
        
        // already checked if score is higher than the lowest score
        // so we know we need to prompt fot the players name
        String nameToEnter = (JOptionPane.showInputDialog(null, 
                "Congratulations!\n\nYou made it onto the leaderboard!\n\n"
                + "Enter your name, The first three characters will be shown", 
                "J Folding: Name Entry", 
                JOptionPane.INFORMATION_MESSAGE))
               .substring(0, nameLength).replaceAll("\\s+", "");
        String nameInRotation = "";
        
        int dex=0;
        while(dex<scores.length){
            if (scoreToEnter >= scores[dex]){
                
                scoreInRotation = scores[dex]; // copy lower score
                nameInRotation = names[dex];
                
                scores[dex] = scoreToEnter; // enter higher score in list
                names[dex] = nameToEnter;
                
                scoreToEnter = scoreInRotation; // ready lower score to replace
                nameToEnter = nameInRotation;     
            }
            dex++;
        }
        saveLeaderboard();
    }
    
    public int fetchLowScore(){
        return scores[scores.length-1];
    }
    
    public void clear(){
        
        for (int dex = 0; dex < scores.length; dex++){
            scores[dex] = 0;
            names[dex] = "N/A";
        }
        saveLeaderboard();
    }
    
    public String toString(){
        String leaderboard = "";
        
        for (int index=0; index < scores.length; index++){
            
            leaderboard += (index+1)+".   Score: "
                    +scores[index]+"   Name: "+names[index]+"\n";
        }
        
        return leaderboard;
    }
    
    private void saveLeaderboard(){
        
        String data = "";
        for (int index=0; index < scores.length; index++){
            
            data += (index+1)+" "+scores[index]+" "+names[index]+"\n";
            
        }
        
        File leaderboardFile = new File ("TetrisLeaderboard.txt");

        try{
            
            FileWriter dataWriter = new FileWriter(leaderboardFile);
            dataWriter.write(data);
            dataWriter.close();
        }
        catch(IOException ioe){
            String error = "Error writing file";
        }
    }
}
