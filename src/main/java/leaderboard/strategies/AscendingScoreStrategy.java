package leaderboard.strategies;

import leaderboard.Leaderboard;
import leaderboard.ScoreEntry;

import java.util.Comparator;

// Przykładowa strategia
@SuppressWarnings("unused")
public class AscendingScoreStrategy implements ScoreStrategy {
    @Override
    public void addScore(Leaderboard leaderboard, String name, int score, int speed) {
        leaderboard.addScore(name, score, speed);
    }

    @Override
    public void displayScores(Leaderboard leaderboard) {
        leaderboard.sortScores(Comparator.comparingInt(ScoreEntry::score));
    }
}