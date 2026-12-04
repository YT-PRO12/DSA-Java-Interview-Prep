import java.util.Arrays;
class RegressionTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        check(s, new int[]{1,2,3,0,0,0}, 3, new int[]{2,5,6}, 3, new int[]{1,2,2,3,5,6});
        check(s, new int[]{1}, 1, new int[]{}, 0, new int[]{1});
        check(s, new int[]{0}, 0, new int[]{1}, 1, new int[]{1});
        check(s, new int[]{4,5,6,0,0,0}, 3, new int[]{1,2,3}, 3, new int[]{1,2,3,4,5,6});
        check(s, new int[]{-5,-1,0,0,0}, 2, new int[]{-3,-1,2}, 3, new int[]{-5,-3,-1,-1,2});
    }
    private static void check(Solution s, int[] a, int m, int[] b, int n, int[] expected) {
        s.merge(a, m, b, n);
        assert Arrays.equals(a, expected) : Arrays.toString(a);
    }
}
