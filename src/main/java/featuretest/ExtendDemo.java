package featuretest;


import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

class BASE {
    public int x = 123;

//    public void a() {
//        System.out.println("super a");
//        this.b();
//    }

    public void b() {
        System.out.println(this.x);
        System.out.println("super b");
    }
}

class Sub extends BASE {
//    public int x = 234;

    public void b() {
        System.out.println(x);
        System.out.println("fuck you");
    }
}

public class ExtendDemo {


    public static void main(String[] args) throws ParseException {

        // method 遵循原型链 先从this -> super
        // field 在函数中遵循原型链，先从this找起->super

        // this 永远是this
        Sub app = new Sub();
        app.b();
        // field 不遵循原型链 ， 主要是你的声明有相关{也可以理解成为另外一个原型链，this直接被覆盖成声明的this???}
        System.out.println(app.x);


        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String str3 = "1900-01-01 08:05:42";
        String str4 = "1900-01-01 08:05:43";
        Date st3 = sdf.parse(str3);
        Date st4 = sdf.parse(str4);

        long ld3 = st3.getTime() / 1000;
        long ld4 = st4.getTime() / 1000;
        System.out.println(ld4 - ld3);
    }
}