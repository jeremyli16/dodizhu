import React, { useState, useEffect } from 'react';
import { connect, joinRoom, submitBid, submitPlay, submitPass } from './services/websocket';
import GameTable from './components/GameTable';

function App() {
  const [playerName, setPlayerName] = useState('');
  const [joined, setJoined] = useState(false);
  const [myHand, setMyHand] = useState([]);
  const [opponents, setOpponents] = useState([]);
  const [currentPlay, setCurrentPlay] = useState(null);
  const [kitty, setKitty] = useState(null);
  const [isMyTurn, setIsMyTurn] = useState(false);
  const [isBiddingTurn, setIsBiddingTurn] = useState(false);
  const [currentHighestBid, setCurrentHighestBid] = useState(0);
  const [gameOverMessage, setGameOverMessage] = useState(null);

  useEffect(() => {
    connect(handleMessage);
  }, []);

  function handleMessage(message) {
    switch (message.type) {
      case 'ROOM_JOINED':
        setJoined(true);
        break;
      case 'GAME_START':
        setMyHand(message.gameState.myHand);
        const opponents = Object.entries(message.gameState.otherHandSizes).map(([name, count]) => ({
          name,
          cardCount: count
        }));
        setOpponents(opponents);
        break;
      case 'KITTY_REVEALED':
        setKitty(message.kitty);
        break;
      case 'BIDDING_START':
        setIsBiddingTurn(false);
        break;
      case 'PROMPT_BID':
        setIsBiddingTurn(true);
        break;
      case 'TURN_START':
        if (message.gameState) {
          setMyHand(message.gameState.myHand);
          setCurrentPlay(message.gameState.lastPlay);
          const updatedOpponents = Object.entries(message.gameState.otherHandSizes).map(([name, count]) => ({
            name,
            cardCount: count
          }));
          setOpponents(updatedOpponents);
          setIsMyTurn(message.gameState.currentTurn === playerName);
        } else {
          setIsMyTurn(false);
        }
        break;
      case 'GAME_OVER':
        setGameOverMessage(message.message);
        break;
      case 'ERROR':
        // show error somehow
        break;
    }
  }

  function isValidName(name) {
    const trimmed = name.trim();
    return /^[a-zA-Z0-9 ]{1,20}$/.test(trimmed);
  }

  function handleJoin() {
    if (isValidName(playerName)) {
      joinRoom(playerName);
    }
  }

  function handlePlay(selectedCards) {
    submitPlay(selectedCards);
  }

  function handleBid(bid) {
    submitBid(bid);
    setIsBiddingTurn(false);
  }

  if (!joined) {
    return (
        <div>
          <input
              value={playerName}
              onChange={(e) => setPlayerName(e.target.value)}
              placeholder="Enter your name"
          />
          <button onClick={handleJoin}>Join Game</button>
        </div>
    );
  }

  return (
      <GameTable
          myHand={myHand}
          opponents={opponents}
          currentPlay={currentPlay}
          kitty={kitty}
          isMyTurn={isMyTurn}
          isBiddingTurn={isBiddingTurn}
          currentHighestBid={currentHighestBid}
          onPlay={handlePlay}
          onPass={submitPass}
          onBid={handleBid}
      />
  );
}

export default App;
