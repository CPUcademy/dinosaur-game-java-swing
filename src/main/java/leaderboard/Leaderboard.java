package leaderboard;

import leaderboard.strategies.ScoreStrategy;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("ClassCanBeRecord")
public class Leaderboard {
    private final List<ScoreEntry> scores;
    private final ScoreStrategy scoreStrategy;

    public Leaderboard(ScoreStrategy scoreStrategy) {
        scores = new ArrayList<>();
        this.scoreStrategy = scoreStrategy;
    }

    public void addScore(String name, int score, int speed) {
        scores.add(new ScoreEntry(name, score, speed));
        scores.sort(scoreStrategy.comparator());
    }

    public List<ScoreEntry> getScores() { return scores; }
}