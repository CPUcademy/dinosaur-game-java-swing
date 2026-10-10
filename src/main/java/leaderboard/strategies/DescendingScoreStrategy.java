package leaderboard.strategies;

import leaderboard.ScoreEntry;

import java.util.Comparator;

public class DescendingScoreStrategy implements ScoreStrategy {
    @Override
    public Comparator<ScoreEntry> comparator() {
        return Comparator.comparingInt(ScoreEntry::score).reversed();
    }
}
