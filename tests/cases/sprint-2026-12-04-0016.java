import java.util.Random;

class RegressionTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        assert s.threeSumClosest(new int[]{-1, 2, 1, -4}, 1) == 2;
        assert s.threeSumClosest(new int[]{0, 0, 0}, 1) == 0;
        assert s.threeSumClosest(new int[]{1, 1, 1, 0}, -100) == 2;
        assert s.threeSumClosest(new int[]{-3, -2, -5, 3, -4}, -1) == -2;

        Random random = new Random(16);
        for (int trial = 0; trial < 1200; trial++) {
            int[] values = new int[3 + random.nextInt(7)];
            for (int i = 0; i < values.length; i++) {
                values[i] = random.nextInt(31) - 15;
            }
            int target = random.nextInt(41) - 20;
            int actual = s.threeSumClosest(values.clone(), target);
            int expected = brute(values, target);
            assert Math.abs(actual - target) == Math.abs(expected - target);
        }
    }

    private static int brute(int[] values, int target) {
        int best = values[0] + values[1] + values[2];
        for (int i = 0; i < values.length - 2; i++) {
            for (int j = i + 1; j < values.length - 1; j++) {
                for (int k = j + 1; k < values.length; k++) {
                    int sum = values[i] + values[j] + values[k];
                    if (Math.abs(sum - target) < Math.abs(best - target)) {
                        best = sum;
                    }
                }
            }
        }
        return best;
    }
}
