package sk.tuke.gamestudio.repository;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import sk.tuke.gamestudio.dto.GameStats;
import sk.tuke.gamestudio.dto.ScoreGenre;
import sk.tuke.gamestudio.entity.Game;

import java.util.List;

public interface GameRepository extends CrudRepository<Game, Long> {
    List<Game> findByGenre(String genre);

    @Query("SELECT player, game, value AS score, genre FROM score s LEFT JOIN game g ON s.game = g.name")
    List<ScoreGenre> selectScoreGenre();

    @Query("SELECT genre, game, COUNT(*) AS count_played, SUM(s.value) AS total_score FROM score s LEFT JOIN game g ON s.game = g.name GROUP BY genre, game")
    List<GameStats> selectGameStats();

    @Query("SELECT genre, game, COUNT(*) AS count_played, SUM(s.value) AS total_score FROM score s LEFT JOIN game g ON s.game = g.name WHERE g.genre = :genre GROUP BY genre, game")
    List<GameStats> selectGameStats(String genre);
}

