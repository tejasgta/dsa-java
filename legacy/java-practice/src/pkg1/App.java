package pkg1;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

class StudentIdThenNameComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        if (s1.getId().equals(s2.getId())) {
            return s1.getName().compareTo(s2.getName());
        } else if (s1.getId() > s2.getId()) {
            return 1;
        } else {
            return -1;
        }
    }
}

class MapSortByValueAsc implements Comparator<Map.Entry<String, Integer>> {

    @Override
    public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
        return o1.getValue().compareTo(o2.getValue());
    }
}

class MapSortByValueDsc implements Comparator<Map.Entry<String, Integer>> {

    @Override
    public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
        return o2.getValue().compareTo(o1.getValue());
    }
}


public class App {

    /*
    Demo of Functional Interface
     */
    static void functionalInterfaceDemo() {

        Calculator addition = (a, b) -> a + b;
        Calculator subtraction = (a, b) -> a - b;
        Calculator multiplication = (a, b) -> a * b;
        Calculator division = (a, b) -> a / b;

        System.out.println(addition.calculate(2, 3));
        System.out.println(subtraction.calculate(2, 3));
        System.out.println(multiplication.calculate(2, 3));
        System.out.println(division.calculate(2, 3));
    }

    static void TreeMapWithCustomComparator(List<Student> students) {
        Map<Student, Integer> map = new TreeMap<>(new StudentIdThenNameComparator());
        for (Student s : students) {
            map.put(s, s.getAge() * (new Random().nextInt()) % 100);
        }
        for (Map.Entry<Student, Integer> entry : map.entrySet()) {
            System.out.printf("Key: %s;\tValue: %s\n", entry.getKey(), entry.getValue());
        }
    }

    static void TreeSetWithIdComparator(List<Student> students) {
        Set<Student> set = new TreeSet<>(Comparator.comparing(Student::getId));
        set.addAll(students);
        System.out.println("Students from set:-");
        for (Student s : set) {
            System.out.println(s);
        }
    }

    static void sortMapByValue(Map<String, Integer> map) {

        System.out.printf("Map before sorting:- \n%s\n", map);

        List<Map.Entry<String, Integer>> list = new LinkedList<>(map.entrySet());

        System.out.printf("List of map:- \n%s\n", list);

        Map<String, Integer> sortedMapAsc = new LinkedHashMap<>();
        list.sort(new MapSortByValueAsc());

        for (Map.Entry<String, Integer> entry : list) {
            sortedMapAsc.put(entry.getKey(), entry.getValue());
        }

        System.out.printf("Map after sorting in ascending order:- \n%s\n", sortedMapAsc);

        Map<String, Integer> sortedMapDsc = new LinkedHashMap<>();
        list.sort(new MapSortByValueDsc());

        for (Map.Entry<String, Integer> entry : list) {
            sortedMapDsc.put(entry.getKey(), entry.getValue());
        }

        System.out.printf("Map after sorting in descending order:- \n%s\n", sortedMapDsc);
    }

    static void sortMapByKey(Map<String, Integer> map) {
        TreeMap<String, Integer> sortedMapAsc = new TreeMap<>(map);
        TreeMap<String, Integer> sortedMapDsc = new TreeMap<>(Collections.reverseOrder());
        sortedMapDsc.putAll(sortedMapAsc);
        System.out.println("Map in Ascending Order by key:-");
        System.out.println(sortedMapAsc);
        System.out.println("Map in Descending Order by key:-");
        System.out.println(sortedMapDsc);
    }

