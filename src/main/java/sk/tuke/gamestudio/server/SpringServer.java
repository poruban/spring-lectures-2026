package sk.tuke.gamestudio.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
//swagger: http://localhost:8080/swagger-ui.html
//open api: http://localhost:8080/v3/api-docs
//open api: http://localhost:8080/v3/api-docs.yaml
public class SpringServer {
    public static void main(String[] args) {
        SpringApplication.run(SpringServer.class);
    }
}
