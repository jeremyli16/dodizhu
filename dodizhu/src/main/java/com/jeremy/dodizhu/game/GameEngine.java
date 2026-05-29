package com.jeremy.dodizhu.game;

import java.util.List;
import java.util.Random;

public class GameEngine implements RoundListener, BiddingListener {
    private List<Player> players;
    private GameState gameState;
    private Round currentRound;
    private BiddingPhase biddingPhase;
    private Deck deck;
    private int startingPlayerIndex;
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
        startingPlayerIndex = new Random().nextInt(players.size());
        biddingPhase = new BiddingPhase(players, kitty, this);
        biddingPhase.startBidding(startingPlayerIndex);
        listener.onBiddingStart(players.get(startingPlayerIndex));
    }

    public void submitBid(Player player, int bid) {
        biddingPhase.submitBid(player, bid);
        if (biddingPhase.isBiddingComplete() && gameState.getLandlord() == null) {
            startGame();
        }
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

    public PublicGameState getPublicViewFor(Player player) {
        return gameState.getPublicView(
                player,
                currentRound != null ? currentRound.getCurrentPlay() : null,
                currentRound != null ? currentRound.getCurrentPlayer() : null
        );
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
    public void onNextBidder(Player nextBidder) {
        listener.onNextBidder(nextBidder);
    }

    @Override
    public void onBiddingComplete(Player landlord) {
        biddingPhase.assignLandlord(landlord);
        gameState.setLandlord(landlord);
        listener.onKittyRevealed(deck.getKitty(), landlord);
        int llIndex = players.indexOf(landlord);
        startNewTrick(llIndex);
        listener.onGameStart(gameState);
    }
}
