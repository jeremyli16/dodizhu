package com.jeremy.dodizhu.game;

public class Main {
    public static void main(String[] args) {
        Deck deck = new Deck();
        System.out.println("Before shuffle:");
        System.out.println(deck);

        deck.shuffle();
        System.out.println("After shuffle:");
        System.out.println(deck);

        Deck.DealtHands hands = deck.deal();
        System.out.println("Player 1 hand size: " + hands.player1.size());
        System.out.println("Player 2 hand size: " + hands.player2.size());
        System.out.println("Player 3 hand size: " + hands.player3.size());

        System.out.println("Kitty: " + deck.getKitty());
    }
}