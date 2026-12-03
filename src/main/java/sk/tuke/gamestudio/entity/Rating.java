package sk.tuke.gamestudio.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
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
public class Rating implements Serializable {
    @Id
    @GeneratedValue
    private long id;

    private String player;

    private String game;

    private int value;

    private Date createdAt;

    public Rating(String player, String game, int value, Date playedAt) {
        this.player = player;
        this.game = game;
        this.value = value;
        this.createdAt = playedAt;
    }
}
