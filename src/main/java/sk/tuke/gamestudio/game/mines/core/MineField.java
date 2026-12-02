package sk.tuke.gamestudio.game.mines.core;

import lombok.Getter;
import sk.tuke.gamestudio.entity.mines.CommandType;
import sk.tuke.gamestudio.entity.mines.GamePlay;
import sk.tuke.gamestudio.entity.mines.MineCoordinate;

import java.util.Random;
import java.util.Set;

public class MineField {
    @Getter
    private final int rowCount;

    @Getter
    private final int columnCount;

    @Getter
    private final int mineCount;

    @Getter
    private FieldState state = FieldState.PLAYING;

    private final Tile[][] tiles;

    private int openCount = 0;

    private long startTime;

    @Getter
    private GamePlay gamePlay;

    public MineField(int rowCount, int columnCount, int mineCount) {
        if (rowCount * columnCount <= mineCount)
            throw new IllegalArgumentException("Invalid mine count, size of field is smaller than required");

        this.rowCount = rowCount;
        this.columnCount = columnCount;
        this.mineCount = mineCount;
        tiles = new Tile[rowCount][columnCount];

        gamePlay = new GamePlay(rowCount, columnCount);

        generate();
        startTime = System.currentTimeMillis();
    }

    public MineField(GamePlay gamePlay) {
        this.rowCount = gamePlay.getRowCount();
        this.columnCount = gamePlay.getColumnCount();
        this.mineCount = gamePlay.getMineCoordinates().size();
        tiles = new Tile[rowCount][columnCount];

        regenerate(gamePlay.getMineCoordinates());
    }

    public Tile getTile(int row, int column) {
        return tileExists(row, column) ? tiles[row][column] : null;
    }

    private boolean tileExists(int row, int column) {
        return row >= 0 && row < rowCount && column >= 0 && column < columnCount;
    }

    private void generate() {
        generateMines();
        fillWithClues();
    }

    private void regenerate(Set<MineCoordinate> mineCoordinates) {
        regenerateMines(mineCoordinates);
        fillWithClues();
    }

    private void generateMines() {
        var random = new Random();
        var minesPlaced = 0;
        while (minesPlaced < mineCount) {
            var row = random.nextInt(rowCount);
            var column = random.nextInt(columnCount);
            if (tiles[row][column] == null) {
                tiles[row][column] = new Mine();
                minesPlaced++;

                if (gamePlay != null)
                    gamePlay.addMineCoordinate(row, column);
            }
        }
    }

    private void fillWithClues() {
        for (var row = 0; row < rowCount; row++) {
            for (var column = 0; column < columnCount; column++) {
                if (tiles[row][column] == null) {
                    tiles[row][column] = new Clue(countAdjacentMines(row, column));
                }
            }
        }
    }

    private void regenerateMines(Set<MineCoordinate> mineCoordinates) {
        for(var mineCoordinate : mineCoordinates)
            tiles[mineCoordinate.getRow()][mineCoordinate.getColumn()] = new Mine();
    }

    private int countAdjacentMines(int row, int column) {
        var count = 0;
        for (var r = row - 1; r <= row + 1; r++) {
            for (var c = column - 1; c <= column + 1; c++) {
                if (tileExists(r, c) && tiles[r][c] instanceof Mine) {
                    count++;
                }
            }
        }
        return count;

//        //Alternative code without loops
//        var count = 0;
//
//        if (getTile(row - 1, column - 1) instanceof Mine)
//            count++;
//        if (getTile(row - 1, column) instanceof Mine)
//            count++;
//        if (getTile(row - 1, column + 1) instanceof Mine)
//            count++;
//
//        if (getTile(row, column - 1) instanceof Mine)
//            count++;
//        if (getTile(row, column + 1) instanceof Mine)
//            count++;
//
//        if (getTile(row + 1, column - 1) instanceof Mine)
//            count++;
//        if (getTile(row + 1, column) instanceof Mine)
//            count++;
//        if (getTile(row + 1, column + 1) instanceof Mine)
//            count++;
//
//        return count;
    }

    public void openTile(int row, int column) {
        var tile = getTile(row, column);

        if (tile != null && state == FieldState.PLAYING) {
            if (tile.getState() == TileState.CLOSED) {
                tile.setState(TileState.OPEN);
                openCount++;

                if (gamePlay != null)
                    gamePlay.addCommand(CommandType.OPEN, row, column);

                if (tile instanceof Mine) {
                    state = FieldState.FAILED;
                } else {
                    if (tile instanceof Clue && ((Clue) tile).getValue() == 0)
                        openAdjacentTiles(row, column);

                    if (isSolved()) {
                        state = FieldState.SOLVED;
                    }
                }
            }
        }
    }

    private void openAdjacentTiles(int row, int column) {
        for (var r = row - 1; r <= row + 1; r++) {
            for (var c = column - 1; c <= column + 1; c++) {
                openTile(r, c);
            }
        }
    }

    public void markTile(int row, int column) {
        var tile = getTile(row, column);

        if (tile != null && state == FieldState.PLAYING) {
            if (tile.getState() == TileState.CLOSED) {
                tile.setState(TileState.MARKED);
                if (gamePlay != null)
                    gamePlay.addCommand(CommandType.MARK, row, column);
            } else if (tile.getState() == TileState.MARKED) {
                tile.setState(TileState.CLOSED);
                if (gamePlay != null)
                    gamePlay.addCommand(CommandType.MARK, row, column);
            }
        }
    }

    private boolean isSolved() {
        return rowCount * columnCount - mineCount == openCount;
    }

    public int getScore() {
        return rowCount * columnCount - (int) (System.currentTimeMillis() - startTime) / 1000;
    }
}
