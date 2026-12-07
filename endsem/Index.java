import java.util.*;
public class Index {
    public static int[][] findPairs(int[] arr, int target) {
        Map<Integer, List<Integer>> seen = new HashMap<>();
        List<int[]> result = new ArrayList<>();

        for (int j = 0; j < arr.length; j++) {
            int complement = target - arr[j];
            if (seen.containsKey(complement)) {
                for (int i : seen.get(complement)) {
                    result.add(new int[]{i, j});   // i < j guaranteed
                }
            }
            seen.computeIfAbsent(arr[j], k -> new ArrayList<>()).add(j);
        }
        return result.toArray(new int[0][]);       // empty 2D array if no pairs
    }

    public static void main(String[] args) {
        int[] arr = {1, 5, 3, 3, 7, 2};
        for (int[] p : findPairs(arr, 6)) {
            System.out.println(Arrays.toString(p));
        }
    }
}