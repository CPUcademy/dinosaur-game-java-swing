package leaderboard.strategies;

import leaderboard.ScoreEntry;

import java.util.Comparator;

// An example Strategy
@SuppressWarnings("unused")
public class AscendingScoreStrategy implements ScoreStrategy {
    @Override
    public Comparator<ScoreEntry> comparator() {
        return Comparator.comparingInt(ScoreEntry::score);
    }
}
