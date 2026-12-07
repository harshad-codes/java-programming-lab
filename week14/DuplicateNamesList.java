import java.util.*;

public class DuplicateNamesList {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of(
                "Asha", "Ravi", "Meena", "Asha", "Karthik",
                "Ravi", "Divya", "Asha", "Meena", "Bala"));

        System.out.println("Before : " + names);

        List<String> repeated = new ArrayList<>();
        for (String n : names) {
            int c = Collections.frequency(names, n);
            if (c > 1 && !repeated.contains(n))
                repeated.add(n);
        }

        System.out.println("Repeats: " + repeated);
                List<String> seen = new ArrayList<>();
        Iterator<String> it = names.iterator();

        while (it.hasNext()) {
            String n = it.next();
            if (seen.contains(n))
                it.remove();
            else
                seen.add(n);
        }

        System.out.println("After : " + names);
    }
}