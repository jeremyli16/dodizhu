package com.jeremy.dodizhu.game;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class BiddingPhaseTest {
    private List<Player> players;
    private List<Card> kitty;
    private BiddingPhase biddingPhase;

    @Before
    public void setUp() {
        players = new ArrayList<>();
        players.add(new HumanPlayer("Player1", "1"));
        players.add(new HumanPlayer("Player2", "2"));
        players.add(new HumanPlayer("Player3", "3"));
        kitty = List.of(
                new Card(Card.Rank.THREE, Card.Suit.SPADES),
                new Card(Card.Rank.FOUR, Card.Suit.SPADES),
                new Card(Card.Rank.FIVE, Card.Suit.SPADES)
        );
        biddingPhase = new BiddingPhase(players, kitty, new BiddingListener() {
            @Override
            public void onNextBidder(Player nextBidder) {}

            @Override
            public void onBiddingComplete(Player landlord) {}
        });
    }

    @Test
    public void testValidBid() {
        assertTrue(biddingPhase.validBid(1));
        assertNull(biddingPhase.submitBid(players.get(0), 1));
        assertEquals(1, biddingPhase.getCurMaxBid());
    }

    @Test
    public void testInvalidBid() {
        biddingPhase.submitBid(players.get(0), 2);
        assertFalse(biddingPhase.validBid(1));
        assertNull(biddingPhase.submitBid(players.get(1), 1));
        assertEquals(2, biddingPhase.getCurMaxBid());
        assertFalse(biddingPhase.isBiddingComplete());
    }

    @Test
    public void testBidThreeEndsImmediately() {
        Player landlord = biddingPhase.submitBid(players.get(0), 3);
        assertEquals(players.get(0), landlord);
    }

    @Test
    public void testAllBidZeroReturnsNull() {
        assertNull(biddingPhase.submitBid(players.get(0), 0));
        assertNull(biddingPhase.submitBid(players.get(1), 0));
        assertNull(biddingPhase.submitBid(players.get(2), 0));
        assertEquals(0, biddingPhase.getCurMaxBid());
        assertTrue(biddingPhase.isBiddingComplete());
    }

    @Test
    public void testAssignLandlord() {
        Player landlord = players.get(0);
        biddingPhase.assignLandlord(landlord);
        assertEquals(Role.LANDLORD, landlord.getRole());
        assertTrue(landlord.getHand().containsAll(kitty));
        assertEquals(Role.PEASANT, players.get(1).getRole());
        assertEquals(Role.PEASANT, players.get(2).getRole());
    }
}
