function Hand({ cards, onPlay, onPass, isMyTurn }) {
    const [selectedCards, setSelectedCards] = useState([]);
    
    const toggleCard = (card) => {
        // if card already selected, remove it
        // if not selected, add it
    }
    
    const handlePlay = () => {
        // call onPlay with selectedCards
        // clear selectedCards after playing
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
            <button onClick={handlePlay} disabled={!isMyTurn}>Play</button>
            <button onClick={onPass} disabled={!isMyTurn}>Pass</button>
        </div>
    );
}