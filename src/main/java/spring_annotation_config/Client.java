package spring_annotation_config;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;

@Component
@org.springframework.stereotype.Service
@Controller
//@RestController
@Repository
public class Client /*implements CommandLineRunner*/ {
//    @Autowired
    private Service service;

    public Client(Service service) {
        this.service = service;
        System.out.println("Created Client " + service);
    }

//    @Autowired
    public void setService(Service service) {
        this.service = service;
        System.out.println("Set method called on Client " + service);
    }

    @PostConstruct
    void doIt() {
        System.out.println("Running doIt on Client " + service);
        service.doIt();
    }

//    @Override
//    public void run(String... args) throws Exception {
//        doIt();
//    }

    @PostConstruct
    public void postConstruct() {
        System.out.println("postConstruct");
    }

    @PreDestroy
    public void preDestroy() {
        System.out.println("preDestroy");
    }
}
