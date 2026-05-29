package com.jeremy.dodizhu.game;

import java.util.List;
import java.util.Map;

public class PublicGameState {
    private List<Card> myHand;
    private Map<String, Integer> otherHandSizes;
    private List<Card> kitty;
    private Play lastPlay;
    private String currentTurn;
    private String landlord;
    private boolean gameOver;
    private String winner;

    public PublicGameState(List<Card> myHand, Map<String, Integer> otherHandSizes,
                           List<Card> kitty, Play lastPlay,
                           String currentTurn, String landlord,
                           boolean gameOver, String winner) {
        this.myHand = myHand;
        this.otherHandSizes = otherHandSizes;
        this.kitty = kitty;
        this.lastPlay = lastPlay;
        this.currentTurn = currentTurn;
        this.landlord = landlord;
        this.gameOver = gameOver;
        this.winner = winner;
    }

    public List<Card> getMyHand() { return myHand; }
    public Map<String, Integer> getOtherHandSizes() { return otherHandSizes; }
    public List<Card> getKitty() { return kitty; }
    public Play getLastPlay() { return lastPlay; }
    public String getCurrentTurn() { return currentTurn; }
    public String getLandlord() { return landlord; }
    public boolean isGameOver() { return gameOver; }
    public String getWinner() { return winner; }
}
