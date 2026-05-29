package com.jeremy.dodizhu.game;

public class HumanPlayer extends Player{
    private String sessionId;

    public HumanPlayer(String name, String sessionId) {
        super(name);
        this.sessionId = sessionId;
    }

    public String getSessionId() { return sessionId; }
}
