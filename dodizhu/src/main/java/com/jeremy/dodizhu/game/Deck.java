package com.jeremy.dodizhu.game;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {
    private List<Card> deck;

    public Deck() {
        deck = new ArrayList<>();
        for (Card.Rank r : Card.Rank.values()) {
            if (r.isJoker()) continue;
            for (Card.Suit s : Card.Suit.values()) {
                if (!s.isStandard()) continue;
                Card c = new Card(r, s);
                deck.add(c);
            }
        }
        deck.add(new Card(Card.Rank.BLACK_JOKER, Card.Suit.JOKER));
        deck.add(new Card(Card.Rank.RED_JOKER, Card.Suit.JOKER));
    }

    public void shuffle() {
        Collections.shuffle(deck);
    }

    public static class DealtHands {
        public final List<Card> player1;
        public final List<Card> player2;
        public final List<Card> player3;

        public DealtHands(List<Card> p1, List<Card> p2, List<Card> p3) {
            this.player1 = p1;
            this.player2 = p2;
            this.player3 = p3;
        }
    }

    public DealtHands deal() {
        List<Card> hand1 = new ArrayList<>();
        List<Card> hand2 = new ArrayList<>();
        List<Card> hand3 = new ArrayList<>();

        List<List<Card>> hands = List.of(hand1, hand2, hand3);

        for (int i = 0; i < 51; i++) {
            hands.get(i % 3).add(deck.get(i));
        }

        return new DealtHands(hand1, hand2, hand3);
    }

    public List<Card> getKitty() {
        return new ArrayList<>(deck.subList(51, 54));
    }

    public int getDeckSize() {
        return deck.size();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Deck (").append(deck.size()).append(" cards):\n");
        for (Card c : deck) {
            sb.append(c.toString()).append("\n");
        }
        return sb.toString();
    }
}
