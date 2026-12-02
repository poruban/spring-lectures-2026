package sk.tuke.gamestudio.game.mines.consoleui;

import org.springframework.beans.factory.annotation.Autowired;
import sk.tuke.gamestudio.entity.Score;
import sk.tuke.gamestudio.game.mines.core.FieldState;
import sk.tuke.gamestudio.game.mines.core.MineField;
import sk.tuke.gamestudio.service.GamePlayService;
import sk.tuke.gamestudio.service.ScoreService;

import java.util.Date;
import java.util.Scanner;
import java.util.regex.Pattern;

public class ConsoleUI {
    protected final MineField field;

    private final Scanner scanner = new Scanner(System.in);

    private static final Pattern REGEXP = Pattern.compile("([om])([a-z])([0-9])");

    private ScoreService scoreService;

    private GamePlayService gamePlayService;

    public ConsoleUI(MineField field) {
        this.field = field;
    }

    @Autowired
    public void setScoreService(ScoreService scoreService) {
        this.scoreService = scoreService;
    }

    @Autowired
    public void setGamePlayService(GamePlayService gamePlayService) {
        this.gamePlayService = gamePlayService;
    }

    public void play() {
        //gamePlayService.save(field.getGamePlay());
//        System.out.println(gamePlayService.findLast());

        printScores();

        printField();

        do {
            processInput();
            printField();
        } while (field.getState() == FieldState.PLAYING);

        if (field.getState() == FieldState.SOLVED) {
            System.out.println("Game solved");
            if (field.getGamePlay() != null) {
                saveScore();
                gamePlayService.save(field.getGamePlay());
            }
        } else if (field.getState() == FieldState.FAILED) {
            System.out.println("Game over");
        }
    }

    private void printField() {
        System.out.println(field.getState());
        printFieldHeader();
        printFieldBody();
    }

    private void printFieldHeader() {
        System.out.print(" ");
        for (var column = 0; column < field.getColumnCount(); column++) {
            System.out.print(" ");
            System.out.print(column + 1);
        }
        System.out.println();
    }

    private void printFieldBody() {
        for (var row = 0; row < field.getRowCount(); row++) {
            System.out.print((char) ('A' + row));
            for (var column = 0; column < field.getColumnCount(); column++) {
                var tile = field.getTile(row, column);
                System.out.print(" ");
                System.out.print(tile);
            }
            System.out.println();
        }
    }

    //Format of commands (case-insensitive): oa1 mb3 x
    protected void processInput() {
        System.out.print("Enter command: ");
        var line = scanner.nextLine().trim().toLowerCase();
        if ("x".equals(line))
            System.exit(0);
        var matcher = REGEXP.matcher(line);
        if (matcher.matches()) {
            var row = matcher.group(2).charAt(0) - 'a';
            var column = Integer.parseInt(matcher.group(3)) - 1;
            if ("o".equals(matcher.group(1)))
                field.openTile(row, column);
            else
                field.markTile(row, column);
        } else {
            System.err.println("Use commands: oa1 mb3 x");
        }
    }

    private void printScores() {
        var scores = scoreService.getTopScores("mines");

        System.out.println("---------------------------------------------------------------");
        for (int i = 0; i < scores.size(); i++) {
            var score = scores.get(i);
            System.out.printf("%d. %s %d\n", i + 1, score.getPlayer(), score.getValue());
        }
        System.out.println("---------------------------------------------------------------");

    }

    private void saveScore() {
        scoreService.addScore(
                new Score(System.getProperty("user.name"), "mines", field.getScore(), new Date()));
    }
}
