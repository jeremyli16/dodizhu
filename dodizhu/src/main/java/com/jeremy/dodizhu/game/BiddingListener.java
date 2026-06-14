package com.jeremy.dodizhu.game;

public interface BiddingListener {
    void onBiddingStart(Player firstBidder, int currentHighestBid);
    void onNextBidder(Player nextBidder, int currentHighestBid);
    void onBiddingComplete(Player landlord);
}
