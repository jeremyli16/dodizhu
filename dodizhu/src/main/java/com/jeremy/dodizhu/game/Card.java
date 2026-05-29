package com.jeremy.dodizhu.game;

import java.util.Objects;

public class Card implements Comparable<Card>{

    enum Suit {
        SPADES,
        HEARTS,
        CLUBS,
        DIAMONDS,
        JOKER;
        public boolean isStandard() {
            return this != JOKER;
        }
    }

    enum Rank {
        THREE   ("3", 1),
        FOUR    ("4", 2),
        FIVE    ("5", 3),
        SIX     ("6", 4),
        SEVEN   ("7", 5),
        EIGHT   ("8", 6),
        NINE    ("9", 7),
        TEN     ("10",8),
        JACK    ("J", 9),
        QUEEN   ("Q", 10),
        KING    ("K", 11),
        ACE     ("A", 12),
        TWO     ("2", 13),
        BLACK_JOKER ("BJ",14),
        RED_JOKER  ("RJ",15);

        private final String display;
        private final int value;

        Rank(String display, int value) {
            this.display = display;
            this.value = value;
        }

        public String getDisplay() { return display; }
        public int getValue() { return value; }

        public boolean isJoker() {
            return this == BLACK_JOKER || this == RED_JOKER;
        }

        public boolean beats(Rank other) {
            return this.value > other.value;
        }
    };

    private final Rank rank;
    private final Suit suit;

    public Card(Rank rank, Suit suit) {
        this.rank = rank;
        this.suit = suit;
    }

    public Rank getRank() { return rank; }
    public Suit getSuit() { return suit; }
    public int getValue() { return rank.getValue(); }

    public boolean isJoker() {
        return rank == Rank.BLACK_JOKER || rank == Rank.RED_JOKER;
    }

    @Override
    public int compareTo(Card other) {
        return Integer.compare(this.rank.getValue(), other.rank.getValue());
    }

    @Override
    public String toString() {
        if (isJoker()) return rank.getDisplay();
        return rank.getDisplay() + suit.name().charAt(0);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Card)) return false;
        Card other = (Card) o;
        return rank == other.rank && suit == other.suit;
    }

    @Override
    public int hashCode() {
        return Objects.hash(rank, suit);
    }
}
