package sk.tuke.gamestudio.dto;

import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class GameStats {
    private String game;

    private String genre;

    private int countPlayed;

    private int totalScore;
}
