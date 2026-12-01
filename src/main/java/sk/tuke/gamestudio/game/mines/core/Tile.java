package sk.tuke.gamestudio.game.mines.core;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

public abstract class Tile {
    @Getter
    @Setter(AccessLevel.PACKAGE)
    private TileState state = TileState.CLOSED;

    @Override
    public String toString() {
        return getState() == TileState.MARKED ? "M" : "-";
    }
}
