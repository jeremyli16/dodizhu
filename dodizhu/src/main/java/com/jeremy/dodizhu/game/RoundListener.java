package com.jeremy.dodizhu.game;

public interface RoundListener {
    void onRoundOver(Player winner);
    void onNextTurn(Player player);
}
