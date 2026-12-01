package sk.tuke.gamestudio.game.mines.core;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public class Clue extends Tile {
    @Getter
    private final int value;

    @Override
    public String toString() {
        return getState() == TileState.OPEN ? String.valueOf(value) : super.toString();
    }
}
