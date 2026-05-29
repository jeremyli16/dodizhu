package com.jeremy.dodizhu.game;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class HandEvaluatorTest {

    @Test
    public void testSingle() {
        List<Card> cards = List.of(new Card(Card.Rank.THREE, Card.Suit.SPADES));
        assertEquals(HandType.SINGLE, HandEvaluator.classifyHand(cards));
    }

    @Test
    public void testPair() {
        List<Card> cards = List.of(
                new Card(Card.Rank.THREE, Card.Suit.SPADES),
                new Card(Card.Rank.THREE, Card.Suit.HEARTS)
        );
        assertEquals(HandType.PAIR, HandEvaluator.classifyHand(cards));
    }

    @Test
    public void testTriple() {
        List<Card> cards = List.of(
                new Card(Card.Rank.THREE, Card.Suit.SPADES),
                new Card(Card.Rank.THREE, Card.Suit.HEARTS),
                new Card(Card.Rank.THREE, Card.Suit.DIAMONDS)
        );
        assertEquals(HandType.TRIPLE, HandEvaluator.classifyHand(cards));
    }

    @Test
    public void testTripleWithSingle() {
        List<Card> cards = List.of(
                new Card(Card.Rank.THREE, Card.Suit.SPADES),
                new Card(Card.Rank.THREE, Card.Suit.HEARTS),
                new Card(Card.Rank.THREE, Card.Suit.DIAMONDS),
                new Card(Card.Rank.FOUR, Card.Suit.DIAMONDS)
        );
        assertEquals(HandType.TRIPLE_WITH_SINGLE, HandEvaluator.classifyHand(cards));
    }

    @Test
    public void testTripleWithPair() {
        List<Card> cards = List.of(
                new Card(Card.Rank.THREE, Card.Suit.SPADES),
                new Card(Card.Rank.THREE, Card.Suit.HEARTS),
                new Card(Card.Rank.THREE, Card.Suit.DIAMONDS),
                new Card(Card.Rank.FOUR, Card.Suit.SPADES),
                new Card(Card.Rank.FOUR, Card.Suit.HEARTS)
        );
        assertEquals(HandType.TRIPLE_WITH_PAIR, HandEvaluator.classifyHand(cards));
    }

    @Test
    public void testSequence() {
        List<Card> cards = List.of(
                new Card(Card.Rank.THREE, Card.Suit.SPADES),
                new Card(Card.Rank.FOUR, Card.Suit.HEARTS),
                new Card(Card.Rank.FIVE, Card.Suit.DIAMONDS),
                new Card(Card.Rank.SIX, Card.Suit.CLUBS),
                new Card(Card.Rank.SEVEN, Card.Suit.SPADES)
        );
        assertEquals(HandType.SEQUENCE, HandEvaluator.classifyHand(cards));
    }

    @Test
    public void testInvalidSequence() {
        List<Card> cards = List.of(
                new Card(Card.Rank.THREE, Card.Suit.SPADES),
                new Card(Card.Rank.FOUR, Card.Suit.HEARTS),
                new Card(Card.Rank.FIVE, Card.Suit.DIAMONDS),
                new Card(Card.Rank.SIX, Card.Suit.CLUBS)
        );
        assertEquals(HandType.INVALID, HandEvaluator.classifyHand(cards));
    }

    @Test
    public void testPairSequence() {
        List<Card> cards = List.of(
                new Card(Card.Rank.THREE, Card.Suit.SPADES),
                new Card(Card.Rank.THREE, Card.Suit.HEARTS),
                new Card(Card.Rank.FOUR, Card.Suit.SPADES),
                new Card(Card.Rank.FOUR, Card.Suit.HEARTS),
                new Card(Card.Rank.FIVE, Card.Suit.SPADES),
                new Card(Card.Rank.FIVE, Card.Suit.HEARTS)
        );
        assertEquals(HandType.PAIR_SEQUENCE, HandEvaluator.classifyHand(cards));
    }

    @Test
    public void testTripleSequence() {
        List<Card> cards = List.of(
                new Card(Card.Rank.THREE, Card.Suit.SPADES),
                new Card(Card.Rank.THREE, Card.Suit.HEARTS),
                new Card(Card.Rank.THREE, Card.Suit.DIAMONDS),
                new Card(Card.Rank.FOUR, Card.Suit.SPADES),
                new Card(Card.Rank.FOUR, Card.Suit.HEARTS),
                new Card(Card.Rank.FOUR, Card.Suit.DIAMONDS)
        );
        assertEquals(HandType.TRIPLE_SEQUENCE, HandEvaluator.classifyHand(cards));
    }

    @Test
    public void testAirplaneWithSingles() {
        List<Card> cards = List.of(
                new Card(Card.Rank.THREE, Card.Suit.SPADES),
                new Card(Card.Rank.THREE, Card.Suit.HEARTS),
                new Card(Card.Rank.THREE, Card.Suit.DIAMONDS),
                new Card(Card.Rank.FOUR, Card.Suit.SPADES),
                new Card(Card.Rank.FOUR, Card.Suit.HEARTS),
                new Card(Card.Rank.FOUR, Card.Suit.DIAMONDS),
                new Card(Card.Rank.FIVE, Card.Suit.SPADES),
                new Card(Card.Rank.SIX, Card.Suit.SPADES)
        );
        assertEquals(HandType.AIRPLANE_WITH_SINGLES, HandEvaluator.classifyHand(cards));
    }

    @Test
    public void testAirplaneWithPairs() {
        List<Card> cards = List.of(
                new Card(Card.Rank.THREE, Card.Suit.SPADES),
                new Card(Card.Rank.THREE, Card.Suit.HEARTS),
                new Card(Card.Rank.THREE, Card.Suit.DIAMONDS),
                new Card(Card.Rank.FOUR, Card.Suit.SPADES),
                new Card(Card.Rank.FOUR, Card.Suit.HEARTS),
                new Card(Card.Rank.FOUR, Card.Suit.DIAMONDS),
                new Card(Card.Rank.FIVE, Card.Suit.SPADES),
                new Card(Card.Rank.FIVE, Card.Suit.HEARTS),
                new Card(Card.Rank.SIX, Card.Suit.SPADES),
                new Card(Card.Rank.SIX, Card.Suit.HEARTS)
        );
        assertEquals(HandType.AIRPLANE_WITH_PAIRS, HandEvaluator.classifyHand(cards));
    }

    @Test
    public void testBomb() {
        List<Card> cards = List.of(
                new Card(Card.Rank.THREE, Card.Suit.SPADES),
                new Card(Card.Rank.THREE, Card.Suit.HEARTS),
                new Card(Card.Rank.THREE, Card.Suit.DIAMONDS),
                new Card(Card.Rank.THREE, Card.Suit.CLUBS)
        );
        assertEquals(HandType.BOMB, HandEvaluator.classifyHand(cards));
    }

    @Test
    public void testRocket() {
        List<Card> cards = List.of(
                new Card(Card.Rank.BLACK_JOKER, Card.Suit.JOKER),
                new Card(Card.Rank.RED_JOKER, Card.Suit.JOKER)
        );
        assertEquals(HandType.ROCKET, HandEvaluator.classifyHand(cards));
    }

    @Test
    public void testQuadWithSingles() {
        List<Card> cards = List.of(
                new Card(Card.Rank.THREE, Card.Suit.SPADES),
                new Card(Card.Rank.THREE, Card.Suit.HEARTS),
                new Card(Card.Rank.THREE, Card.Suit.DIAMONDS),
                new Card(Card.Rank.THREE, Card.Suit.CLUBS),
                new Card(Card.Rank.FOUR, Card.Suit.SPADES),
                new Card(Card.Rank.FIVE, Card.Suit.SPADES)
        );
        assertEquals(HandType.QUAD_WITH_SINGLES, HandEvaluator.classifyHand(cards));
    }

    @Test
    public void testQuadWithPairs() {
        List<Card> cards = List.of(
                new Card(Card.Rank.THREE, Card.Suit.SPADES),
                new Card(Card.Rank.THREE, Card.Suit.HEARTS),
                new Card(Card.Rank.THREE, Card.Suit.DIAMONDS),
                new Card(Card.Rank.THREE, Card.Suit.CLUBS),
                new Card(Card.Rank.FOUR, Card.Suit.SPADES),
                new Card(Card.Rank.FOUR, Card.Suit.HEARTS),
                new Card(Card.Rank.FIVE, Card.Suit.SPADES),
                new Card(Card.Rank.FIVE, Card.Suit.HEARTS)
        );
        assertEquals(HandType.QUAD_WITH_PAIRS, HandEvaluator.classifyHand(cards));
    }

    @Test
    public void testInvalidPair() {
        List<Card> cards = List.of(
                new Card(Card.Rank.THREE, Card.Suit.SPADES),
                new Card(Card.Rank.FOUR, Card.Suit.HEARTS)
        );
        assertEquals(HandType.INVALID, HandEvaluator.classifyHand(cards));
    }

    @Test
    public void testEmptyHand() {
        assertEquals(HandType.INVALID, HandEvaluator.classifyHand(List.of()));
    }

    @Test
    public void testSingleBeats() {
        Play lower = new Play(null, List.of(new Card(Card.Rank.THREE, Card.Suit.SPADES)));
        Play higher = new Play(null, List.of(new Card(Card.Rank.FOUR, Card.Suit.SPADES)));
        assertTrue(HandEvaluator.beats(higher, lower));
        assertFalse(HandEvaluator.beats(lower, higher));
    }

    @Test
    public void testBombBeatsAnything() {
        Play pair = new Play(null, List.of(
                new Card(Card.Rank.ACE, Card.Suit.SPADES),
                new Card(Card.Rank.ACE, Card.Suit.HEARTS)
        ));
        Play bomb = new Play(null, List.of(
                new Card(Card.Rank.THREE, Card.Suit.SPADES),
                new Card(Card.Rank.THREE, Card.Suit.HEARTS),
                new Card(Card.Rank.THREE, Card.Suit.DIAMONDS),
                new Card(Card.Rank.THREE, Card.Suit.CLUBS)
        ));
        assertTrue(HandEvaluator.beats(bomb, pair));
    }

    @Test
    public void testRocketBeatsBomb() {
        Play bomb = new Play(null, List.of(
                new Card(Card.Rank.ACE, Card.Suit.SPADES),
                new Card(Card.Rank.ACE, Card.Suit.HEARTS),
                new Card(Card.Rank.ACE, Card.Suit.DIAMONDS),
                new Card(Card.Rank.ACE, Card.Suit.CLUBS)
        ));
        Play rocket = new Play(null, List.of(
                new Card(Card.Rank.BLACK_JOKER, Card.Suit.JOKER),
                new Card(Card.Rank.RED_JOKER, Card.Suit.JOKER)
        ));
        assertTrue(HandEvaluator.beats(rocket, bomb));
    }

    @Test
    public void testSameTypeDifferentSize() {
        Play seq5 = new Play(null, List.of(
                new Card(Card.Rank.THREE, Card.Suit.SPADES),
                new Card(Card.Rank.FOUR, Card.Suit.SPADES),
                new Card(Card.Rank.FIVE, Card.Suit.SPADES),
                new Card(Card.Rank.SIX, Card.Suit.SPADES),
                new Card(Card.Rank.SEVEN, Card.Suit.SPADES)
        ));
        Play seq6 = new Play(null, List.of(
                new Card(Card.Rank.THREE, Card.Suit.HEARTS),
                new Card(Card.Rank.FOUR, Card.Suit.HEARTS),
                new Card(Card.Rank.FIVE, Card.Suit.HEARTS),
                new Card(Card.Rank.SIX, Card.Suit.HEARTS),
                new Card(Card.Rank.SEVEN, Card.Suit.HEARTS),
                new Card(Card.Rank.EIGHT, Card.Suit.HEARTS)
        ));
        assertFalse(HandEvaluator.beats(seq6, seq5));
    }

    @Test
    public void testLowerSequenceDoesNotBeat() {
        Play lower = new Play(null, List.of(
                new Card(Card.Rank.THREE, Card.Suit.SPADES),
                new Card(Card.Rank.FOUR, Card.Suit.SPADES),
                new Card(Card.Rank.FIVE, Card.Suit.SPADES),
                new Card(Card.Rank.SIX, Card.Suit.SPADES),
                new Card(Card.Rank.SEVEN, Card.Suit.SPADES)
        ));
        Play higher = new Play(null, List.of(
                new Card(Card.Rank.FOUR, Card.Suit.HEARTS),
                new Card(Card.Rank.FIVE, Card.Suit.HEARTS),
                new Card(Card.Rank.SIX, Card.Suit.HEARTS),
                new Card(Card.Rank.SEVEN, Card.Suit.HEARTS),
                new Card(Card.Rank.EIGHT, Card.Suit.HEARTS)
        ));
        assertTrue(HandEvaluator.beats(higher, lower));
        assertFalse(HandEvaluator.beats(lower, higher));
    }
}