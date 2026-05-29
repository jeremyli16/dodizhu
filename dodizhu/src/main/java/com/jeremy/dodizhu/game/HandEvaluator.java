package com.jeremy.dodizhu.game;

import java.util.*;

public class HandEvaluator {
    private static Map<Card.Rank, Integer> getRankCounts(List<Card> cards) {
        Map<Card.Rank, Integer> counts = new HashMap<>();
        for (Card c : cards) {
            counts.put(c.getRank(), counts.getOrDefault(c.getRank(), 0) + 1);
        }
        return counts;
    }

    private static Map<Integer, List<Card.Rank>> getCardFreqs(Map<Card.Rank, Integer> counts) {
        Map<Integer, List<Card.Rank>> cardFreqs = new HashMap<>();
        for (Map.Entry<Card.Rank, Integer> ele : counts.entrySet()) {
            cardFreqs.computeIfAbsent(ele.getValue(), k -> new ArrayList<>()).add(ele.getKey());
        }
        return cardFreqs;
    }

    public static HandType classifyHand(List<Card> cards) {
        if (cards == null || cards.isEmpty()) return HandType.INVALID;

        List<Card> sortedCards = new ArrayList<>(cards);
        Collections.sort(sortedCards);

        Map<Card.Rank, Integer> counts = getRankCounts(sortedCards);
        Map<Integer, List<Card.Rank>> cardFreqs = getCardFreqs(counts);
        int size = cards.size();

        if (isRocket(sortedCards)) return HandType.ROCKET;
        if (isBomb(cardFreqs, size)) return HandType.BOMB;
        if (isSingle(size)) return HandType.SINGLE;
        if (isPair(cardFreqs, size)) return HandType.PAIR;
        if (isTriple(cardFreqs, size)) return HandType.TRIPLE;
        if (isTripleWithSingle(cardFreqs, size)) return HandType.TRIPLE_WITH_SINGLE;
        if (isTripleWithPair(cardFreqs, size)) return HandType.TRIPLE_WITH_PAIR;
        if (isSequence(cardFreqs)) return HandType.SEQUENCE;
        if (isPairSequence(cardFreqs)) return HandType.PAIR_SEQUENCE;
        if (isTripleSequence(cardFreqs)) return HandType.TRIPLE_SEQUENCE;
        if (isAirplaneWithSingles(cardFreqs)) return HandType.AIRPLANE_WITH_SINGLES;
        if (isAirplaneWithPairs(cardFreqs)) return HandType.AIRPLANE_WITH_PAIRS;
        if (isQuadWithSingles(cardFreqs, size)) return HandType.QUAD_WITH_SINGLES;
        if (isQuadWithPairs(cardFreqs, size)) return HandType.QUAD_WITH_PAIRS;

        return HandType.INVALID;
    }

    private static boolean isRocket(List<Card> cards) {
        return cards.size() == 2 && cards.stream().allMatch(Card::isJoker);
    }

    private static boolean isBomb(Map<Integer, List<Card.Rank>> cardFreqs, int size) {
        return cardFreqs.containsKey(4) && size == 4;
    }

    private static boolean isSingle(int size) {
        return size == 1;
    }

    private static boolean isPair(Map<Integer, List<Card.Rank>> cardFreqs, int size) {
        return cardFreqs.containsKey(2) && size == 2;
    }

    private static boolean isTriple(Map<Integer, List<Card.Rank>> cardFreqs, int size) {
        return cardFreqs.containsKey(3) && size == 3;
    }

    private static boolean isTripleWithSingle(Map<Integer, List<Card.Rank>> cardFreqs, int size) {
        return cardFreqs.containsKey(3) && cardFreqs.containsKey(1) && size == 4;
    }

    private static boolean isTripleWithPair(Map<Integer, List<Card.Rank>> cardFreqs, int size) {
        return cardFreqs.containsKey(3) && cardFreqs.containsKey(2) && size == 5;
    }

    private static boolean isSequence(Map<Integer, List<Card.Rank>> cardFreqs) {
        if (cardFreqs.size() > 1 || !cardFreqs.containsKey(1)) return false;
        if (!isValidSequenceRanks(cardFreqs.get(1))) return false;
        if (!isConsecutive(cardFreqs.get(1))) return false;
        return cardFreqs.get(1).size() >= 5;
    }

    private static boolean isPairSequence(Map<Integer, List<Card.Rank>> cardFreqs) {
        if (!cardFreqs.containsKey(2) || cardFreqs.size() > 1) return false;
        if (!isValidSequenceRanks(cardFreqs.get(2))) return false;
        if (!isConsecutive(cardFreqs.get(2))) return false;
        return cardFreqs.get(2).size() >= 3;
    }

