import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class RegressionTest {
    private static Set<List<Integer>> bruteForce(int[] nums, int target) {
        int[] a = nums.clone();
        Arrays.sort(a);
        Set<List<Integer>> expected = new HashSet<>();
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                for (int k = j + 1; k < a.length; k++) {
                    for (int last = k + 1; last < a.length; last++) {
                        if ((long) a[i] + a[j] + a[k] + a[last] == target) {
                            expected.add(List.of(a[i], a[j], a[k], a[last]));
                        }
                    }
                }
            }
        }
        return expected;
    }

    private static void check(int[] nums, int target) {
        Set<List<Integer>> expected = bruteForce(nums, target);
        List<List<Integer>> actual = FourSum.fourSum(nums.clone(), target);
        Set<List<Integer>> unique = new HashSet<>();
        for (List<Integer> group : actual) {
            List<Integer> key = group.stream().sorted().toList();
            if (!unique.add(key)) {
                throw new AssertionError("Duplicate quadruplet " + key);
            }
        }
        if (!expected.equals(unique)) {
            throw new AssertionError(Arrays.toString(nums) + ", target " + target
                    + ": expected " + expected + ", got " + actual);
        }
    }

    public static void main(String[] args) {
        check(new int[]{1, 2, 3}, 6);
        check(new int[]{3, 0, -1, 2, -3, 1, 0}, 0);
        check(new int[]{2, 2, 2, 2, 2}, 8);
        check(new int[]{-3, -2, -2, -1, 0, 1}, -6);

        int billion = 1_000_000_000;
        int wrappedSum = (int) (4L * billion);
        check(new int[]{billion, billion, billion, billion}, wrappedSum);
        check(new int[]{billion, -billion, billion, -billion}, 0);

        Random random = new Random(18);
        for (int trial = 0; trial < 100; trial++) {
            int[] nums = random.ints(8, -5, 6).toArray();
            check(nums, random.nextInt(21) - 10);
        }
    }
}
