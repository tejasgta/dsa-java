package pkg1;

public interface Interface_1 {

    int value = 1;

    default String m1() {
        return "I am from Interface " + value;
    }
}
