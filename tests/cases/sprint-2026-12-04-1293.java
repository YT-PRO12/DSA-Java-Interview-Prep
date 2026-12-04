class RegressionTest {
    public static void main(String[] args) {
        Solution s=new Solution();
        assert s.shortestPath(new int[][]{{0,0,0},{1,1,0},{0,0,0},{0,1,1},{0,0,0}},1)==6;
        assert s.shortestPath(new int[][]{{0,1,1},{1,1,1},{1,0,0}},1)==-1;
        assert s.shortestPath(new int[][]{{0}},0)==0;
        assert s.shortestPath(new int[][]{{0,1,0},{0,1,0},{0,0,0}},0)==4;
        assert s.shortestPath(new int[][]{{0,1,0},{0,1,0},{0,0,0}},1)==4;
        assert s.shortestPath(new int[][]{{0,1},{1,0}},1)==2;
    }
}
