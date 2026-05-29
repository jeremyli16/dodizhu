package com.jeremy.dodizhu.game;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class RoundTest {
    private Player p0, p1, p2;
    private Round round;
    private Player roundWinner;

    private RoundListener testListener = new RoundListener() {
        @Override
        public void onRoundOver(Player winner) {
            roundWinner = winner;
        }

        @Override
        public void onNextTurn(Player player) {
            // do nothing for testing
        }
    };

    @Before
    public void setUp() {
        p0 = new HumanPlayer("P0", "1");
        p1 = new HumanPlayer("P1", "2");
        p2 = new HumanPlayer("P2", "3");
        round = new Round(new ArrayList<>(List.of(p0, p1, p2)), testListener);
        roundWinner = null;
    }

    @Test
    public void testValidPlay() {
        p0.receiveCards(List.of(new Card(Card.Rank.THREE, Card.Suit.SPADES)));
        round.startRound(0);
        assertTrue(round.submitPlay(p0, new Play(p0, p0.getHand())));
        assertEquals(p1, round.getCurrentPlayer());
    }

    @Test
    public void testInvalidPlay() {
        p1.receiveCards(List.of(new Card(Card.Rank.FOUR, Card.Suit.SPADES)));
        round.startRound(0);
        assertFalse(round.submitPlay(p1, new Play(p1, p1.getHand())));
        assertEquals(p0, round.getCurrentPlayer());
    }

    @Test
    public void testPlayMustBeatCurrent() {
        p0.receiveCards(List.of(new Card(Card.Rank.FOUR, Card.Suit.SPADES)));
        p1.receiveCards(List.of(new Card(Card.Rank.THREE, Card.Suit.SPADES)));
        round.startRound(0);
        round.submitPlay(p0, new Play(p0, p0.getHand()));
        assertFalse(round.submitPlay(p1, new Play(p1, p1.getHand())));
    }

    @Test
    public void testPassCount() {
        p0.receiveCards(List.of(new Card(Card.Rank.THREE, Card.Suit.SPADES)));
        round.startRound(0);
        round.submitPlay(p0, new Play(p0, p0.getHand()));
        round.pass(p1);
        assertFalse(round.isRoundOver());
    }

    @Test
    public void testRoundOverAfterTwoPasses() {
        p0.receiveCards(List.of(new Card(Card.Rank.THREE, Card.Suit.SPADES)));
        round.startRound(0);
        round.submitPlay(p0, new Play(p0, p0.getHand()));
        round.pass(p1);
        round.pass(p2);
        assertTrue(round.isRoundOver());
        assertEquals(p0, roundWinner);
    }

    @Test
    public void testGetWinner() {
        p0.receiveCards(List.of(new Card(Card.Rank.THREE, Card.Suit.SPADES)));
        round.startRound(0);
        round.submitPlay(p0, new Play(p0, p0.getHand()));
        round.pass(p1);
        round.pass(p2);
        assertEquals(p0, round.getWinner());
    }
}
