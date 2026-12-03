package sk.tuke.gamestudio;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Commit;
import sk.tuke.gamestudio.entity.Rating;
import sk.tuke.gamestudio.service.RatingService;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Transactional
//@ActiveProfiles("test")
class RatingServiceTest {
    @PersistenceContext
    private EntityManager entityManager;

    @Autowired
    private RatingService ratingService;

    @Test
    @Commit
    void getTopScores() {
        resetRating();

        ratingService.addRating(new Rating("jaro", "mines", 5, new Date()));
        ratingService.addRating(new Rating("jaro", "mines", 3, new Date()));
        ratingService.addRating(new Rating("jaro", "mines", 1, new Date()));

        assertEquals(3, ratingService.getAverageRating("mines"));
    }

    @Test
    void getTopScoresEmpty() {
        resetRating();

        assertEquals(0, ratingService.getAverageRating("mines"));
    }


    void resetRating() {
        entityManager.createNativeQuery("delete from rating").executeUpdate();
    }
}
