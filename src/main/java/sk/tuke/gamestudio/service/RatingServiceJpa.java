package sk.tuke.gamestudio.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import sk.tuke.gamestudio.entity.Rating;

@Transactional
public class RatingServiceJpa implements RatingService {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void addRating(Rating rating) {
        entityManager.persist(rating);
    }

    @Override
    public double getAverageRating(String game) {
        var result = entityManager.createQuery("select avg(value) from Rating r where r.game = :game", Double.class)
                .setParameter("game", game)
                .getSingleResult();
        return result == null ? 0 : result.doubleValue();
    }
}
