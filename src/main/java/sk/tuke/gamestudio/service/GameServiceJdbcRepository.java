package sk.tuke.gamestudio.service;

import org.springframework.beans.factory.annotation.Autowired;
import sk.tuke.gamestudio.dto.ScoreGenre;
import sk.tuke.gamestudio.entity.Game;
import sk.tuke.gamestudio.repository.GameRepository;

import java.util.List;

public class GameServiceJdbcRepository implements GameService {
    @Autowired
    private GameRepository gameRepository;

    @Override
    public List<Game> findByGenre(String genre) {
        return gameRepository.findByGenre(genre);
    }

    @Override
    public List<ScoreGenre> selectScoreGenre() {
        return gameRepository.selectScoreGenre();
    }
}
