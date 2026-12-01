package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.entity.Score;

import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ScoreServiceFile implements ScoreService {

    @Override
    public void addScore(Score score) {
        var scores = getTopScores(score.getGame());
        try (var output = new ObjectOutputStream(new FileOutputStream(getFileName(score.getGame())))) {
            scores.add(score);
            output.writeObject(scores);
        } catch (IOException e) {
            throw new GameStudioException("Error saving score", e);
        }
    }

    @Override
    public List<Score> getTopScores(String game) {
        if (!new File(getFileName(game)).exists())
            return new ArrayList<>();

        try (var input = new ObjectInputStream(new FileInputStream(getFileName(game)))) {
            return ((List<Score>) input.readObject()).stream()
                    .sorted(Comparator.comparingInt(Score::getValue).reversed())
                    .limit(10)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new GameStudioException("Error loading score", e);
        }
    }

    @Override
    public void reset() {
        new File(getFileName("mines")).delete();
    }

    private String getFileName(String game) {
        return String.format("%s.bin", game);
    }
}
