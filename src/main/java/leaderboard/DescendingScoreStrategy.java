package leaderboard;

import java.util.Comparator;

public class DescendingScoreStrategy implements ScoreStrategy {
    @Override
    public void addScore(Leaderboard leaderboard, String name, int score) {
        leaderboard.addScore(name, score);
    }

    @Override
    public void displayScores(Leaderboard leaderboard) {
        leaderboard.sortScores(Comparator.comparingInt(Leaderboard.ScoreEntry::getScore).reversed());
    }
}
