package nonspring;

import lombok.AllArgsConstructor;
import lombok.Setter;

@Setter
@AllArgsConstructor
public class Client {
    Service service;

    void doIt() {
        System.out.println("Welcome to Client");
        service.doIt();
    }
}
