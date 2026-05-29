package com.jeremy.dodizhu.game;

import java.util.List;

public class EasyStrategy implements Strategy {
    @Override
    public Play decideMove(Player player, List<Card> hand, Play lastPlay) {
        for (Card card : hand) {
            Play attempt = new Play(player, List.of(card));
            if (lastPlay == null) {
                return attempt;
            }
            if (HandEvaluator.beats(attempt, lastPlay)) {
                return attempt;
            }
        }
        return null;
    }

    @Override
    public int decideBid(List<Card> hand, int currentHighestBid) {
        return 0;
    }
}
