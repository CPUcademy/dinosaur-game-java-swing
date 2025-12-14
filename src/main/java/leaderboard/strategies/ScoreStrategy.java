package leaderboard.strategies;

import leaderboard.Leaderboard;

public interface ScoreStrategy {
    void addScore(Leaderboard leaderboard, String name, int score, int speed);
    void displayScores(Leaderboard leaderboard);
}