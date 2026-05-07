package uz.aut.pmc.repository;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.*;

public class StatsRepository {

    private static final String FILE_NAME = "stats.txt";

    public void saveRecord(String user, int score, String mode) {
        String data = String.format("%s | Score: %d\n", user, score);
        try {
            Files.write(
                    Paths.get(FILE_NAME),
                    data.getBytes(),
                    StandardOpenOption.APPEND,
                    StandardOpenOption.CREATE
            );
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<String> getTop5() {

        List<String> result = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return result;
        }

        Map<String, String> bestScores = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                if (!line.contains("Score:")) {
                    continue;
                }

                String username = line.split("\\|")[0].trim();

                if (!bestScores.containsKey(username)) {
                    bestScores.put(username, line);
                } else {

                    String existing = bestScores.get(username);

                    if (parseScore(line) > parseScore(existing)) {
                        bestScores.put(username, line);
                    }
                }
            }

            List<String> scores = new ArrayList<>(bestScores.values());

            scores.sort((a, b) -> Integer.compare(
                    parseScore(b),
                    parseScore(a)
            ));

            for (int i = 0; i < scores.size() && i < 5; i++) {
                result.add(scores.get(i));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return result;
    }

    private int parseScore(String line) {
        try {
            String scorePart = line.substring(line.lastIndexOf("Score:") + 6).trim();
            return Integer.parseInt(scorePart);
        } catch (Exception e) {
            return 0;
        }
    }
}