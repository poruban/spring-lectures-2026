package sk.tuke.gamestudio.entity.mines;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Getter
@NoArgsConstructor
@ToString
@Entity
public class GamePlay {
    @Id
    @GeneratedValue
    private long id;

    private int rowCount;

    private int columnCount;

    @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinColumn(name = "game_play_id")
    private Set<MineCoordinate> mineCoordinates;

    @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinColumn(name = "game_play_id")
    @OrderColumn
    private List<Command> commands;

    public GamePlay(int rowCount, int columnCount) {
        this.rowCount = rowCount;
        this.columnCount = columnCount;
    }

    public void addMineCoordinate(int row, int column) {
        if (mineCoordinates == null)
            mineCoordinates = new HashSet<>();

        mineCoordinates.add(new MineCoordinate(row, column));
    }

    public void addCommand(CommandType type, int row, int column) {
        if (commands == null)
            commands = new ArrayList<>();

        commands.add(new Command(type, row, column));
    }
}
