package spring_java_config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

//@Configuration
public class ConfigOther {
    @Bean
//    @Scope("prototype")
    public Service service() {
        System.out.println("Service");
        return new ServiceImpl("");
    }

    @Bean
    public Client client1() {
        System.out.println("Client1");
        return new Client(service());
    }

    @Bean
    public Client client2() {
        System.out.println("Client2");
        return new Client(service());
    }
}
