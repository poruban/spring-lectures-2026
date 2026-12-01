package sk.tuke.gamestudio.game.mines.core;

public class Mine extends Tile {
    public String toString() {
        return getState() == TileState.OPEN ? "X" : super.toString();
    }
}
