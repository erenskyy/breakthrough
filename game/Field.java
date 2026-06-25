/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.game;

/**
 *
 * @author erenkurmanaliev
 */
public class Field {
    private final int row;
    private final int col;
    private Doll doll;
    
    public Field(int row, int col){
        this.row = row;
        this.col = col;
        this.doll = null;
    }
    /**
     * 
     * @return gives the value of the row
     */
    public int getRow(){
        return this.row;
    }
    /**
     * 
     * @return gives the value of the column
     */
    public int getCol(){
        return this.col;
    }
    /**
     * 
     * @return gives the doll on the field
     */
    public Doll getDoll(){
        return this.doll;
    }
    /**
     * 
     * @param doll places the doll on the field
     */
    public void setDoll(Doll doll){
        this.doll = doll;
    }
    /**
     * 
     * @return checks if the field is empty or not
     */
    public boolean isEmpty(){
        return this.doll == null;
    }
}
