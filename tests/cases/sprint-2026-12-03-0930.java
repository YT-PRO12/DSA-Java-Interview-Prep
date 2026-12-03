import java.util.Arrays;
import java.util.Random;

class RegressionTest {
    public static void main(String[] args) {
        Solution solution = new Solution();
        assert solution.numSubarraysWithSum(new int[]{1,0,1,0,1}, 2) == 4;
        assert solution.numSubarraysWithSum(new int[]{0,0,0,0,0}, 0) == 15;
        assert solution.numSubarraysWithSum(new int[]{1,1,1,1,1}, 3) == 3;
        assert solution.numSubarraysWithSum(new int[]{0,1,0,1,0}, 1) == 8;
        assert solution.numSubarraysWithSum(new int[]{0}, 0) == 1;
        assert solution.numSubarraysWithSum(new int[]{1,1,1}, 0) == 0;

        Random random = new Random(930);
        for (int trial = 0; trial < 1500; trial++) {
            int[] values = new int[1 + random.nextInt(12)];
            int ones = 0;
            for (int i = 0; i < values.length; i++) {
                values[i] = random.nextInt(2);
                ones += values[i];
            }
            int goal = random.nextInt(ones + 2);
            int[] original = values.clone();
            assert solution.numSubarraysWithSum(values, goal) == brute(values, goal);
            assert Arrays.equals(values, original);
        }
    }

    private static int brute(int[] nums, int goal) {
        int count = 0;
        for (int start = 0; start < nums.length; start++) {
            int sum = 0;
            for (int end = start; end < nums.length; end++) {
                sum += nums[end];
                if (sum == goal) count++;
            }
        }
        return count;
    }
}
