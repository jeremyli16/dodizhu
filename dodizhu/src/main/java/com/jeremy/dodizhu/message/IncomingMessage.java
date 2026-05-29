package com.jeremy.dodizhu.message;

import com.jeremy.dodizhu.game.Card;
import com.jeremy.dodizhu.game.Player;

import java.util.ArrayList;
import java.util.List;

public class IncomingMessage {
    private MessageType type;
    private String roomId;
    private String playerName;
    private List<Card> cards;
    private int bid;

    public MessageType getType() {
        return type;
    }

    public String getRoomId() {
        return roomId;
    }

    public String getPlayerName() {
        return playerName;
    }

    public List<Card> getCards() {
        return new ArrayList<>(cards);
    }

    public int getBid() {
        return bid;
    }

    public void setType(MessageType type) {
        this.type = type;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public void setCards(List<Card> cards) {
        this.cards = cards;
    }

    public void setBid(int bid) {
        this.bid = bid;
    }

    public static OutgoingMessage gameOver(Player winner, int finalScore) {
        OutgoingMessage msg = new OutgoingMessage();
        msg.setType(MessageType.GAME_OVER);
        msg.setFinalScore(finalScore);
        return msg;
    }
}
