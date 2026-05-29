package com.jeremy.dodizhu.game;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class ScoreCalculatorTest {
    private Player landlord;
    private Player peasant1;
    private Player peasant2;
    private List<Player> players;

    @Before
    public void setUp() {
        landlord = new HumanPlayer("Landlord", "1");
        peasant1 = new HumanPlayer("Peasant1", "2");
        peasant2 = new HumanPlayer("Peasant2", "3");
        players = new ArrayList<>(List.of(landlord, peasant1, peasant2));
        landlord.setRole(Role.LANDLORD);
        peasant1.setRole(Role.PEASANT);
        peasant2.setRole(Role.PEASANT);
    }

    @Test
    public void testMultiplierNoBombs() {
        assertEquals(1, ScoreCalculator.calculateMultiplier(0));
    }

    @Test
    public void testMultiplierOneBomb() {
        assertEquals(2, ScoreCalculator.calculateMultiplier(1));
    }

    @Test
    public void testMultiplierTwoBombs() {
        assertEquals(4, ScoreCalculator.calculateMultiplier(2));
    }

    @Test
    public void testLandlordWins() {
        ScoreCalculator.calculateFinalScore(landlord, landlord, players, 10, 0, 2);
        assertEquals(20, landlord.getScore());
        assertEquals(-10, peasant1.getScore());
        assertEquals(-10, peasant2.getScore());
    }

    @Test
    public void testPeasantWins() {
        ScoreCalculator.calculateFinalScore(peasant1, landlord, players, 10, 0, 2);
        assertEquals(-20, landlord.getScore());
        assertEquals(10, peasant1.getScore());
        assertEquals(10, peasant2.getScore());
    }

    @Test
    public void testPeasantSpring() {
        Deck deck = new Deck();
        Deck.DealtHands hands = deck.deal();
        peasant1.receiveCards(hands.player1);
        peasant2.receiveCards(hands.player2);
        ScoreCalculator.calculateFinalScore(peasant1, landlord, players, 10, 0, 2);
        assertEquals(-40, landlord.getScore());
        assertEquals(20, peasant1.getScore());
        assertEquals(20, peasant2.getScore());
    }

    @Test
    public void testLandlordSpring() {
        ScoreCalculator.calculateFinalScore(peasant1, landlord, players, 10, 0, 1);
        assertEquals(-40, landlord.getScore());
        assertEquals(20, peasant1.getScore());
        assertEquals(20, peasant2.getScore());
    }
}
