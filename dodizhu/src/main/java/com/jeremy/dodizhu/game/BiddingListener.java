package com.jeremy.dodizhu.game;

public interface BiddingListener {
    void onNextBidder(Player nextBidder);
    void onBiddingComplete(Player landlord);
}
