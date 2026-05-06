package uz.aut.pmc.repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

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
        try {
            if (!Files.exists(Paths.get(FILE_NAME))) {
                return new ArrayList<>();
            }

            return Files.readAllLines(Paths.get(FILE_NAME))
                    .stream()
                    .filter(line -> line.contains("Score:"))
                    .collect(Collectors.toMap(
                            line -> line.split("\\|")[0].trim(),
                            line -> line,
                            (existing, replacement) ->
                                    parseScore(replacement) > parseScore(existing) ? replacement : existing
                    ))
                    .values()
                    .stream()
                    .sorted(Comparator.comparingInt(this::parseScore).reversed())
                    .limit(6)
                    .collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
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