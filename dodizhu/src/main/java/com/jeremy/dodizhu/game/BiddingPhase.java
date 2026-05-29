package com.jeremy.dodizhu.game;

import java.util.List;

public class BiddingPhase {
    private List<Player> players;
    private int curMaxBid;
    private Player curMaxBidder;
    private List<Card> kitty;
    private int currentPlayerIndex;
    private int bidCount;
    private BiddingListener listener;
    public BiddingPhase(List<Player> players, List<Card> kitty, BiddingListener listener) {
        this.players = players;
        this.curMaxBid = 0;
        this.curMaxBidder = null;
        this.bidCount = 0;
        this.kitty = kitty;
        this.listener = listener;
    }

    public void startBidding(int startIndex) {
        this.currentPlayerIndex = startIndex;
        promptNextBid();
    }

    public Player submitBid(Player player, int bid) {
        if (!validBid(bid)) return null;
        this.bidCount++;
        if (bid > curMaxBid) {
            curMaxBid = bid;
            curMaxBidder = player;
        }
        if (bid == 3) return curMaxBidder;
        if (bidCount == players.size()) {
            return curMaxBid == 0 ? null : curMaxBidder;
        }
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
        promptNextBid();
        return null;
    }

    private void promptNextBid() {
        Player current = players.get(currentPlayerIndex);
        if (current instanceof AIPlayer) {
            int bid = ((AIPlayer) current).decideBid(curMaxBid);
            submitBid(current, bid);
        } else {
            listener.onNextBidder(current);
        }
    }

    public boolean validBid(int bid) {
        return bid == 0 || (bid > curMaxBid && bid <= 3);
    }

    public void assignLandlord(Player landlord) {
        landlord.setRole(Role.LANDLORD);
        landlord.receiveCards(kitty);
        for (Player p : players) {
            if (p != landlord) {
                p.setRole(Role.PEASANT);
            }
        }
    }

    public int getCurMaxBid() {
        return curMaxBid;
    }

    public boolean isBiddingComplete() {
        return bidCount == players.size();
    }
}
