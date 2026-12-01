package spring_java_config;

public class ServiceImpl implements Service {
    private final String name;

    public ServiceImpl(String name) {
        this.name = name;
        System.out.println("Created ServiceImpl " + this);
    }

    @Override
    public void doIt() {}
}
