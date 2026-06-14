package com.jeremy.dodizhu.game;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class GameEngineTest {

    @Test
    public void testFullGame() {
        List<Player> players = new ArrayList<>();
        players.add(new HumanPlayer("P0", "1"));
        players.add(new HumanPlayer("P1", "2"));
        players.add(new HumanPlayer("P2", "3"));

        GameEngine[] engineRef = new GameEngine[1];
        Player[] gameWinner = new Player[1];

        GameListener listener = new GameListener() {
            @Override
            public void onBiddingStart(Player firstBidder, int currentHighestBid) {
                int startIdx = players.indexOf(firstBidder);
                engineRef[0].submitBid(players.get(startIdx), 1);
                engineRef[0].submitBid(players.get((startIdx + 1) % 3), 0);
                engineRef[0].submitBid(players.get((startIdx + 2) % 3), 0);
            }

            @Override
            public void onTurnStart(Player player, PublicGameState state) {
                Play lastPlay = state.getLastPlay();
                List<Card> hand = player.getHand();
                for (Card card : hand) {
                    Play attempt = new Play(player, List.of(card));
                    if (lastPlay == null || HandEvaluator.beats(attempt, lastPlay)) {
                        player.playCards(attempt.getCards());
                        engineRef[0].submitPlay(player, attempt);
                        return;
                    }
                }
                engineRef[0].submitPass(player);
            }

            @Override public void onGameStart(GameState state) {}
            @Override public void onNextBidder(Player nextBidder, int currentHighestBid) {}
            @Override public void onKittyRevealed(List<Card> kitty, Player landlord) {}
            @Override public void onGameOver(Player winner, int finalScore) {
                gameWinner[0] = winner;
            }
        };

        GameEngine engine = new GameEngine(players, listener);
        engineRef[0] = engine;
        engine.startGame();

        assertNotNull(gameWinner[0]);
        assertTrue(gameWinner[0].getHand().isEmpty());
        assertTrue(players.contains(gameWinner[0]));
    }
}
