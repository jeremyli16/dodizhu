import React from 'react';
import { getCardBack } from '../utils/cardUtils';

function PlayerArea({ name, cardCount, position }) {
    return (
        <div style={{
            display: 'flex',
            flexDirection: 'column',
            alignItems: 'center',
            padding: '10px'
        }}>
            <p style={{ fontWeight: 'bold', marginBottom: '5px' }}>{name}</p>
            <p style={{ marginBottom: '5px' }}>{cardCount} cards</p>
            <div style={{ display: 'flex', flexDirection: 'row' }}>
                {Array.from({ length: cardCount }).map((_, index) => (
                    <img
                        key={index}
                        src={getCardBack()}
                        alt="card back"
                        style={{
                            width: '30px',
                            marginLeft: index === 0 ? '0' : '-15px'
                        }}
                    />
                ))}
            </div>
        </div>
    );
}

export default PlayerArea;