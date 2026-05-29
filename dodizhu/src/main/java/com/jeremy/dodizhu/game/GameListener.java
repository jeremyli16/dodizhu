package com.jeremy.dodizhu.game;

import java.util.List;

public interface GameListener {

    void onBiddingStart(Player firstBidder);
    void onNextBidder(Player nextBidder);
    void onGameStart(GameState state);

    void onKittyRevealed(List<Card> kitty, Player landlord);
    void onTurnStart(Player player, PublicGameState state);
    void onGameOver(Player winner, int finalScore);
}
