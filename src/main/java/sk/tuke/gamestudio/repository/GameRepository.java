package sk.tuke.gamestudio.repository;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import sk.tuke.gamestudio.dto.ScoreGenre;
import sk.tuke.gamestudio.entity.Game;

import java.util.List;

public interface GameRepository extends CrudRepository<Game, Long> {
    List<Game> findByGenre(String genre);

    @Query("SELECT player, game, value AS score, genre FROM score s LEFT JOIN game g ON s.game = g.name")
    List<ScoreGenre> selectScoreGenre();
}
