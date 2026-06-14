package com.jeremy.dodizhu.game;

import java.util.List;

public interface GameListener {

    void onGameStart(GameState state);
    void onBiddingStart(Player firstBidder, int currentHighestBid);
    void onNextBidder(Player nextBidder, int currentHighestBid);
    void onKittyRevealed(List<Card> kitty, Player landlord);
    void onTurnStart(Player player, PublicGameState state);
    void onGameOver(Player winner, int finalScore);
}
