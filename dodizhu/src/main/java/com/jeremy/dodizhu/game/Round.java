package com.jeremy.dodizhu.game;

import java.util.List;

public class Round {
    private List<Player> players;
    private Play currentPlay;
    private int currentPlayerIndex;
    private int passCount;
    private RoundListener listener;

    public Round(List<Player> players, RoundListener listener) {
        this.players = players;
        this.listener = listener;
    }

    public void startRound(int startIndex) {
        this.currentPlayerIndex = startIndex;
        this.passCount = 0;
        promptNextTurn();
    }

    public boolean submitPlay(Player player, Play play) {
        if (player != players.get(currentPlayerIndex)) return false;
        if (currentPlay == null) {
            if (!HandEvaluator.isValid(play.getCards())) return false;
        } else {
            if (!HandEvaluator.beats(play, currentPlay)) return false;
        }
        currentPlay = play;
        passCount = 0;
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
        promptNextTurn();
        return true;
    }

    public void pass(Player player) {
        if (player == players.get(currentPlayerIndex)) {
            passCount++;
            currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
            if (isRoundOver()) {
                listener.onRoundOver(getWinner());
            } else {
                promptNextTurn();
            }
        }

    }

    public boolean isRoundOver() {
        return passCount == players.size() - 1;
    }

    public Player getWinner() {
        return currentPlay != null ? currentPlay.getPlayer() : null;
    }

    private void promptNextTurn() {
        Player current = players.get(currentPlayerIndex);
        if (current instanceof AIPlayer) {
            Play play = ((AIPlayer) current).decideMove(currentPlay);
            if (play == null) {
                pass(current);
            } else {
                submitPlay(current, play);
            }
        } else {
            listener.onNextTurn(current);
        }
    }

    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }

    public Play getCurrentPlay() {
        return currentPlay;
    }
}
