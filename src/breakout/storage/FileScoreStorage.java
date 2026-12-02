package breakout.storage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileScoreStorage implements HighScoreStorage {

    private final Path filePath = Path.of("highscore.txt");

    @Override
    public int loadHighScore() {
        try {
            if (Files.exists(filePath)) {
                String content = Files.readString(filePath).trim();
                return Integer.parseInt(content);
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }

        return 0;
    }

    @Override
    public void saveHighScore(int score) {
        try {
            int currentHighScore = loadHighScore();

            if (score > currentHighScore) {
                Files.writeString(filePath, String.valueOf(score));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
