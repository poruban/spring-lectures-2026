package sk.tuke.gamestudio.server.restservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

@RestController
public class TestRestService {

    //http://localhost:8080/test
    @GetMapping("/test")
    public String test1() {
        return "testeese " + new Date();
    }

    @PostMapping("/test")
    public String test2() {
        return "test2 " + new Date();
    }
}

