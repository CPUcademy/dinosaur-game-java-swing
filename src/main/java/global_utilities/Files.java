package global_utilities;

import leaderboard.Leaderboard;
import leaderboard.ScoreEntry;

import java.io.*;

import static leaderboard.Leaderboard.scores;

public class Files {
    public static void saveScores(String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (ScoreEntry entry : scores) {
                writer.write(entry.name() + "," + entry.score() + "," + entry.speed());
                writer.newLine();
            }
        } catch (IOException ignored) {}
    }

    public static void loadScores(Leaderboard leaderboard, String filename) {
        File file = new File(filename);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String name = parts[0];
                    int score = Integer.parseInt(parts[1]);
                    int speed = Integer.parseInt(parts[2]);
                    leaderboard.addScore(name, score, speed);
                }
            }
        } catch (IOException | NumberFormatException ignored) {}
    }
}