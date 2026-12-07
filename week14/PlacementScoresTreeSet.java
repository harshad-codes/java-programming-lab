import java.util.*;

public class PlacementScoresTreeSet {
    public static void main(String[] args) {
        List<Integer> scores =
                List.of(72, 85, 91, 68, 85, 77, 91, 60, 74, 88, 95);
        TreeSet<Integer> distinct = new TreeSet<>(scores);
        System.out.println("All scores : " + scores);
        System.out.println("Distinct    : " + distinct);
        System.out.println("Lowest      : " + distinct.first());
        System.out.println("Highest     : " + distinct.last());
        System.out.println("High to low : " + distinct.descendingSet());
        System.out.println(">= 75       : " + distinct.tailSet(75, true));
        System.out.println("Below 75    : " + distinct.headSet(75));
        System.out.println("Lowest pass : " + distinct.ceiling(75));
    }
}