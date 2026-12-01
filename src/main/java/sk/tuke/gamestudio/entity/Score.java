package sk.tuke.gamestudio.entity;

import lombok.*;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Score implements Serializable {
    private String player;

    private String game;

    private int value;

    private Date playedAt;
}
