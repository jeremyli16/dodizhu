package com.jeremy.dodizhu.game;

import org.junit.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class DeckTest {

    @Test
    public void testDeckSize() {
        Deck deck = new Deck();
        assertEquals(54, deck.getDeckSize());
    }

    @Test
    public void testNoDuplicates() {
        Deck deck = new Deck();
        deck.shuffle();
        Deck.DealtHands hands = deck.deal();
        List<Card> kitty = deck.getKitty();
        List<Card> allCards = new ArrayList<>();
        allCards.addAll(hands.player1);
        allCards.addAll(hands.player2);
        allCards.addAll(hands.player3);
        allCards.addAll(kitty);
        Set<Card> uniqueCards = new HashSet<>(allCards);
        assertEquals(54, uniqueCards.size());
    }

    @Test
    public void testDealHandSizes() {
        Deck deck = new Deck();
        deck.shuffle();
        Deck.DealtHands hands = deck.deal();
        assertEquals(17, hands.player1.size());
        assertEquals(17, hands.player2.size());
        assertEquals(17, hands.player3.size());
    }

    @Test
    public void testKittySize() {
        Deck deck = new Deck();
        List<Card> kitty = deck.getKitty();
        assertEquals(3, kitty.size());
    }
}
