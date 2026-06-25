/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.game;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

/**
 *
 * @author erenkurmanaliev
 */
public class Breakthrough {
    private JFrame frame;
    private BoardGUI boardGUI;

    private final int INITIAL_BOARD_SIZE = 10;
    private int currentSize = INITIAL_BOARD_SIZE;

    public Breakthrough() {
        frame = new JFrame("Break-Through");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        startNewGame(currentSize);
        boardGUI.refresh();
        frame.getContentPane().add(boardGUI.getBoardPanel(), BorderLayout.CENTER);
        JMenuBar menuBar = new JMenuBar();
        frame.setJMenuBar(menuBar);
        JMenu gameMenu = new JMenu("Game");
        menuBar.add(gameMenu);
        JMenu newMenu = new JMenu("New");
        gameMenu.add(newMenu);
        int[] boardSizes = new int[]{6, 8, 10};
        for (int boardSize : boardSizes) {
            JMenuItem sizeMenuItem = new JMenuItem(boardSize + "x" + boardSize);
            newMenu.add(sizeMenuItem);
            sizeMenuItem.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    currentSize = boardSize;
                    startNewGame(currentSize);
                    boardGUI.refresh();
                }
            });
        }
        JMenuItem exitMenuItem = new JMenuItem("Exit");
        gameMenu.add(exitMenuItem);
        exitMenuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                System.exit(0);
            }
        });

        frame.pack();
        frame.setVisible(true);
        
        }
    private void startNewGame(int boardSize){
        if(boardGUI != null){
            frame.getContentPane().remove(boardGUI.getBoardPanel());
        }
        boardGUI = new BoardGUI(boardSize, new BoardGUI.GameOverCallback() {
        @Override
        public void onGameOver(Player winner) {
            startNewGame(boardSize);
            boardGUI.refresh();
        }
        });
        frame.getContentPane().add(boardGUI.getBoardPanel(), BorderLayout.CENTER);
        frame.revalidate();
        frame.repaint();
        frame.pack();
    }
}
