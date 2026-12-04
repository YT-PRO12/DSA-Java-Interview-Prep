import java.util.Arrays;
import java.util.Random;
class RegressionTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        assert Arrays.equals(s.twoSum(new int[]{2,7,11,15}, 9), new int[]{1,2});
        assert Arrays.equals(s.twoSum(new int[]{2,3,4}, 6), new int[]{1,3});
        assert Arrays.equals(s.twoSum(new int[]{-5,-2,0,3,9}, 1), new int[]{2,4});
        assert Arrays.equals(s.twoSum(new int[]{1,1}, 2), new int[]{1,2});
        Random r = new Random(167);
        for (int trial = 0; trial < 800; trial++) {
            int[] a = new int[2 + r.nextInt(12)];
            for (int i = 0; i < a.length; i++) a[i] = r.nextInt(31) - 15;
            Arrays.sort(a);
            int i = r.nextInt(a.length - 1), j = i + 1 + r.nextInt(a.length - i - 1);
            int target = a[i] + a[j];
            int[] result = s.twoSum(a, target);
            assert result[0] >= 1 && result[1] <= a.length && result[0] < result[1];
            assert a[result[0] - 1] + a[result[1] - 1] == target;
        }
    }
}
