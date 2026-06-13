import { Client } from '@stomp/stompjs';
import SockJS from 'sockjs-client';

let client = null;
let roomId = null;

export function connect(onMessage) {
    client = new Client({
        webSocketFactory: () => new SockJS('http://localhost:8080/ws'),
        onConnect: () => {
            client.subscribe('/user/queue/game', (message) => {
                const data = JSON.parse(message.body);

                if (data.type === 'ROOM_JOINED') {
                    roomId = data.roomId;
                    client.subscribe(`/topic/room/${roomId}`, (msg) => {
                        onMessage(JSON.parse(msg.body));
                    });
                }

                onMessage(data);
            });
        }
    });
    client.activate();
}

export function joinRoom(playerName) {
    client.publish({
        destination: '/app/joinRoom',
        body: JSON.stringify({ type: 'JOIN_ROOM', playerName })
    });
}

export function submitBid(bid) {
    client.publish({
        destination: '/app/submitBid',
        body: JSON.stringify({ type: 'SUBMIT_BID', roomId, bid })
    });
}

export function submitPlay(cards) {
    client.publish({
        destination: '/app/submitPlay',
        body: JSON.stringify({ type: 'SUBMIT_PLAY', roomId, cards })
    });
}

export function submitPass() {
    client.publish({
        destination: '/app/submitPass',
        body: JSON.stringify({ type: 'SUBMIT_PASS', roomId })
    });
}