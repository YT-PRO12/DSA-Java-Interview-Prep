import java.util.Arrays;
import java.util.Random;

class RegressionTest {
    public static void main(String[] args) {
        Solution solution = new Solution();
        assert solution.maxSumTwoNoOverlap(new int[]{0,6,5,2,2,5,1,9,4}, 1, 2) == 20;
        assert solution.maxSumTwoNoOverlap(new int[]{3,8,1,3,2,1,8,9,0}, 3, 2) == 29;
        assert solution.maxSumTwoNoOverlap(new int[]{2,1,5,6,0,9,5,0,3,8}, 4, 3) == 31;
        assert solution.maxSumTwoNoOverlap(new int[]{5,1,2,6}, 2, 2) == 14;
        assert solution.maxSumTwoNoOverlap(new int[]{4,9}, 1, 1) == 13;

        Random random = new Random(1031);
        for (int trial = 0; trial < 1500; trial++) {
            int[] nums = new int[2 + random.nextInt(9)];
            for (int i = 0; i < nums.length; i++) nums[i] = 1 + random.nextInt(20);
            int firstLen = 1 + random.nextInt(nums.length - 1);
            int secondLen = 1 + random.nextInt(nums.length - firstLen);
            int[] original = nums.clone();
            assert solution.maxSumTwoNoOverlap(nums, firstLen, secondLen)
                == brute(nums, firstLen, secondLen);
            assert Arrays.equals(nums, original);
        }
    }

    private static int brute(int[] nums, int firstLen, int secondLen) {
        int best = 0;
        for (int firstStart = 0; firstStart + firstLen <= nums.length; firstStart++) {
            int firstSum = sum(nums, firstStart, firstLen);
            for (int secondStart = 0; secondStart + secondLen <= nums.length; secondStart++) {
                boolean disjoint = firstStart + firstLen <= secondStart
                    || secondStart + secondLen <= firstStart;
                if (disjoint) best = Math.max(best, firstSum + sum(nums, secondStart, secondLen));
            }
        }
        return best;
    }

    private static int sum(int[] nums, int start, int length) {
        int total = 0;
        for (int i = start; i < start + length; i++) total += nums[i];
        return total;
    }
}
