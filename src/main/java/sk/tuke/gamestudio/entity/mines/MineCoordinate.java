package sk.tuke.gamestudio.entity.mines;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@Entity
public class MineCoordinate {
    @Id
    @GeneratedValue
    private long id;

    private int row;

    @Column(name = "col")
    private int column;

    public MineCoordinate(int row, int column) {
        this.row = row;
        this.column = column;
    }
}
