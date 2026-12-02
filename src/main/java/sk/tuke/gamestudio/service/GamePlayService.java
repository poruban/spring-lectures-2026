package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.entity.mines.GamePlay;

public interface GamePlayService {
    void save(GamePlay gamePlay);

    GamePlay findById(long id);

    GamePlay findLast();
}
