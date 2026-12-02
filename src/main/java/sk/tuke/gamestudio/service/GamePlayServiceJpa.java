package sk.tuke.gamestudio.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import sk.tuke.gamestudio.entity.mines.GamePlay;

@Transactional
public class GamePlayServiceJpa implements GamePlayService {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void save(GamePlay gamePlay) {
        entityManager.persist(gamePlay);
    }

    @Override
    public GamePlay findById(long id) {
        return entityManager.find(GamePlay.class, id);
    }

    @Override
    public GamePlay findLast() {
        try {
            return entityManager.createQuery("select g from GamePlay g where g.id = (select max(g2.id) from GamePlay g2)", GamePlay.class)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}
