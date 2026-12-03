package sk.tuke.gamestudio;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.annotation.*;
import org.springframework.web.client.RestTemplate;
import sk.tuke.gamestudio.game.mines.consoleui.ConsoleUI;
import sk.tuke.gamestudio.game.mines.consoleui.ReplayConsoleUI;
import sk.tuke.gamestudio.game.mines.core.MineField;
import sk.tuke.gamestudio.service.*;

@SpringBootApplication
@ComponentScan(excludeFilters = @ComponentScan.Filter(type = FilterType.REGEX, pattern = "sk[.]tuke[.]gamestudio[.]server[.].*"))
public class SpringClient {
    public static void main(String[] args) {
        new SpringApplicationBuilder(SpringClient.class).web(WebApplicationType.NONE).run(args);
        //SpringApplication.run(SpringClient.class);
    }

    @Bean
    @Profile("prod")
    public CommandLineRunner commandLineRunner(ConsoleUI ui) {
        return (args) -> ui.play();
    }

//    public CommandLineRunner commandLineRunner(ConsoleUI ui) {
//        return (args) -> {

    /// /            System.out.println(gameService().findByGenre("table"));
    /// /            System.out.println(gameService().selectScoreGenre());
    /// /            System.out.println(gameService().selectGameStats());
    /// /            System.out.println(gameService().selectGameStats("table"));
//        };
//    }
    @Bean
    public MineField mineField() {
        return new MineField(8, 9, 1);
    }

    @Bean // Comment this annotation if you would like to see replay
    @Primary
    public ConsoleUI consoleUI(MineField mineField) {
        return new ConsoleUI(mineField);
    }

    //    @Bean
    public ReplayConsoleUI replayConsoleUI(GamePlayService gamePlayService) {
        return new ReplayConsoleUI(gamePlayService.findLast());
    }

    @Bean
//    public ScoreService scoreService() {
//        return new ScoreServiceJdbc();
//    }
//    public ScoreService scoreService() {return new ScoreServiceJpaRepository();}
//    public ScoreService scoreService() {return new ScoreServiceJpa();}
//    public ScoreService scoreService() {return new ScoreServiceFile();}
    public ScoreService scoreService() {
        return new ScoreServiceRestClient();
    }

    @Bean
    public GamePlayService gamePlayService() {
        return new GamePlayServiceJpa();
    }

    @Bean
    public GameService gameService() {
        return new GameServiceJdbcRepository();
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    @Bean
    public RatingService ratingService() {
        return new RatingServiceJpa();
    }
}
