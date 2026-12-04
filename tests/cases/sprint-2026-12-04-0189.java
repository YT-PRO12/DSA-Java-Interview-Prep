import java.util.Arrays;
import java.util.Random;
class RegressionTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        check(s, new int[]{1,2,3,4,5,6,7}, 3, new int[]{5,6,7,1,2,3,4});
        check(s, new int[]{-1,-100,3,99}, 2, new int[]{3,99,-1,-100});
        check(s, new int[]{1}, 100, new int[]{1});
        check(s, new int[]{1,2,3}, 0, new int[]{1,2,3});
        Random r = new Random(189);
        for (int trial = 0; trial < 1000; trial++) {
            int[] a = new int[r.nextInt(20)];
            for (int i = 0; i < a.length; i++) a[i] = r.nextInt(101) - 50;
            int k = r.nextInt(100);
            int[] expected = new int[a.length];
            if (a.length > 0) for (int i = 0; i < a.length; i++)
                expected[(i + k % a.length) % a.length] = a[i];
            s.rotate(a, k);
            assert Arrays.equals(a, expected);
        }
    }
    private static void check(Solution s, int[] a, int k, int[] expected) {
        s.rotate(a, k);
        assert Arrays.equals(a, expected);
    }
}
