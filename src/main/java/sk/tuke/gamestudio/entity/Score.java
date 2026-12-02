package sk.tuke.gamestudio.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
//create table score (id bigint not null, game varchar(255), played_at timestamp(6), player varchar(255), value integer not null, primary key (id))
public class Score implements Serializable {
    @Id
    @GeneratedValue
    private long id;

    private String player;

    private String game;

    private int value;

    private Date playedAt;

    public Score(String player, String game, int value, Date playedAt) {
        this.player = player;
        this.game = game;
        this.value = value;
        this.playedAt = playedAt;
    }
}
