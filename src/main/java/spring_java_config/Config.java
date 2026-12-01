package spring_java_config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;

@Configuration
public class Config {
    @Bean
    @Scope("prototype")
    @Primary
    public Service service1() {
        return new ServiceImpl("Name1");
    }

    @Bean
    public Service service2() {
        return new ServiceImpl("Name2");
    }

    @Bean
    public Client client1(Service service) {
        return new Client(service);
    }

    @Bean
    public Client client2(Service service) {
        return new Client(service);
    }
}
