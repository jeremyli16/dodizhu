package com.jeremy.dodizhu.game;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GameState {
    private List<Player> players;
    private Player landlord;
    private List<Card> kitty;
    private int roundNumber;
    private boolean gameOver;
    private Player winner;
    private int bombCount;
    private int landlordPlayCount;

    public GameState(List<Player> players, List<Card> kitty) {
        this.players = players;
        this.landlord = null;
        this.kitty = kitty;
        this.gameOver = false;
        this.roundNumber = 1;
        this.winner = null;
        this.bombCount = 0;
        this.landlordPlayCount = 0;
    }

    public void updateAfterRound() {
        roundNumber++;
    }

    public void setGameOver(Player winner) {
        this.gameOver = true;
        this.winner = winner;
    }

    public boolean isGameOver() {
        return this.gameOver;
    }

    public PublicGameState getPublicView(Player player, Play lastPlay, Player currentTurn) {
        Map<String, Integer> otherHandSizes = new HashMap<>();
        for (Player p : players) {
            if (!p.equals(player)) {
                otherHandSizes.put(p.getName(), p.getHandSize());
            }
        }
        return new PublicGameState(
                new ArrayList<>(player.getHand()),
                otherHandSizes,
                kitty,
                lastPlay,
                currentTurn != null ? currentTurn.getName() : null,
                landlord != null ? landlord.getName() : null,
                gameOver,
                winner != null ? winner.getName() : null
        );
    }

    public void recordPlay(Play play, boolean isLandlord) {
        if (play.getHandType() == HandType.BOMB || play.getHandType() == HandType.ROCKET) {
            bombCount++;
        }
        if (isLandlord) {
            landlordPlayCount++;
        }
    }

    public Player checkForWinner() {
        for (Player p : players) {
            if (p.hasWon()) {
                return p;
            }
        }
        return null;
    }

    public List<Player> getPlayers() { return players; }
    public Player getLandlord() { return landlord; }
    public List<Card> getKitty() { return kitty; }
    public int getRoundNumber() { return roundNumber; }
    public Player getWinner() { return winner; }
    public int getBombCount() { return bombCount; }
    public int getLandlordPlayCount() { return landlordPlayCount; }
    public void setLandlord(Player landlord) { this.landlord = landlord; }
}
