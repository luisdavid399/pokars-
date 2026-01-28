/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
/**
 *
 * @author ldhp1
 */
public class Deck {

    private ArrayList<car> deck;
    private Random random;

    public Deck() {
        deck = new ArrayList<>();
        random = new Random();
        inicializarDeck();
    }

    private void inicializarDeck() {
        String[] palos = {"Treboles", "Corazones", "Picas", "Diamantes"};
        String[] valores = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "A", "J", "Q", "K"};

        for (String palo : palos) {
            String color = (palo.equals("Corazones") || palo.equals("Diamantes")) ? "Rojo" : "Negro";

            for (String valor : valores) {
                deck.add(new car(palo, color, valor));
            }
        }
    }
        public void shuffle() {
        Collections.shuffle(deck);
        System.out.println("Se mezclo el Deck.");
    }
      public void head() {
        if (deck.isEmpty()) return;

        car carta = deck.remove(0);
        System.out.println(carta);
        System.out.println("Quedan " + deck.size() + " cartas en deck");
    }
    public void pick() {
        if (deck.isEmpty()) return;

        int index = random.nextInt(deck.size());
        car carta = deck.remove(index);
        System.out.println(carta);
        System.out.println("Quedan " + deck.size() + " cartas en deck");
    }
    public void hand() {
        if (deck.size() < 5) return;

        for (int i = 0; i < 5; i++) {
            car carta = deck.remove(0);
            System.out.println(carta);
        }
        System.out.println("Quedan " + deck.size() + " cartas en deck");
    }
}



