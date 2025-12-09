package global_utilities;

import leaderboard.Leaderboard;

import java.io.*;

import static leaderboard.Leaderboard.scores;

public class Files {
    public static void saveScores(String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Leaderboard.ScoreEntry entry : scores) {
                writer.write(entry.getName() + "," + entry.getScore());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace(); // Handle exceptions as needed
        }
    }

    public static void loadScores(Leaderboard leaderboard, String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    String name = parts[0];
                    int score = Integer.parseInt(parts[1]);
                    leaderboard.addScore(name, score); // Call your method to add score
                }
            }
        } catch (IOException e) {
            e.printStackTrace(); // Handle exceptions as needed
        }
    }
}
