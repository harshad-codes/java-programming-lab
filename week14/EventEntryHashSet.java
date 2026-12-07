import java.util.*;

public class EventEntryHashSet {
    public static void main(String[] args) {
        String[] scans = {"S101", "S102", "S103", "S101",
                          "S104", "S102", "S101"};
        Set<String> visitors = new HashSet<>();
        for (String id : scans)
            if (!visitors.add(id))       // false if already there
                System.out.println("Repeat scan: " + id);
        System.out.println("Unique: " + visitors.size() + " " + visitors);

        Set<String> javaClub = Set.of("Asha", "Ravi", "Meena", "Divya");
        Set<String> pyClub = Set.of("Ravi", "Karthik", "Divya");
        Set<String> both = new HashSet<>(javaClub);
        both.retainAll(pyClub);                  // in both clubs
        Set<String> any = new HashSet<>(javaClub);
        any.addAll(pyClub);                      // in any club
        System.out.println("Both clubs : " + both);
        System.out.println("Any club   : " + any);
    }
} 
