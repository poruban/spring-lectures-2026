package sk.tuke.gamestudio.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import sk.tuke.gamestudio.service.RatingService;
import sk.tuke.gamestudio.service.RatingServiceJpa;
import sk.tuke.gamestudio.service.ScoreService;
import sk.tuke.gamestudio.service.ScoreServiceJpa;

@SpringBootApplication
@EntityScan(basePackages = "sk.tuke.gamestudio.entity")
//swagger: http://localhost:8080/swagger-ui.html
//open api: http://localhost:8080/v3/api-docs
//open api: http://localhost:8080/v3/api-docs.yaml
public class SpringServer {
    public static void main(String[] args) {
        SpringApplication.run(SpringServer.class);
    }

    @Bean
    public ScoreService scoreService() {
        return new ScoreServiceJpa();
    }

    @Bean
    public RatingService ratingService() {
        return new RatingServiceJpa();
    }
}
