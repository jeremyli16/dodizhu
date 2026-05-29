package com.jeremy.dodizhu.game;

public enum HandType {
    SINGLE,
    PAIR,
    TRIPLE,
    TRIPLE_WITH_SINGLE,
    TRIPLE_WITH_PAIR,
    SEQUENCE,           // 5+ consecutive singles
    PAIR_SEQUENCE,      // 3+ consecutive pairs
    TRIPLE_SEQUENCE,    // 2+ consecutive triples (airplane)
    AIRPLANE_WITH_SINGLES,
    AIRPLANE_WITH_PAIRS,
    BOMB,
    QUAD_WITH_SINGLES,
    QUAD_WITH_PAIRS,
    ROCKET,
    INVALID
}