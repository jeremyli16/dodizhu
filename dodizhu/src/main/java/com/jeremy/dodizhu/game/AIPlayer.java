package com.jeremy.dodizhu.game;

public class AIPlayer extends Player {
    private Strategy strategy;
    public AIPlayer(String name, Strategy strategy) {
        super(name);
        this.strategy = strategy;
    }

    public Play decideMove(Play lastPlay) {
        return strategy.decideMove(this, hand, lastPlay);
    }

    public int decideBid(int currentHighestBid) {
        return strategy.decideBid(hand, currentHighestBid);
    }
}
