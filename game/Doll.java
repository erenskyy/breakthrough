/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.game;

/**
 *
 * @author erenkurmanaliev
 */
public class Doll {

    private final Player owner;

    public Doll(Player owner) {
        this.owner = owner;
    }
    /**
     * 
     * @return gives the player who owns the doll 
     */
    public Player getOwner() {
        return owner;
    }

}
