import java.util.Arrays;
class RegressionTest {
    public static void main(String[] args) {
        Solution s=new Solution();
        assert Arrays.equals(s.relativeSortArray(
            new int[]{2,3,1,3,2,4,6,7,9,2,19},
            new int[]{2,1,4,3,9,6}),
            new int[]{2,2,2,1,4,3,3,9,6,7,19});
        assert Arrays.equals(s.relativeSortArray(new int[]{1,2,3},new int[]{}),new int[]{1,2,3});
        assert Arrays.equals(s.relativeSortArray(new int[]{5,5,1,5},new int[]{5}),new int[]{5,5,5,1});
        assert Arrays.equals(s.relativeSortArray(new int[]{1000,0,2},new int[]{2,0}),new int[]{2,0,1000});
    }
}
