import java.util.Arrays;
import java.util.Random;

class RegressionTest {
    public static void main(String[] args) {
        Solution solution = new Solution();
        assert solution.longestSubarray(new int[]{1, 1, 0, 1}) == 3;
        assert solution.longestSubarray(new int[]{0, 1, 1, 1, 0, 1, 1, 0, 1}) == 5;
        assert solution.longestSubarray(new int[]{1, 1, 1}) == 2;
        assert solution.longestSubarray(new int[]{0, 0, 0}) == 0;
        assert solution.longestSubarray(new int[]{1}) == 0;
        assert solution.longestSubarray(new int[]{0, 1, 0, 1, 1}) == 3;

        Random random = new Random(1493);
        for (int trial = 0; trial < 1500; trial++) {
            int[] values = new int[1 + random.nextInt(10)];
            for (int i = 0; i < values.length; i++) values[i] = random.nextInt(2);
            int[] original = values.clone();
            assert solution.longestSubarray(values) == brute(values);
            assert Arrays.equals(values, original);
        }
    }

    private static int brute(int[] nums) {
        int best = 0;
        for (int removed = 0; removed < nums.length; removed++) {
            int run = 0;
            for (int i = 0; i < nums.length; i++) {
                if (i == removed) continue;
                if (nums[i] == 1) {
                    run++;
                    best = Math.max(best, run);
                } else {
                    run = 0;
                }
            }
        }
        return best;
    }
}
