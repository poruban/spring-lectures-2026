package sk.tuke.gamestudio.repository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.Repository;
import sk.tuke.gamestudio.entity.Score;

import java.util.List;

public interface ScoreRepository extends Repository<Score, Long> /*CrudRepository<Score, Long>*/ {
    Score save(Score score);

    List<Score> findFirst10ByGameOrderByValueDesc(String game);

    @Modifying
    @NativeQuery("DELETE FROM score")
    void reset();
}
