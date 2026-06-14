package com.jeremy.dodizhu.message;

import com.jeremy.dodizhu.game.Card;
import com.jeremy.dodizhu.game.PublicGameState;

import java.util.List;

public class OutgoingMessage {
    private MessageType type;
    private String roomId;
    private PublicGameState gameState;
    private String message;
    private List<Card> kitty;
    private String landlordName;
    private int finalScore;
    private int currentHighestBid;

    public MessageType getType() {
        return type;
    }

    public void setType(MessageType type) {
        this.type = type;
    }

    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public PublicGameState getGameState() {
        return gameState;
    }

    public void setGameState(PublicGameState gameState) {
        this.gameState = gameState;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
    public List<Card> getKitty() { return kitty; }
    public void setKitty(List<Card> kitty) { this.kitty = kitty; }
    public String getLandlordName() { return landlordName; }
    public void setLandlordName(String landlordName) { this.landlordName = landlordName; }

    public int getFinalScore() {
        return finalScore;
    }

    public void setFinalScore(int finalScore) {
        this.finalScore = finalScore;
    }

    public int getCurrentHighestBid() {
        return currentHighestBid;
    }

    public void setCurrentHighestBid(int currentHighestBid) {
        this.currentHighestBid = currentHighestBid;
    }

    public static OutgoingMessage error(String message) {
        OutgoingMessage msg = new OutgoingMessage();
        msg.setType(MessageType.ERROR);
        msg.setMessage(message);
        return msg;
    }

}