    private static boolean isTripleSequence(Map<Integer, List<Card.Rank>> cardFreqs) {
        if (!cardFreqs.containsKey(3) || cardFreqs.size() > 1) return false;
        if (!isValidSequenceRanks(cardFreqs.get(3))) return false;
        if (!isConsecutive(cardFreqs.get(3))) return false;
        return cardFreqs.get(3).size() >= 2;
    }

    private static boolean isAirplaneWithSingles(Map<Integer, List<Card.Rank>> cardFreqs) {
        if (!cardFreqs.containsKey(3) || !cardFreqs.containsKey(1) || cardFreqs.size() > 2) return false;
        if (!isValidSequenceRanks(cardFreqs.get(3))) return false;
        if (!isConsecutive(cardFreqs.get(3))) return false;
        int tripleCount = cardFreqs.get(3).size();
        return tripleCount >= 2 && cardFreqs.get(1).size() == tripleCount;
    }

    private static boolean isAirplaneWithPairs(Map<Integer, List<Card.Rank>> cardFreqs) {
        if (!cardFreqs.containsKey(3) || !cardFreqs.containsKey(2) || cardFreqs.size() > 2) return false;
        if (!isValidSequenceRanks(cardFreqs.get(3))) return false;
        if (!isConsecutive(cardFreqs.get(3))) return false;
        int tripleCount = cardFreqs.get(3).size();
        return tripleCount >= 2 && cardFreqs.get(2).size() == tripleCount;
    }

    private static boolean isQuadWithSingles(Map<Integer, List<Card.Rank>> cardFreqs, int size) {
        if (!cardFreqs.containsKey(4) || !cardFreqs.containsKey(1) || cardFreqs.size() > 2) return false;
        return  cardFreqs.get(1).size() == 2 && size == 6;
    }

    private static boolean isQuadWithPairs(Map<Integer, List<Card.Rank>> cardFreqs, int size) {
        if (!cardFreqs.containsKey(4) || !cardFreqs.containsKey(2) || cardFreqs.size() > 2) return false;
        return  cardFreqs.get(2).size() == 2 && size == 8;
    }

    private static boolean isValidSequenceRanks(List<Card.Rank> ranks) {
        for (Card.Rank r : ranks) {
            if (r == Card.Rank.TWO || r.isJoker()) return false;
        }
        return true;
    }

    private static boolean isConsecutive(List<Card.Rank> ranks) {
        List<Card.Rank> sorted = new ArrayList<>(ranks);
        sorted.sort(Comparator.comparingInt(Card.Rank::getValue));
        for (int i = 1; i < sorted.size(); i++) {
            if (sorted.get(i).getValue() - sorted.get(i-1).getValue() != 1) return false;
        }
        return true;
    }

    public static boolean isValid(List<Card> cards) {
        return classifyHand(cards) != HandType.INVALID;
    }

    public static boolean beats(Play incoming, Play current) {
        List<Card> inCards = incoming.getCards();
        List<Card> curCards = current.getCards();
        HandType inType = incoming.getHandType();
        HandType curType = current.getHandType();

        if (inType == HandType.ROCKET) return true;
        if (inType == HandType.BOMB) {
            if (curType != HandType.BOMB) {
                return true;
            }
            return getPlayRank(inCards, inType) > getPlayRank(curCards, inType);
        }
        if (inType == HandType.SEQUENCE || inType == HandType.PAIR_SEQUENCE || inType == HandType.TRIPLE_SEQUENCE
        || inType == HandType.AIRPLANE_WITH_SINGLES || inType == HandType.AIRPLANE_WITH_PAIRS) {
            if (inCards.size() != curCards.size()) return false;
        }
        if (inType == HandType.QUAD_WITH_SINGLES || inType == HandType.QUAD_WITH_PAIRS) {
            if (inCards.size() != curCards.size()) return false;
        }
        if (inType != curType) return false;
        return getPlayRank(inCards, inType) > getPlayRank(curCards, inType);
    }

    public static int getPlayRank(List<Card> cards, HandType type) {
        if (type == HandType.AIRPLANE_WITH_SINGLES || type == HandType.AIRPLANE_WITH_PAIRS) {
            Map<Card.Rank, Integer> counts = getRankCounts(cards);
            return counts.entrySet().stream()
                    .filter(e -> e.getValue() == 3)
                    .mapToInt(e -> e.getKey().getValue())
                    .max()
                    .getAsInt();
        }
        if (type == HandType.QUAD_WITH_SINGLES || type == HandType.QUAD_WITH_PAIRS) {
            Map<Card.Rank, Integer> counts = getRankCounts(cards);
            return counts.entrySet().stream()
                    .filter(e -> e.getValue() == 4)
                    .mapToInt(e -> e.getKey().getValue())
                    .max()
                    .getAsInt();
        }
        return cards.get(cards.size() - 1).getValue();
    }
}
