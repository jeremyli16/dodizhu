package com.jeremy.dodizhu.game;

import java.util.ArrayList;
import java.util.List;

public class Player {
    protected String name;
    protected List<Card> hand;
    protected Role role;
    protected int score;

    public Player(String name) {
        this.name = name;
        hand = new ArrayList<>();
    }

    public void receiveCards(List<Card> cards) {
        this.hand.addAll(cards);
        sortHand();
    }

    public void clearHand() {
        hand.clear();
    }
    public void playCards(List<Card> cards) {
        this.hand.removeAll(cards);
    }

    private void sortHand() {
        hand.sort(Card::compareTo);
    }

    public boolean hasWon() {
        return this.hand.isEmpty();
    }

    public int getHandSize() {
        return this.hand.size();
    }

    public List<Card> getHand() {
        return new ArrayList<>(hand);
    }

    public String getName() {
        return name;
    }

    public Role getRole() {
        return role;
    }

    public int getScore() {
        return score;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public void addScore(int points) {
        this.score += points;
    }
}
