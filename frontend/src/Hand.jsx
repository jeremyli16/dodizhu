import Card from "./Card";
import {useState} from "react";

function Hand({ cards, onPlay, onPass, isMyTurn }) {
    const [selectedCards, setSelectedCards] = useState([]);
    
    const toggleCard = (card) => {
        // if card already selected, remove it
        // if not selected, add it
        if (selectedCards.includes(card)) {
            setSelectedCards(selectedCards.filter(c => c !== card));
        } else {
            setSelectedCards([...selectedCards, card]);
        }
    }
    
    const handlePlay = () => {
        // call onPlay with selectedCards
        // clear selectedCards after playing
        onPlay(selectedCards);
        setSelectedCards([]);
    }
    
    return (
        <div style={{ display: 'flex', flexDirection: 'row' }}>
            {cards.map((card, index) => (
                <Card
                    key={index}
                    card={card}
                    selected={selectedCards.includes(card)}
                    onClick={() => isMyTurn && toggleCard(card)}
                />
            ))}
            <button onClick={handlePlay} disabled={!isMyTurn || selectedCards.length === 0}>Play</button>
            <button onClick={onPass} disabled={!isMyTurn}>Pass</button>
        </div>
    );
}

export default Hand;