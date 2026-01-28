/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poker;

/**
 *
 * @author ldhp1
 */
public class main {
    
    public static void main(String[] args) {

        Deck deck = new Deck();

        deck.shuffle();
        System.out.println();

        deck.head();
        System.out.println();

        deck.pick();
        System.out.println();

        deck.hand();
    }
}
