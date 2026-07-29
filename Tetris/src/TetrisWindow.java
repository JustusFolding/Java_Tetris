/*
 * 4/25/24
 * Justus Folding
 * Class to show the drawn tetris game 
 */

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TetrisWindow extends JFrame{
    
    private TetrisGame game;
    private TetrisDisplay display;
    private int win_width = 500;
    private int win_height = 500;
    private int game_rows = 20;
    private int game_cols = 12;    
    
    public TetrisWindow(){
        
        game = new TetrisGame(game_rows,game_cols);
        display = new TetrisDisplay(game);
        
        this.setTitle("J Folding: Tetris");
        this.setSize(win_width,win_height);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        this.add(display,BorderLayout.CENTER);
        
        makeMenuBar();
        
        this.setVisible(true);
    }
    
    private void makeMenuBar(){
        
        JMenuBar optionMenu = new JMenuBar();
        
        JMenu gameMenu = new JMenu("Game");
        JMenu displayOptions = new JMenu("Display");
        JMenu options = new JMenu("Options");
        
        JMenu leaderboard = new JMenu("Leaderboard");
        
        JMenuItem showLeaderboard = new JMenuItem("Show Leaderboard");
        JMenuItem clearLeaderboard = new JMenuItem("Clear Leaderboard");
        JMenuItem instructions = new JMenuItem("Show Instructions");
        JMenuItem windowSize = new JMenuItem("Size of Window");
        JMenuItem wellSize = new JMenuItem("Size of well");
        JMenuItem brickColors = new JMenuItem("Change Color of Bricks");
        JMenuItem saveGame = new JMenuItem("save Game");
        JMenuItem loadGame = new JMenuItem("Load Game");
        JMenuItem newGame = new JMenuItem("New Game");
        
        options.add(saveGame);
        options.add(loadGame);
        options.add(newGame);
        displayOptions.add(windowSize);
        displayOptions.add(wellSize);
        displayOptions.add(brickColors);
        leaderboard.add(showLeaderboard);
        leaderboard.add(clearLeaderboard);
        gameMenu.add(instructions);
        gameMenu.add(leaderboard);
        
        saveGame.addActionListener(new ActionListener(){
           public void actionPerformed(ActionEvent ae){
               game.saveToFile();
           } 
        });
        
        loadGame.addActionListener(new ActionListener(){
           public void actionPerformed(ActionEvent ae){
               game.retrieveFromFile();
           } 
        });
        
        newGame.addActionListener(new ActionListener(){
           public void actionPerformed(ActionEvent ae){
               game.newGame();
           } 
        });
                
        showLeaderboard.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                showLeaderboard();
            }
        });
        
        clearLeaderboard.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                clearLeaderboard();
            }
        });
        
        instructions.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                showInstructionPanel();
            }
        });
        
        windowSize.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                changewindowSize();
            }
        });
        
        wellSize.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                changewellSize();
            }
        });
        
        brickColors.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                changebrickColors();
            }
        });
        
        optionMenu.add(gameMenu);
        optionMenu.add(displayOptions);
        optionMenu.add(options);
        
        this.setJMenuBar(optionMenu);
        
    }
    
    private void showLeaderboard(){
        
        TetrisLeaderboard leaderboard = new TetrisLeaderboard();
        
        String leaderboardData = leaderboard.toString();
        
        JOptionPane.showMessageDialog(rootPane, leaderboardData, 
                "JFolding: Leaderboard", JOptionPane.INFORMATION_MESSAGE);
        
    }
    
    private void clearLeaderboard(){
        
        TetrisLeaderboard leaderboard = new TetrisLeaderboard();
        
        leaderboard.clear();
        
        JOptionPane.showMessageDialog(rootPane, "Leaderboard has been cleared", 
                "JFolding: Leaderboard", JOptionPane.INFORMATION_MESSAGE);
        
    }
    
    private void showInstructionPanel(){
        
        String instructions = "<html>These are the instructions<br/><br/>"
            + "Use left and right arrow keys to move brick.<br/>"
            + "Use bricks to fill in any empty spaces & destroy full rows<br/>"
            + "Press the down arrow key to move brick down immediately.<br/>"
            + "Score will increase according to how many rows are destroyed"
            + "<br/> press \"spacebar\" to pause the downward movement<br/>"
            + "press \"n\" to start a new game<br/>"
            + "press the up arrow to rotate bricks clockwise<br/>"
            + "press \"o\" to open a saved game from file<br/>"
            + "proess \"p\" to save your game to a file</html>";
        
        JOptionPane.showMessageDialog(rootPane,instructions,"Instructions",1);
        
    }
    
    private void changewindowSize(){
        
        String width = "How wide do you want your window? Default is 500";
        JLabel widthText = new JLabel(width);
        String height = "How tall do you want your window? Default is 500";
        JLabel heightText = new JLabel(height);
        
        JTextField widthVal = new JTextField();
        JTextField heightVal = new JTextField();
        
        JComponent[] userEntries = new JComponent[]{
            widthText,widthVal,
            heightText,heightVal};
        
        int newWidth;
        int newHeight;
        
        while(true){
        
            JOptionPane.showMessageDialog(rootPane, userEntries, 
                    "J Folding: Window size", JOptionPane.INFORMATION_MESSAGE);
            
            try{
                
                newWidth = Integer.parseInt(widthVal.getText());
                newHeight = Integer.parseInt(heightVal.getText());
                break;
            }
            catch(NumberFormatException e){
                
                JOptionPane.showMessageDialog(rootPane, userEntries, 
                    "J Folding: Window size", JOptionPane.INFORMATION_MESSAGE);
            }
        }
        
        win_width = newWidth;
        win_height = newHeight;
        
        this.setSize(newWidth,newHeight);
    }
    
    private void changewellSize(){
        
        String rows = "How many rows do you want your well to have?"
                + " Default is 20";
        JLabel rowsText = new JLabel(rows);
        String cols = "How many columns do you want your well to have?"
                + " Default is 12";
        JLabel colsText = new JLabel(cols);
        
        JTextField numRows = new JTextField();
        JTextField numCols = new JTextField();
        
        JComponent[] userEntries = new JComponent[]{
            rowsText,numRows,
            colsText,numCols};
        
        int newRows;
        int newCols;
        while(true){
            
            JOptionPane.showMessageDialog(rootPane, userEntries, 
                    "J Folding: Well size", JOptionPane.INFORMATION_MESSAGE);
            try{
                newRows = Integer.parseInt(numRows.getText());
                newCols = Integer.parseInt(numCols.getText());
                break;
            }
            catch(NumberFormatException e){
                
                JOptionPane.showMessageDialog(rootPane, userEntries, 
                    "J Folding: Well size", JOptionPane.INFORMATION_MESSAGE);
            }
        }
        
        this.game_rows = newRows;
        this.game_cols = newCols;
        this.remove(display);
        
        game = new TetrisGame (game_rows,game_cols);
        display = new TetrisDisplay(game);
        
        this.add(display,BorderLayout.CENTER);
        this.setVisible(true);
    }
    
    private void changebrickColors(){
                
        String brickMessage = "What brick's color should change?";
        String colorMessage = "What color should it be?";
        
        String[] brickOptions1={"LongBrick","SquareBrick","StackBrick",">"};
        String[] brickOptions2={"EssBrick","ZeeBrick","JayBrick","ElBrick",">"};
        String[] colorOptions1 = {"Black","Cyan","Yellow","Purple",">"};
        String[] colorOptions2 = {"Green","Red","Blue","Orange",">"};
        
        int brickChoice1 = -1;
        int brickChoice2 = -1;
        
        while(true){

            brickChoice1 = JOptionPane.showOptionDialog(rootPane, brickMessage, 
                "JFolding: Brick Select", 0, JOptionPane.PLAIN_MESSAGE, 
                null, brickOptions1, brickOptions1[0]);
            
            if (brickChoice1 != brickOptions1.length-1){
                brickChoice2 = -1;
                break;
            }

            brickChoice2 = JOptionPane.showOptionDialog(rootPane, brickMessage, 
                "JFolding: Brick Select", 0, JOptionPane.PLAIN_MESSAGE, 
                null, brickOptions2, brickOptions2[0]);
            
            if (brickChoice2 != brickOptions2.length-1){
                
                brickChoice2 += brickOptions1.length-1;
                brickChoice1 = -1;
                break;
            }
        }
        
        int colorChoice1 = -1;
        int colorChoice2 = -1;
        
        int selectedBrick = -1;
        int selectedColor = -1;
        
        if(brickChoice1<0 && brickChoice2<0){
            
            JOptionPane.showMessageDialog(rootPane, 
                    "No Brick Selected", "JFolding: No Brick", HEIGHT);

        }
        else{
            
            if (brickChoice1 < 0 && brickChoice2 > 0)
                selectedBrick = brickChoice2+2;
            else if (brickChoice1 >= 0 && brickChoice2 < 0)
                selectedBrick = brickChoice1+2;
                        
            while(true){

                colorChoice1=JOptionPane.showOptionDialog(rootPane,colorMessage, 
                    "JFolding: Color Select", 0, JOptionPane.PLAIN_MESSAGE, 
                    null, colorOptions1, colorOptions1[0]);

                if (colorChoice1 != colorOptions1.length-1){
                    colorChoice2 = -1;
                    break;
                }

                colorChoice2=JOptionPane.showOptionDialog(rootPane,colorMessage, 
                    "JFolding: Color Select", 0, JOptionPane.PLAIN_MESSAGE, 
                    null, colorOptions2, colorOptions2[0]);

                if (colorChoice2 != colorOptions2.length-1){

                    colorChoice2 += colorOptions1.length-1;
                    colorChoice1 = -1;
                    break;
                }
            }
            
            if(colorChoice1<0 && colorChoice2<0){
            
                JOptionPane.showMessageDialog(rootPane, 
                    "No Color Selected", "JFolding: No Color", HEIGHT);
            }
            else if (colorChoice1 < 0 && colorChoice2 > 0)
                selectedColor = colorChoice2+1; // so we don't select white
            else if (colorChoice1 >= 0 && colorChoice2 < 0)
                selectedColor = colorChoice1+1; // so we don't select white

            // selectedColor relates to the color in the display array
                
            display.changeBrickColor(selectedBrick, selectedColor);
        }
    }
    
    public static void main (String arg[]){
        new TetrisWindow();
    }
    
}