    //   find frequency of characters using stream
    static void findFreq(String str) {

        Map<String, Long> charCount = Arrays.stream(str.split("")).
                collect(
                        Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(charCount);
    }

    static int[] filterAndSortArray(int[] arr, int k) {
        return Arrays.stream(arr)
                .boxed().toList().stream()
                .filter(i -> i > k).sorted()
                .mapToInt(Integer::intValue).toArray();
    }

    //  Convert string array to int array
    static int[] arrToInt(String[] arr) {
        return Arrays.stream(arr)
                .mapToInt(Integer::parseInt)
                .toArray();
    }

    static void printArray(int[] list) {
        for (int i : list) {
            System.out.println(i);
        }
    }

    //   Get all email addresses - Map vs FlatMap
    static void mapVsFlatMap(List<User> users) {
        List<List<String>> emailList = users.stream().map(User::getEmail).collect(Collectors.toList());
        System.out.println(emailList);

        List<String> emails = users.stream().flatMap(user -> user.getEmail().stream()).collect(Collectors.toList());
        System.out.println(emails);
    }

    //  Get list of all phone numbers
    private static List<String> getPhoneNumbers(List<User> users) {
        return users.stream().map(User::getPhone).toList();
    }

    static Map.Entry<Integer, List<String>> findNthHighestItemByValue(Map<String, Integer> map, int n) {
//        Below code will fail for multiple keys having same values
//        Map.Entry<String, Integer> item = map.entrySet().stream()
//                .sorted(Collections.reverseOrder(Map.Entry.comparingByValue()))
//                .toList()
//                .get(n - 1);

//      To handle above case
        Map.Entry<Integer, List<String>> item = map.entrySet().stream()
                .collect(Collectors.groupingBy(Map.Entry::getValue,
                                Collectors.mapping(
                                        Map.Entry::getKey,
                                        Collectors.toList())
                        )
                )
                .entrySet()
                .stream()
                .sorted(Collections.reverseOrder(Map.Entry.comparingByKey()))
                .toList()
                .get(n - 1);

        return item;
    }

    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student(101L, "Vijay", 25),
                new Student(104L, "Mukesh", 45),
                new Student(102L, "Vijay", 15),
                new Student(101L, "Rakesh", 15)
        );

        Map<String, Integer> map = new HashMap<>();
        map.put("Apple", 65000);
        map.put("HP", 20000);
        map.put("Dell", 32000);
        map.put("Asus", 21478);
        map.put("Samsung", 36546);
        map.put("Lenovo", 19990);

        LinkedHashMap<String, Integer> sortedMap = map.entrySet().stream().sorted(Map.Entry.comparingByKey())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (oldValue, newValue) -> oldValue, LinkedHashMap::new)
                );

        System.out.println(sortedMap);

        Map<String, Integer> map2 = new HashMap<>();
        map2.put("anil", 1000);
        map2.put("ankit", 1200);
        map2.put("bhavna", 1200);
        map2.put("james", 1200);
        map2.put("micael", 1000);
        map2.put("tom", 1300);
        map2.put("daniel", 1300);


        System.out.println("Before Sorting:-");
        System.out.println(map2);

        System.out.println("After Sorting:-");
//        pkg1.App.sortMapByKey(map);
        App.sortMapByValue(map2);

        System.out.println(App.findNthHighestItemByValue(map2, 2));

//        pkg1.App.TreeSetWithIdComparator(students);

//        Collections.sort(students,new StudentNameComparator());
//        System.out.println(students);

//        Sort an integer array
//        int arr[] ={23,56,43,7,1,0,100,65};
//        arr = filterAndSortArray(arr,30);
//        printArray(arr);

//      Convert a string array to integer array
//        String stra[]={"12","98","34","56"};
//        int res[]=arrToInt(stra);
//

//        List<pkg1.User> users = Stream.of(
//                        new pkg1.User("Tejas","9868589575",Arrays.asList("tejasgta98@gmail.com")),
//                        new pkg1.User("Ojas","9625083068",Arrays.asList("ojasgta@gmail.com")))
//                .collect(Collectors.toList());
//
//        mapVsFlatMap(users);
//        System.out.println(getPhoneNumbers(users));

//        Functional Interface Demo
//        pkg1.Payment p = (a, b) -> String.format("Transfer from %s to %s", a, b);
//        System.out.println(p.transfer("Tejas", "Ojas"));
//
//        Function f = (t) -> "custom " + t;
//        System.out.println(f.apply("Object"));


    }
}
