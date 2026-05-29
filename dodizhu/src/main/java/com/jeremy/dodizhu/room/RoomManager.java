package com.jeremy.dodizhu.room;

import com.jeremy.dodizhu.game.HumanPlayer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class RoomManager {
    private Map<String, Room> rooms;
    private SimpMessagingTemplate messagingTemplate;

    @Autowired
    public RoomManager(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
        this.rooms = new ConcurrentHashMap<>();
    }

    public Room createRoom() {
        String roomId = UUID.randomUUID().toString();
        Room r = new Room(roomId, messagingTemplate);
        rooms.putIfAbsent(roomId, r);
        return r;
    }

    public Room findAvailableRoom() {
        for (Map.Entry<String, Room> ele : rooms.entrySet()) {
            Room r = ele.getValue();
            if (r.getStatus().equals(Room.RoomStatus.WAITING) && !r.isFull()) {
                return r;
            }
        }
        return null;
    }

    public Room getRoom(String roomId) {
        return rooms.get(roomId);
    }

    public void removeRoom(String roomId) {
        Room room = rooms.get(roomId);
        if (room != null && room.getStatus().equals(Room.RoomStatus.FINISHED)) {
            rooms.remove(roomId);
        }
    }

    public Room joinOrCreateRoom(HumanPlayer player) {
        Room availableRoom = findAvailableRoom();
        if (availableRoom != null) {
            availableRoom.addPlayer(player);
            return availableRoom;
        } else {
            Room newRoom = createRoom();
            newRoom.addPlayer(player);
            return newRoom;
        }
    }
}
