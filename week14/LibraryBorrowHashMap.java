import java.util.*;

public class LibraryBorrowHashMap {
    public static void main(String[] args) {
        String[] log = {"Java Basics", "DBMS", "Java Basics", "Spring Boot",
                        "Java Basics", "Spring Boot", "Networks"};

        Map<String, Integer> count = new HashMap<>();

        for (String book : log)
            count.put(book, count.getOrDefault(book, 0) + 1);

        System.out.println("Borrow count: " + count);
        
        String top = null;

        for (Map.Entry<String, Integer> e : count.entrySet()) {
            if (e.getValue() > 1)
                System.out.println("Popular: " + e);

            if (top == null || e.getValue() > count.get(top))
                top = e.getKey();
        }

        System.out.println("Most borrowed: " + top);
        System.out.println("DBMS borrowed? " + count.containsKey("DBMS"));
    }
}




