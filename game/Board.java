/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.game;

/**
 *
 * @author erenkurmanaliev
 */
public class Board {
    private final int size;
    private final Field[][] board;
    
    public Board(int size){
        this.size = size;
        this.board = new Field[this.size][this.size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                board[i][j] = new Field(i, j);
            }
        }
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < size; j++) {
                board[i][j].setDoll(new Doll(Player.TOP));
            }
        }
        for (int i = size - 2; i < size; i++) {
            for (int j = 0; j < size; j++) {
                board[i][j].setDoll(new Doll(Player.BOTTOM));
            }
        }
        
    }
    /**
     * 
     * @return gives the size of the playing board
     */
    public int getSize(){
        return size;
    }
    /**
     * checks if the given field is on the board or 
     * @param row the row index
     * @param col the column index
     * @return true or false if the field is on the board or no;
     */
    public boolean isInside(int row, int col) {
        return row >= 0 && row < size && col >= 0 && col < size;
    }
    /**
     * 
     * @param row the row index
     * @param col the column index
     * @return gives the row and col index on the board
     */
    public Field getField(int row, int col){
        if(!isInside(row, col)) return null;
        return board[row][col];
    }
    /**
     * places the dolls on the board
     */
    public void setDolls() {
        for (int i = 0; i < 2; i++){
            for (int j = 0; j < size; j++){
                board[i][j].setDoll(new Doll(Player.TOP));
            }
        }
        
        for (int i = size - 2; i < size; i++){
            for (int j = 0; j < size; j++){
                board[i][j].setDoll(new Doll(Player.BOTTOM));
            }
        }
    }
    /**
     * checks if the move is by rulebook or not
     * @param fromRow starting row index
     * @param fromCol starting column index
     * @param toRow destination row index
     * @param toCol destination column index
     * @param player the player making the move
     * @return true or false if the move is valid or not
     */
    public boolean isValid(int fromRow, int fromCol, int toRow, int toCol, Player player){
        if (!isInside(fromRow, fromCol) || !isInside(toRow, toCol)) return false;
        
        Field from = getField(fromRow, fromCol);
        Field to = getField(toRow, toCol);
        Doll doll = from.getDoll();
        
        if(doll == null || doll.getOwner() != player) return false;
        
        int direction = player.getDirection();
        int rowDiff = toRow - fromRow;
        int colDiff = toCol - fromCol;
        
        if(rowDiff != direction) return false;
        if(colDiff == 0) return to.isEmpty();
        if(Math.abs(colDiff) == 1){
            if(!to.isEmpty() && to.getDoll().getOwner() == player){
                return false;
            }
            return true;
        }
        return false;
    }
    /**
     * makes a move if it is valid
     * @param fromRow starting row index
     * @param fromCol starting column index
     * @param toRow destination row index
     * @param toCol destination column index
     * @param player the player making the move
     * @return true or false if the move was made or not.
     */
    public boolean move(int fromRow, int fromCol, int toRow, int toCol, Player player){
        if (!isValid(fromRow, fromCol, toRow, toCol, player)) return false;
        
        Field from = getField(fromRow, fromCol);
        Field to = getField(toRow, toCol);
        Doll moving = from.getDoll();

        from.setDoll(null);
        to.setDoll(moving);
        return true;
    }
    /**
     * gives the player that won the game
     * @return returns the winner of the game
     */
    public Player getWinner(){
        int Top = size - 1;
        for(int j = 0; j < size; j++){
            Doll doll = board[Top][j].getDoll();
            if(doll != null && doll.getOwner() == Player.TOP){
                return Player.TOP;
            }
        }
        int Bottom = 0;
        for(int j = 0; j < size; j++){
            Doll doll = board[Bottom][j].getDoll();
            if(doll != null && doll.getOwner() == Player.BOTTOM){
                return Player.BOTTOM;
            }
        }
        return null;
    }
}
