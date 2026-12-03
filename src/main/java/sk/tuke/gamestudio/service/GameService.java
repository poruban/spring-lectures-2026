package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.dto.GameStats;
import sk.tuke.gamestudio.dto.ScoreGenre;
import sk.tuke.gamestudio.entity.Game;

import java.util.List;

public interface GameService {
    List<Game> findByGenre(String genre);

    List<ScoreGenre> selectScoreGenre();

    List<GameStats> selectGameStats();

    List<GameStats> selectGameStats(String genre);
}
