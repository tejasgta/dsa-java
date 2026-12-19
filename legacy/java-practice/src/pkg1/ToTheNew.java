package pkg1;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ToTheNew {
    public static void main(String[] args) {
        System.out.println("Hello To The New");
        List<Student> students = Arrays.asList(
                new Student(101L, "Vijay", 25),
                new Student(104L, "Mukesh", 45),
                new Student(102L, "Vijay", 15),
                new Student(101L, "Rakesh", 15)
        );
        Map<Integer, List<Student>> collect = students.stream().filter(s -> s.getAge() > 10)
                .collect(Collectors.groupingBy(Student::getAge));
        System.out.println(collect);

        Map<Student, Integer> studentMap = new HashMap<>();
        Student s1 = new Student(101L, "Vijay", 25);
        System.out.println(s1.hashCode());
        Student s2 = new Student(101L, "Vijay", 25);
        System.out.println(s2.hashCode());
        studentMap.put(new Student(101L, "Vijay", 25), 1);
        studentMap.put(new Student(101L, "Vijay", 25), 2);
        studentMap.put(new Student(103L, "Raju", 25), 3);
        studentMap.put(new Student(105L, "kaju", 25), 4);
        System.out.println(studentMap.size());
    }
}
