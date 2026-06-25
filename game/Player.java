/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.game;

/**
 *
 * @author erenkurmanaliev
 */
public enum Player {
    TOP, BOTTOM;
    /**
     * 
     * @return +1 if the TOP player and -1 if the BOTTOM player
     */
    public int getDirection() {
        if(this == TOP){
            return 1;
        }else{return -1;}
    }
    /**
     * 
     * @return returns which player TOP or BOTTOM
     */
    @Override
    public String toString() {
        if(this == TOP){
            return "TOP";
        }else{return "BOTTOM";}
    }
}
