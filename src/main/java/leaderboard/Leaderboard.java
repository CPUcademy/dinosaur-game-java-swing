package leaderboard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Leaderboard {
    public static List<ScoreEntry> scores;
    private final ScoreStrategy scoreStrategy;

    public Leaderboard(ScoreStrategy scoreStrategy) {
        scores = new ArrayList<>();
        this.scoreStrategy = scoreStrategy;
    }

    public void addScore(String name, int score) {
        ScoreEntry entry = new ScoreEntry(name, score);
        scores.add(entry);
        scoreStrategy.displayScores(this); // Call to display or sort scores
    }

    public void sortScores(Comparator<ScoreEntry> comparator) {
        Collections.sort(scores, comparator);
    }

    public List<ScoreEntry> getScores() {
        return scores;
    }

    public static class ScoreEntry {
        private final String name;
        private final int score;

        public ScoreEntry(String name, int score) {
            this.name = name;
            this.score = score;
        }

        public String getName() {
            return name;
        }

        public int getScore() {
            return score;
        }
    }
}
