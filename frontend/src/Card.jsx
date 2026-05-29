import React from 'react';
import { getCardImage } from '../utils/cardUtils';

function Card({ card, selected, onClick }) {
    return (
        <img
            src={getCardImage(card.rank, card.suit)}
            alt={`${card.rank} of ${card.suit}`}
            onClick={onClick}
            style={{
                width: '80px',
                cursor: 'pointer',
                transform: selected ? 'translateY(-15px)' : 'translateY(0)',
                transition: 'transform 0.1s ease',
                border: selected ? '2px solid blue' : 'none',
                borderRadius: '5px'
            }}
        />
    );
}

export default Card;