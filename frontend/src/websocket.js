import { Client } from '@stomp/stompjs';
import SockJS from 'sockjs-client';

let client = null;
let roomId = null;

export function connect(onMessage) {
    client = new Client({
        webSocketFactory: () => new SockJS('http://localhost:8080/ws'),
        onConnect: () => {
            // subscribe to personal queue
            client.subscribe('/user/queue/game', (message) => {
                const data = JSON.parse(message.body);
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