import React from 'react';

function BiddingPanel({ isMyTurn, currentHighestBid, onBid }) {
    if (!isMyTurn) return null;

    return (
        <div>
            <p>Your turn to bid</p>
            {[0, 1, 2, 3].map(bid => (
                <button
                    key={bid}
                    onClick={() => onBid(bid)}
                    disabled={bid !== 0 && bid <= currentHighestBid}
                >
                    {bid === 0 ? 'Pass' : bid}
                </button>
            ))}
        </div>
    );
}

export default BiddingPanel;