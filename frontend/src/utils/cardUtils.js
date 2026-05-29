export function getCardImage(rank, suit) {
    if (rank === 'BLACK_JOKER') return '/cards/Joker1.svg';
    if (rank === 'RED_JOKER') return '/cards/Joker2.svg';
    
    const rankMap = {
        'THREE': '3', 'FOUR': '4', 'FIVE': '5',
        'SIX': '6', 'SEVEN': '7', 'EIGHT': '8',
        'NINE': '9', 'TEN': '10', 'JACK': 'J',
        'QUEEN': 'Q', 'KING': 'K', 'ACE': 'A', 'TWO': '2'
    };
    const suitMap = {
        'SPADES': 'S', 'HEARTS': 'H',
        'DIAMONDS': 'D', 'CLUBS': 'C'
    };
    return `/cards/${rankMap[rank]}${suitMap[suit]}.svg`;
}

export function getCardBack() {
    return '/cards/CardBack.svg';
}