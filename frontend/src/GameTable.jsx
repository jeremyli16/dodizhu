import React from 'react';
import Hand from './Hand';
import PlayerArea from './PlayerArea';
import BiddingPanel from './BiddingPanel';
import Card from './Card';

function GameTable({ myHand, opponents, currentPlay, kitty,
                       isMyTurn, isBiddingTurn, currentHighestBid,
                       onPlay, onPass, onBid }) {
    return (
        <div style={{
            display: 'flex',
            flexDirection: 'column',
            alignItems: 'center',
            height: '100vh',
            backgroundColor: 'green'  // card table green
        }}>
            <div style={{ display: 'flex', flexDirection: 'row' }}>
                {kitty && kitty.map((card, index) => (
                    <Card key={index} card={card} selected={false} onClick={() => {}} />
                ))}
            </div>

            {/* Middle row - left opponent, current play, right opponent */}
            <div style={{ display: 'flex', flexDirection: 'row', justifyContent: 'space-between' }}>
                <PlayerArea name={opponents[0].name} cardCount={opponents[0].cardCount} position="left" />
                <div style={{ display: 'flex', flexDirection: 'row' }}>
                    {currentPlay && currentPlay.cards.map((card, index) => (
                        <Card key={index} card={card} selected={false} onClick={() => {}} />
                    ))}
                </div>
                <PlayerArea name={opponents[1].name} cardCount={opponents[1].cardCount} position="right" />
            </div>

            <BiddingPanel
                isMyTurn={isBiddingTurn}
                currentHighestBid={currentHighestBid}
                onBid={onBid}
            />

            <Hand
                cards={myHand}
                onPlay={onPlay}
                onPass={onPass}
                isMyTurn={isMyTurn}
            />
        </div>
    );
}

export default GameTable;