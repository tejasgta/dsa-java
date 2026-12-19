package pkg1;

public class Application_1 extends demo implements Interface_1, Interface_2 {

    @Override
    public String m1() {
        return Interface_2.super.m1();
    }

    void func2() {
    }

    static int check() {
        try {
            return 3 / 0;
        } catch (ArithmeticException e) {
            e.printStackTrace();
        } finally {
            return 3;
        }
//        return 4;
    }

    public static void main(String[] args) {
        Application_1 ob = new Application_1();
        System.out.println(ob.m1());
//        Interface instance variable is final and cannot be modified
//        pkg1.Interface_1.value = 3;

//        Whereas Abstract class variable can be modified
        System.out.println(demo.value = 11111);
        System.out.println(ob.abc);
        System.out.println(ob.abc = 13 - 1);

        System.out.println(check());

    }
}

abstract class demo {

    int abc;
    static int value;

    static {
        value = 202;
        System.out.println("Static block executed");
    }

    demo() {
        System.out.println("Demo Constructor Executed");
        this.abc = 1;
    }

    void func1() {
        System.out.println("Func1");
    }

    abstract void func2();


}

class Base {
    private static void display() {
        System.out.println("Static or class method from pkg1.Base");
    }

    public void print() {
        System.out.println("Non-static or instance method from pkg1.Base");
    }
}

class Derived extends Base {
    private static void display() {
        System.out.println("Static or class method from pkg1.Derived");
    }

    public void print() {
        System.out.println("Non-static or instance method from pkg1.Derived");
    }
}
