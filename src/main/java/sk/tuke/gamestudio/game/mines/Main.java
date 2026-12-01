package sk.tuke.gamestudio.game.mines;

import sk.tuke.gamestudio.game.mines.consoleui.ConsoleUI;
import sk.tuke.gamestudio.game.mines.core.*;

public class Main {
    public static void main(String[] args) {
        var field = new MineField(8, 9, 1);
        var ui = new ConsoleUI(field);
        ui.play();
    }
}
