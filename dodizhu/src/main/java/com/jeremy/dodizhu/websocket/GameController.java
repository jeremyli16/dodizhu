package com.jeremy.dodizhu.websocket;

import com.jeremy.dodizhu.game.HumanPlayer;
import com.jeremy.dodizhu.game.Play;
import com.jeremy.dodizhu.message.IncomingMessage;
import com.jeremy.dodizhu.message.MessageType;
import com.jeremy.dodizhu.message.OutgoingMessage;
import com.jeremy.dodizhu.room.Room;
import com.jeremy.dodizhu.room.RoomManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class GameController {
    @Autowired
    private RoomManager roomManager;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/joinRoom")
    public void joinRoom(IncomingMessage message, SimpMessageHeaderAccessor headerAccessor) {
        String sessionId = headerAccessor.getSessionId();
        HumanPlayer player = new HumanPlayer(message.getPlayerName(), sessionId);
        Room room = getRoomOrError(message.getRoomId(), sessionId);
        if (room == null) return;
        OutgoingMessage msg = new OutgoingMessage();
        msg.setType(MessageType.ROOM_JOINED);
        msg.setRoomId(room.getRoomId());
        msg.setMessage(player.getName() + ", you have joined Room " + room.getRoomId());
        sendToPlayer(sessionId, msg);
    }

    @MessageMapping("/submitBid")
    public void submitBid(IncomingMessage message, SimpMessageHeaderAccessor headerAccessor) {
        String sessionId = headerAccessor.getSessionId();
        Room room = getRoomOrError(message.getRoomId(), sessionId);
        if (room == null) return;
        HumanPlayer player = getPlayerOrError(room, sessionId);
        if (player == null) return;
        room.submitBid(player, message.getBid());
    }

    @MessageMapping("/submitPlay")
    public void submitPlay(IncomingMessage message, SimpMessageHeaderAccessor headerAccessor) {
        String sessionId = headerAccessor.getSessionId();
        Room room = getRoomOrError(message.getRoomId(), sessionId);
        if (room == null) return;
        HumanPlayer player = getPlayerOrError(room, sessionId);
        if (player == null) return;
        Play play = new Play(player, message.getCards());
        room.submitPlay(player, play);
    }

    @MessageMapping("/submitPass")
    public void submitPass(IncomingMessage message, SimpMessageHeaderAccessor headerAccessor) {
        String sessionId = headerAccessor.getSessionId();
        Room room = getRoomOrError(message.getRoomId(), sessionId);
        if (room == null) return;
        HumanPlayer player = getPlayerOrError(room, sessionId);
        if (player == null) return;
        room.submitPass(player);
    }

    private void sendToPlayer(String sessionId, OutgoingMessage msg) {
        messagingTemplate.convertAndSendToUser(sessionId, "/queue/game", msg);
    }

    private void sendError(String sessionId, String errorMessage) {
        OutgoingMessage error = new OutgoingMessage();
        error.setType(MessageType.ERROR);
        error.setMessage(errorMessage);
        sendToPlayer(sessionId, error);
    }

    private Room getRoomOrError(String roomId, String sessionId) {
        Room room = roomManager.getRoom(roomId);
        if (room == null) {
            sendError(sessionId, "No room found");
        }
        return room;
    }

    private HumanPlayer getPlayerOrError(Room room, String sessionId) {
        HumanPlayer player = room.getPlayerBySessionId(sessionId);
        if (player == null) {
            sendError(sessionId, "Player not found");
        }
        return player;
    }
}
