import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
class RegressionTest {
    private static List<List<Integer>> rooms(int[][] values) {
        List<List<Integer>> out=new ArrayList<>();
        for(int[] row:values){List<Integer> r=new ArrayList<>();for(int x:row)r.add(x);out.add(r);}
        return out;
    }
    public static void main(String[] args) {
        Solution s=new Solution();
        assert s.canVisitAllRooms(rooms(new int[][]{{1},{2},{3},{}}));
        assert !s.canVisitAllRooms(rooms(new int[][]{{1,3},{3,0,1},{2},{0}}));
        assert s.canVisitAllRooms(rooms(new int[][]{{}}));
        assert s.canVisitAllRooms(rooms(new int[][]{{1,1},{2},{}}));
        assert !s.canVisitAllRooms(rooms(new int[][]{{},{0,2},{}}));
    }
}
