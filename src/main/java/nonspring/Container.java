package nonspring;

public class Container {
    Container() {
        R r = new R();
        C c = new C(r);
        B b = new B(c);
        A a = new A(b,r);

        a.b = b;
        a.r = r;
        b.c = c;
        c.r = r;

        Service service = new ServiceImpl();
        Client client = new Client(service);
//        client.setService(service);
//        client.doIt();
    }

    public static void main(String[] args) {
        Container container = new Container();
    }
}
