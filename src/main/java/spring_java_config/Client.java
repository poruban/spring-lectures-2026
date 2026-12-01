package spring_java_config;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

//@Component
public class Client /*implements CommandLineRunner*/ {
    private Service service;

    public Client(Service service) {
        this.service = service;
        System.out.println("Created Client " + service);
    }

    public void setService(Service service) {
        this.service = service;
        System.out.println("Set method called on Client " + service);
    }

    @PostConstruct
    void doIt() {
        System.out.println("Method doIt called on Client " + service);
        service.doIt();
    }
}
