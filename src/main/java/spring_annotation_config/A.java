package spring_annotation_config;

import org.springframework.beans.factory.annotation.Autowired;

//@Component
public class A {
    private B b;

    @Autowired
    public void setB(B b) {
        this.b = b;
    }
}
