package pkg1;

public interface Interface_2 {

    int value = 2;

    default String m1() {
        return "I am from Interface " + value;
    }
}
