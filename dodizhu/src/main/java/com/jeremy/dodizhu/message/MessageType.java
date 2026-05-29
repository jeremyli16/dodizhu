package com.jeremy.dodizhu.message;

public enum MessageType {
    // incoming
    JOIN_ROOM,
    SUBMIT_BID,
    SUBMIT_PLAY,
    SUBMIT_PASS,

    // outgoing
    ROOM_JOINED,
    GAME_START,
    BIDDING_START,
    PROMPT_BID,
    KITTY_REVEALED,
    TURN_START,
    GAME_OVER,
    ERROR
}
