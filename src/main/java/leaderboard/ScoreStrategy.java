package leaderboard;

public interface ScoreStrategy {
    void addScore(Leaderboard leaderboard, String name, int score);
    void displayScores(Leaderboard leaderboard);
}
