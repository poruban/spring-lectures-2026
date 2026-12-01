package spring_annotation_config;

import org.springframework.stereotype.Component;

@Component
//@org.springframework.stereotype.Service
public class ServiceImpl implements Service {
    public ServiceImpl() {
        System.out.println("Created ServiceImpl " + this);
    }

    @Override
    public void doIt() {}
}
