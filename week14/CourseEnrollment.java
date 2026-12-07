import java.util.*;

public class CourseEnrollment {
    static Map<String, List<String>> courses = new HashMap<>();
    static TreeSet<String> allStudents = new TreeSet<>();

    static void enroll(String course, String student) {
        List<String> list =
                courses.computeIfAbsent(course, c -> new ArrayList<>());
        if (list.contains(student)) {
            System.out.println(student + " already in " + course);
            return;
        }
        list.add(student);
        allStudents.add(student);       // TreeSet ignores repeats
    }

    static void drop(String course, String student) {
        List<String> list = courses.get(course);
        if (list == null || !list.remove(student)) {
            System.out.println(student + " is not in " + course);
            return;
        }
        if (coursesOf(student).isEmpty()) allStudents.remove(student);
    }

    static List<String> studentsIn(String course) {
        return courses.getOrDefault(course, List.of());
    }

    static List<String> coursesOf(String student) {
        List<String> result = new ArrayList<>();
        for (Map.Entry<String, List<String>> e : courses.entrySet())
            if (e.getValue().contains(student)) result.add(e.getKey());
        Collections.sort(result);
        return result;
    }

    public static void main(String[] args) {
        enroll("JAVA101", "Ravi");    enroll("JAVA101", "Asha");
        enroll("JAVA101", "Meena");   enroll("DBMS201", "Asha");
        enroll("WEB301", "Asha");     enroll("WEB301", "Divya");
        enroll("JAVA101", "Asha");                  // duplicate
        System.out.println("All students : " + allStudents);
        drop("JAVA101", "Meena");                   // her only course
        drop("WEB301", "Bala");                     // not enrolled
        System.out.println("JAVA101       : " + studentsIn("JAVA101"));
        System.out.println("Asha's courses: " + coursesOf("Asha"));
        System.out.println("All students : " + allStudents);
    }
}