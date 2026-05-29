package com.jeremy.dodizhu.game;

import java.util.List;

public interface Strategy {
    Play decideMove(Player player, List<Card> hand, Play lastPlay);
    int decideBid(List<Card> hand, int currentHighestBid);
}
