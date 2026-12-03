package sk.tuke.gamestudio;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import sk.tuke.gamestudio.dto.GameStats;
import sk.tuke.gamestudio.entity.Score;
import sk.tuke.gamestudio.service.GameService;
import sk.tuke.gamestudio.service.ScoreService;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class GameServiceTest {
    @Autowired
    private GameService gameService;

    @Autowired
    private ScoreService scoreService;

    @Test
    void selectGameStats() {
        scoreService.reset();

        scoreService.addScore(new Score("jaro", "mines", 100, new Date()));
        scoreService.addScore(new Score("jaro", "mines", 150, new Date()));
        scoreService.addScore(new Score("jaro", "mines", 200, new Date()));

        scoreService.addScore(new Score("jaro", "stones", 50, new Date()));
        scoreService.addScore(new Score("jaro", "stones", 150, new Date()));
        var gameStats = gameService.selectGameStats();

        assertEquals(2, gameStats.size());
        verifyGame(gameStats.get(0));
        verifyGame(gameStats.get(1));
    }

    private void verifyGame(GameStats game) {
        if ("mines".equals(game.getGame())) {
            assertEquals(3, game.getCountPlayed());
            assertEquals(450, game.getTotalScore());
        } else if ("stones".equals(game.getGame())) {
            assertEquals(2, game.getCountPlayed());
            assertEquals(200, game.getTotalScore());
        } else {
            throw new AssertionError();
        }
    }
}
