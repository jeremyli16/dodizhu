package com.jeremy.dodizhu.game;

import java.util.List;

public class ScoreCalculator {

    public static int calculateMultiplier(int bombCount) {
        return (int) Math.pow(2, bombCount);
    }

    public static int calculateSpring(Player winner, Player landlord,
                                      List<Player> players, int landlordPlayCount) {
        boolean peasantSpring = players.stream()
                .filter(p -> !p.equals(landlord))
                .allMatch(p -> p.getHandSize() == 17);

        return peasantSpring || (landlordPlayCount == 1 && winner != landlord) ? 2 : 1;
    }

    public static int calculateFinalScore(Player winner, Player landlord, List<Player> players,
                                           int baseScore, int bombCount, int landlordPlayCount) {
        int bombMultiplier = calculateMultiplier(bombCount);
        int springMultiplier = calculateSpring(winner, landlord, players, landlordPlayCount);
        int totalScore = baseScore * bombMultiplier * springMultiplier;
        if (winner == landlord) {
            winner.addScore(totalScore * 2);
            for (Player p : players) {
                if (!p.equals(landlord)) {
                    p.addScore(-totalScore);
                }
            }
        } else {
            for (Player p : players) {
                if (!p.equals(landlord)) {
                    p.addScore(totalScore);
                } else {
                    p.addScore(-totalScore * 2);
                }
            }
        }
        return totalScore;
    }

}
