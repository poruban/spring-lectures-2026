package sk.tuke.gamestudio.entity.mines;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import sk.tuke.gamestudio.game.mines.core.MineField;

@Getter
@NoArgsConstructor
@Entity
public class Command {
    @Id
    @GeneratedValue
    private long id;

    @Enumerated(EnumType.STRING)
    private CommandType type;

    private int row;

    @Column(name = "col")
    private int column;

    public Command(CommandType type, int row, int column) {
        this.type = type;
        this.row = row;
        this.column = column;
    }

    public void execute(MineField field) {
        if (type == CommandType.OPEN)
            field.openTile(row, column);
        else
            field.markTile(row, column);
    }
}
