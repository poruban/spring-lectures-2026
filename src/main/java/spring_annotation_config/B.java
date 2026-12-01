package spring_annotation_config;

import org.springframework.beans.factory.annotation.Autowired;

//@Component
public class B {
    private A a;

    @Autowired
    public void setA(A a) {
        this.a = a;
    }
}
