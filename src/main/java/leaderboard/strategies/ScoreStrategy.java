package leaderboard.strategies;

import leaderboard.ScoreEntry;

import java.util.Comparator;

public interface ScoreStrategy {
    Comparator<ScoreEntry> comparator();
}
