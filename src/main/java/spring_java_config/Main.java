package spring_java_config;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.*;

@SpringBootApplication
//@ComponentScan()
public class Main {
    public static void main(String[] args) {
        SpringApplication.run(Main.class);
        System.out.println("KONIEC==============================");
    }

//    @Bean
//    public Service service() {
//        return new ServiceImpl("Name1");
//    }
//
//    @Bean
//    public Client client(Service service) {
//        return new Client(service);
//    }
}
