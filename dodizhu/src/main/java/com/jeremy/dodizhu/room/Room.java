package com.jeremy.dodizhu.room;

import com.jeremy.dodizhu.game.*;
import com.jeremy.dodizhu.message.MessageType;
import com.jeremy.dodizhu.message.OutgoingMessage;
import org.springframework.messaging.simp.SimpMessagingTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Room implements GameListener {

    public enum RoomStatus {
        WAITING,
        IN_PROGRESS,
        FINISHED
    }
    private final String roomId;
    private final List<HumanPlayer> players;
    private GameEngine gameEngine;

    public RoomStatus getStatus() {
        return status;
    }

    private RoomStatus status;
    private final SimpMessagingTemplate messagingTemplate;

    public Room(String roomId, SimpMessagingTemplate messagingTemplate) {
        this.roomId = roomId;
        this.messagingTemplate = messagingTemplate;
        players = new ArrayList<>();
        status = RoomStatus.WAITING;
    }

    public void addPlayer(HumanPlayer player) {
        if (!isFull()) {
            players.add(player);
            if (isFull()) {
                startGame();
            }
        }
    }

    public boolean isFull() {
        return this.players.size() == 3;
    }

    public void startGame() {
        status = RoomStatus.IN_PROGRESS;
        List<Player> gamePlayers = new ArrayList<>(players);
        gameEngine = new GameEngine(gamePlayers, this);
        gameEngine.startGame();
    }

    public HumanPlayer getPlayerBySessionId(String sessionId) {
        for (HumanPlayer p : players) {
            if (Objects.equals(p.getSessionId(), sessionId)) {
                return p;
            }
        }
        return null;
    }

    @Override
    public void onGameStart(GameState state) {
        for (HumanPlayer p : players) {
            PublicGameState pubState = state.getPublicView(p, null, null);
            OutgoingMessage msg = new OutgoingMessage();
            msg.setType(MessageType.GAME_START);
            msg.setGameState(pubState);
            sendToPlayer(p.getSessionId(), msg);
        }
    }

    @Override
    public void onBiddingStart(Player firstBidder, int currentHighestBid) {
        promptBid(firstBidder, firstBidder.getName() + " bids first", currentHighestBid);
    }

    @Override
    public void onNextBidder(Player nextBidder, int currentHighestBid) {
        promptBid(nextBidder, "It's " + nextBidder.getName() + "'s turn to bid", currentHighestBid);
    }

    @Override
    public void onKittyRevealed(List<Card> kitty, Player landlord) {
        OutgoingMessage msg = new OutgoingMessage();
        msg.setType(MessageType.KITTY_REVEALED);
        msg.setKitty(kitty);
        msg.setLandlordName(landlord.getName());
        broadcastToRoom(msg);
    }

    @Override
    public void onTurnStart(Player player, PublicGameState state) {
        OutgoingMessage msg = new OutgoingMessage();
        msg.setType(MessageType.TURN_START);
        msg.setGameState(state);
        msg.setMessage(player.getName() + ", it's your turn");
        sendToPlayer(getSessionIdByPlayer(player), msg);

        OutgoingMessage broadcastMsg = new OutgoingMessage();
        broadcastMsg.setType(MessageType.TURN_START);
        broadcastMsg.setMessage(player.getName() + "'s turn");
        for (HumanPlayer p : players) {
            if (!p.equals(player)) {
                sendToPlayer(p.getSessionId(), broadcastMsg);
            }
        }
    }

    @Override
    public void onGameOver(Player winner, int finalScore) {
        status = RoomStatus.FINISHED;
        OutgoingMessage msg = new OutgoingMessage();
        msg.setType(MessageType.GAME_OVER);
        msg.setFinalScore(finalScore);
        msg.setMessage(winner.getName() + " is the winner and gains " + finalScore + " points");
        broadcastToRoom(msg);
    }

    private void broadcastToRoom(OutgoingMessage message) {
        messagingTemplate.convertAndSend("/topic/room/" + roomId, message);
    }

    private void sendToPlayer(String sessionId, OutgoingMessage message) {
        messagingTemplate.convertAndSendToUser(sessionId, "/queue/game", message);
    }

    private String getSessionIdByPlayer(Player player) {
        for (HumanPlayer p : players) {
            if (p.equals(player)) {
                return p.getSessionId();
            }
        }
        return null;
    }

    private void promptBid(Player bidder, String broadcastMessage, int currentHighestBid) {
        for (HumanPlayer p : players) {
            if (!p.equals(bidder)) {
                OutgoingMessage msg = new OutgoingMessage();
                msg.setType(MessageType.BIDDING_START);
                msg.setMessage(broadcastMessage);
                msg.setCurrentHighestBid(currentHighestBid);
                sendToPlayer(p.getSessionId(), msg);
            }
        }
        String sessionId = getSessionIdByPlayer(bidder);
        OutgoingMessage bidMsg = new OutgoingMessage();
        bidMsg.setType(MessageType.PROMPT_BID);
        bidMsg.setMessage("Please submit your bid");
        bidMsg.setCurrentHighestBid(currentHighestBid);
        sendToPlayer(sessionId, bidMsg);
    }

    public void submitBid(Player player, int bid) {
        gameEngine.submitBid(player, bid);
    }

    public void submitPlay(Player player, Play play) {
        gameEngine.submitPlay(player, play);
    }

    public void submitPass(Player player) {
        gameEngine.submitPass(player);
    }

    public String getRoomId() { return roomId; }
}
