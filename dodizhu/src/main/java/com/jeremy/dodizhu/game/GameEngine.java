package com.jeremy.dodizhu.game;

import java.util.List;
import java.util.Random;

public class GameEngine implements RoundListener, BiddingListener {
    private List<Player> players;
    private GameState gameState;
    private Round currentRound;
    private BiddingPhase biddingPhase;
    private Deck deck;
    private GameListener listener;

    public GameEngine(List<Player> players, GameListener listener) {
        this.players = players;
        this.listener = listener;
    }

    public void startGame() {
        deck = new Deck();
        deck.shuffle();
        Deck.DealtHands hands = deck.deal();
        players.get(0).clearHand();
        players.get(1).clearHand();
        players.get(2).clearHand();
        players.get(0).receiveCards(hands.player1);
        players.get(1).receiveCards(hands.player2);
        players.get(2).receiveCards(hands.player3);
        List<Card> kitty = deck.getKitty();
        gameState = new GameState(players, kitty);
        int startingPlayerIndex = new Random().nextInt(players.size());
        biddingPhase = new BiddingPhase(players, kitty, this);
        biddingPhase.startBidding(startingPlayerIndex);
    }

    public void submitBid(Player player, int bid) {
        biddingPhase.submitBid(player, bid);
    }

    public void submitPlay(Player player, Play play) {
        boolean valid = currentRound.submitPlay(player, play);
        if (valid) {
            gameState.recordPlay(play, player == gameState.getLandlord());
        }
    }

    public void submitPass(Player player) {
        currentRound.pass(player);
    }

    private void startNewTrick(int startIndex) {
        currentRound = new Round(players, this);
        currentRound.startRound(startIndex);
    }

    private void endGame(Player winner) {
        int totalScore = ScoreCalculator.calculateFinalScore(winner, gameState.getLandlord(), players,
                biddingPhase.getCurMaxBid(), gameState.getBombCount(), gameState.getLandlordPlayCount());
        gameState.setGameOver(winner);
        listener.onGameOver(winner, totalScore);
    }

    @Override
    public void onRoundOver(Player winner) {
        gameState.updateAfterRound();
        Player gameWinner = gameState.checkForWinner();
        if (gameWinner == null) {
            int wIndex = players.indexOf(winner);
            startNewTrick(wIndex);
        } else {
            endGame(gameWinner);
        }
    }

    @Override
    public void onNextTurn(Player player) {
        PublicGameState pubState = gameState.getPublicView(player,
                currentRound.getCurrentPlay(), currentRound.getCurrentPlayer());
        listener.onTurnStart(player, pubState);
    }

    @Override
    public void onNextBidder(Player nextBidder, int currentHighestBid) {
        listener.onNextBidder(nextBidder, currentHighestBid);
    }

    @Override
    public void onBiddingStart(Player firstBidder, int currentHighestBid) {
        listener.onBiddingStart(firstBidder, currentHighestBid);
    }

    @Override
    public void onBiddingComplete(Player landlord) {
        if (landlord == null) {
            startGame(); // redeal
            return;
        }
        biddingPhase.assignLandlord(landlord);
        gameState.setLandlord(landlord);
        listener.onKittyRevealed(deck.getKitty(), landlord);
        int llIndex = players.indexOf(landlord);
        startNewTrick(llIndex);
        listener.onGameStart(gameState);
    }
}
