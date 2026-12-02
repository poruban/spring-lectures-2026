package sk.tuke.gamestudio.game.mines.consoleui;

import sk.tuke.gamestudio.entity.mines.GamePlay;
import sk.tuke.gamestudio.game.mines.core.MineField;

public class ReplayConsoleUI extends ConsoleUI {
    private final GamePlay gamePlay;

    private int currentCommandIndex = 0;

    public ReplayConsoleUI(GamePlay gamePlay) {
        super(new MineField(gamePlay));
        this.gamePlay = gamePlay;
    }

    @Override
    protected void processInput() {
        gamePlay.getCommands().get(currentCommandIndex).execute(field);
        currentCommandIndex++;
    }
}
