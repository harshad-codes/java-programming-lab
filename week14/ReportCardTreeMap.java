import java.util.*;
import java.util.Map;
import java.util.TreeMap;

public class ReportCardTreeMap {
    public static void main(String[] args) {
        TreeMap<String, Integer> marks = new TreeMap<>();

        marks.put("Ravi", 78);
        marks.put("Meena", 91);
        marks.put("Asha", 85);
        marks.put("Karthik", 35);
        marks.put("Divya", 66);
        marks.put("Bala", 38);

        marks.put("Karthik", 42);
        System.out.println("REPORT CARD (A-Z)");

        String topper = marks.firstKey();

        for (Map.Entry<String, Integer> e : marks.entrySet()) {
            System.out.println(" " + e.getKey() + " : " + e.getValue());

            if (e.getValue() > marks.get(topper))
                topper = e.getKey();
        }

        System.out.println("Topper      : " + topper);
        System.out.println("First name  : " + marks.firstKey());
        System.out.println("Last name   : " + marks.lastKey());
        System.out.println("Before 'M'  : " + marks.headMap("M").keySet());
    }
}




