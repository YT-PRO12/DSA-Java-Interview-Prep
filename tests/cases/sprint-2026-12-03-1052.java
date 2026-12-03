import java.util.Arrays;
import java.util.Random;

class RegressionTest {
    public static void main(String[] args) {
        Solution solution = new Solution();
        assert solution.maxSatisfied(
            new int[]{1,0,1,2,1,1,7,5},
            new int[]{0,1,0,1,0,1,0,1}, 3
        ) == 16;
        assert solution.maxSatisfied(new int[]{1}, new int[]{0}, 1) == 1;
        assert solution.maxSatisfied(new int[]{1}, new int[]{1}, 1) == 1;
        assert solution.maxSatisfied(
            new int[]{2,6,6,9}, new int[]{0,0,1,1}, 1
        ) == 17;
        assert solution.maxSatisfied(
            new int[]{3,4,5}, new int[]{0,0,0}, 2
        ) == 12;

        Random random = new Random(1052);
        for (int trial = 0; trial < 1200; trial++) {
            int n = 1 + random.nextInt(10);
            int[] customers = new int[n];
            int[] grumpy = new int[n];
            for (int i = 0; i < n; i++) {
                customers[i] = random.nextInt(20);
                grumpy[i] = random.nextInt(2);
            }
            int minutes = 1 + random.nextInt(n);
            int[] customersBefore = customers.clone();
            int[] grumpyBefore = grumpy.clone();
            assert solution.maxSatisfied(customers, grumpy, minutes)
                == brute(customers, grumpy, minutes);
            assert Arrays.equals(customers, customersBefore);
            assert Arrays.equals(grumpy, grumpyBefore);
        }
    }

    private static int brute(int[] customers, int[] grumpy, int minutes) {
        int base = 0;
        for (int i = 0; i < customers.length; i++) {
            if (grumpy[i] == 0) base += customers[i];
        }
        int best = 0;
        for (int start = 0; start + minutes <= customers.length; start++) {
            int gain = 0;
            for (int i = start; i < start + minutes; i++) {
                if (grumpy[i] == 1) gain += customers[i];
            }
            best = Math.max(best, gain);
        }
        return base + best;
    }
}
