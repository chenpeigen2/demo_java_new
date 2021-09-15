package featuretest;


class BASE {
    public int x = 123;

    public void a() {
        System.out.println("super a");
        this.b();
    }

    public void b() {
        System.out.println("super b");
    }
}

class Sub extends BASE {
    public int x = 234;

    public void b() {
        System.out.println("fuck you");
    }
}

public class ExtendDemo {


    public static void main(String[] args) {

        // method 遵循原型链
        // field 不遵循原型链
        Sub app = new Sub();
        app.a();
        System.out.println(app.x);
    }
}
