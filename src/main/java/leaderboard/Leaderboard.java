package leaderboard;

import leaderboard.strategies.ScoreStrategy;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@SuppressWarnings("ClassCanBeRecord")
public class Leaderboard {
    public static List<ScoreEntry> scores;
    public final ScoreStrategy scoreStrategy;

    public Leaderboard(ScoreStrategy scoreStrategy) {
        scores = new ArrayList<>();
        this.scoreStrategy = scoreStrategy;
    }

    public void addScore(String name, int score, int speed) {
        ScoreEntry entry = new ScoreEntry(name, score, speed);
        scores.add(entry);
        scoreStrategy.displayScores(this);
    }

    public void sortScores(Comparator<ScoreEntry> comparator) { scores.sort(comparator); }
    public List<ScoreEntry> getScores() { return scores; }
}