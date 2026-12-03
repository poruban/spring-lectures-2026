package sk.tuke.gamestudio.entity;

import lombok.*;
import org.springframework.data.relational.core.mapping.Table;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Table
// CREATE TABLE game (name character varying(255) PRIMARY KEY, genre character varying(255) NOT NULL, description text NOT NULL);
// INSERT INTO game VALUES ('mines', 'table', 'Description Mines...');
// INSERT INTO game VALUES ('stones', 'table', 'Description Stones...');
public class Game {
    private String name;

    private String genre;

    private String description;
}
