/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.game;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.Timer;

/**
 *
 * @author erenkurmanaliev
 */
public class BoardGUI {
    
    public interface GameOverCallback {
        void onGameOver(Player winner);
    }
    
    private JButton[][] buttons;
    private Board board;
    private JPanel boardPanel;
    private GameOverCallback gameOverCallback;
    
    private Player currentPlayer = Player.TOP;
    private int selectedRow = -1;
    private int selectedCol = -1;

    public BoardGUI(int boardSize, GameOverCallback gameOverCallback) {
        board = new Board(boardSize);
        boardPanel = new JPanel();
        this.gameOverCallback = gameOverCallback;
        boardPanel.setLayout(new GridLayout(board.getSize(), board.getSize()));
        buttons = new JButton[board.getSize()][board.getSize()];
        for (int i = 0; i < board.getSize(); ++i) {
            for (int j = 0; j < board.getSize(); ++j) {
                final int row = i;
                final int col = j;
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(80, 40));
                button.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                            handleClick(row, col);
                        }
                });
                buttons[i][j] = button;
                boardPanel.add(button);
            }
        }
    }
    
    private void handleClick(int row, int col){
        if(selectedRow == -1){
            Field f = board.getField(row, col);
            if(!f.isEmpty() && f.getDoll().getOwner() == currentPlayer){
                selectedRow = row;
                selectedCol = col;
            }
            return;
        }
        int fromRow = selectedRow;
        int fromCol = selectedCol;
        selectedRow = -1;
        selectedCol = -1;
        
        if(fromRow == row && fromCol == col) return;
        
        boolean moved = board.move(fromRow, fromCol, row, col, currentPlayer);
        if(!moved) return;
        
        refresh();
        
        Player winner = board.getWinner();
        if(winner != null){
            JOptionPane.showMessageDialog(
                    boardPanel,
                    winner + " player wins!",
                    "Game Over",
                    JOptionPane.INFORMATION_MESSAGE
            );
            if (gameOverCallback != null) {
                gameOverCallback.onGameOver(winner);
            }
        }
        if(currentPlayer == Player.TOP){
            currentPlayer = Player.BOTTOM;
        }else{currentPlayer = Player.TOP;}
    }
    /**
     * refreshes the board based on the current state of the game
     * and places T, B or empty into the fields
     */
    public void refresh() {
        int size = board.getSize();
        for(int i = 0; i < size; i++){
            for(int j = 0; j < size; j++){
                JButton buttons = this.buttons[i][j];
                Field field = board.getField(i, j);
                Doll doll = field.getDoll();
                
                if(doll == null) {
                    buttons.setText("");
                }else if(doll.getOwner() == Player.TOP){
                    buttons.setText("T");
                }else{buttons.setText("B");}
            }
        }   
    }
    
        
    /**
     * 
     * @return returns the panel with board buttons
     */
    public JPanel getBoardPanel() {
        return boardPanel;
    }

}
