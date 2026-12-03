package sk.tuke.gamestudio.repository;

import org.springframework.data.repository.CrudRepository;
import sk.tuke.gamestudio.entity.Game;

import java.util.List;

public interface GameRepository extends CrudRepository<Game, Long> {
    List<Game> findByGenre(String genre);
}
