package sk.tuke.gamestudio.service;

import org.springframework.beans.factory.annotation.Autowired;
import sk.tuke.gamestudio.entity.Score;

import javax.sql.DataSource;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class ScoreServiceJdbc implements ScoreService {
    @Autowired
    private DataSource dataSource;

    @Override
    public void addScore(Score score) {
        try (var connection = dataSource.getConnection();
             var statement = connection.prepareStatement("INSERT INTO score (id, player, game, value, played_at) VALUES (?, ?, ?, ?, ?)")) {
            statement.setLong(1, score.hashCode());
            statement.setString(2, score.getPlayer());
            statement.setString(3, score.getGame());
            statement.setInt(4, score.getValue());
            statement.setTimestamp(5, new Timestamp(score.getPlayedAt().getTime()));
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new GameStudioException("Error saving score", e);
        }
    }

    @Override
    public List<Score> getTopScores(String game) {
        var scores = new ArrayList<Score>();

        try (var connection = dataSource.getConnection();
             var statement = connection.prepareStatement("SELECT id, player, game, value, played_at FROM score WHERE game = ? ORDER BY value DESC LIMIT 10")) {
            statement.setString(1, game);
            try (var rs = statement.executeQuery()) {
                while (rs.next()) {
                    var score = new Score(
                            rs.getLong(1),
                            rs.getString(2),
                            rs.getString(3),
                            rs.getInt(4),
                            rs.getTimestamp(5)
                    );
                    scores.add(score);
                }
            }
            return scores;
        } catch (SQLException e) {
            throw new GameStudioException("Error saving score", e);
        }
    }

    @Override
    public void reset() {
        try (var connection = dataSource.getConnection();
             var statement = connection.createStatement()) {
            statement.executeUpdate("DELETE FROM score");
        } catch (SQLException e) {
            throw new GameStudioException("Error deleting score", e);
        }
    }
}
