package sk.tuke.gamestudio.game.mines.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MineFieldTest {

    @Test
    void newFieldTile() {
        assertThrows(IllegalArgumentException.class, () -> new MineField(10, 10, 100));
    }

    @Test
    void openTile() {
        var field = new MineField(8, 9, 10);
        field.openTile(0, 1);
        assertEquals(TileState.OPEN, field.getTile(0, 1).getState());
    }

    @Test
    void openTileOnEdge() {
        var field = new MineField(8, 9, 10);
        field.openTile(7, 8);
        assertEquals(TileState.OPEN, field.getTile(7, 8).getState());
    }

    @Test
    void markTile() {
        var field = new MineField(8, 9, 10);
        field.markTile(0, 1);
        assertEquals(TileState.MARKED, field.getTile(0, 1).getState());
    }

    @Test
    void unmarkTile() {
        var field = new MineField(8, 9, 10);
        field.markTile(0, 1);
        field.markTile(0, 1);
        assertEquals(TileState.CLOSED, field.getTile(0, 1).getState());
    }
}
