package pkg1;

class C {
    public int add(int a, int b) {
        return a + b;
    }
}

public class MockingTest {
    public static void main(String[] args) {
        System.out.println("Hello World");
    }

    public int testC() {
        C c = new C();
        return c.add(2, 3);
    }

}
