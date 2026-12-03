package sk.tuke.gamestudio.dto;

import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class ScoreGenre {
    private String player;

    private String game;

    private int score;

    private String genre;
}
