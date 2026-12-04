import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
class RegressionTest {
    public static void main(String[] args) {
        Solution s=new Solution();
        List<List<Integer>> a=s.allPathsSourceTarget(new int[][]{{1,2},{3},{3},{}});
        assert new HashSet<>(a).equals(new HashSet<>(Arrays.asList(
            Arrays.asList(0,1,3),Arrays.asList(0,2,3))));
        List<List<Integer>> b=s.allPathsSourceTarget(new int[][]{{1},{2},{3},{}});
        assert b.equals(Arrays.asList(Arrays.asList(0,1,2,3)));
        assert s.allPathsSourceTarget(new int[][]{{1,2},{},{}}).isEmpty();
        List<List<Integer>> c=s.allPathsSourceTarget(new int[][]{{}});
        assert c.equals(Arrays.asList(Arrays.asList(0)));
    }
}
