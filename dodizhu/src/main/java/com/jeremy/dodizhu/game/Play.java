package com.jeremy.dodizhu.game;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Play {
    private List<Card> cards;
    private Player player;
    private HandType handType;
    public Play(Player player, List<Card> cards) {
        this.player = player;
        this.cards = new ArrayList<>(cards);
        Collections.sort(this.cards);
        this.handType = HandEvaluator.classifyHand(this.cards);
    }

    public List<Card> getCards() { return cards; }
    public Player getPlayer() { return player; }
    public HandType getHandType() { return handType; }

    public int getRank() {
        return HandEvaluator.getPlayRank(cards, handType);
    }
}
