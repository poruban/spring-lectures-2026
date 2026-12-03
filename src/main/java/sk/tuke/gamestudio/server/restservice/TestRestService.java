package sk.tuke.gamestudio.server.restservice;

import org.springframework.web.bind.annotation.*;
import sk.tuke.gamestudio.entity.Score;

import java.util.Date;

@RestController
public class TestRestService {

    //http://localhost:8080/test
    @GetMapping("/test")
    public String test1() {
        return "test1 " + new Date();
    }

    @PostMapping("/test")
    public String test2() {
        return "test2 " + new Date();
    }

    //http://localhost:8080/test3?param1=AHOJ&param2=SVET
    @GetMapping("/test3")
    public String test3(@RequestParam String param1, @RequestParam(required = false) String param2) {
        return String.format("test3 %s %s %s", param1, param2, new Date());
    }

    //http://localhost:8080/test4/MINES/JARO
    @GetMapping("/test4/{game}/{player}")
    public String test4(@PathVariable String game, @PathVariable String player) {
        return String.format("test4 %s %s %s", game, player, new Date());
    }

    //http://localhost:8080/test5/MINES/JARO
    @GetMapping("/test5/{game}/{player}")
    public Score test5(@PathVariable String game, @PathVariable String player) {
        return new Score(player, game, 100, new Date());
    }
}
