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
    private Player completedLandlord = null;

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
            public void onBiddingStart(Player firstBidder, int currentHighestBid) {}

            @Override
            public void onNextBidder(Player nextBidder, int currentHighestBid) {}

            @Override
            public void onBiddingComplete(Player landlord) {
                completedLandlord = landlord;
            }
        });
    }

    @Test
    public void testValidBid() {
        assertTrue(biddingPhase.validBid(1));
        biddingPhase.submitBid(players.get(0), 1);
        assertEquals(1, biddingPhase.getCurMaxBid());
    }

    @Test
    public void testInvalidBid() {
        biddingPhase.submitBid(players.get(0), 2);
        assertFalse(biddingPhase.validBid(1));
        biddingPhase.submitBid(players.get(1), 1);
        assertEquals(2, biddingPhase.getCurMaxBid());
        assertFalse(biddingPhase.isBiddingComplete());
    }
    @Test
    public void testBidThreeEndsImmediately() {
        biddingPhase.submitBid(players.get(0), 3);
        assertEquals(players.get(0), completedLandlord);
    }

    @Test
    public void testAllBidZeroReturnsNull() {
        biddingPhase.submitBid(players.get(0), 0);
        biddingPhase.submitBid(players.get(1), 0);
        biddingPhase.submitBid(players.get(2), 0);
        assertEquals(0, biddingPhase.getCurMaxBid());
        assertTrue(biddingPhase.isBiddingComplete());
        assertNull(completedLandlord);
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
