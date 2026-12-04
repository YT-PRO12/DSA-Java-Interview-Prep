class RegressionTest {
    public static void main(String[] args) {
        Solution s=new Solution();
        assert s.shortestPathBinaryMatrix(new int[][]{{0,1},{1,0}})==2;
        assert s.shortestPathBinaryMatrix(new int[][]{{0,0,0},{1,1,0},{1,1,0}})==4;
        assert s.shortestPathBinaryMatrix(new int[][]{{1,0},{0,0}})==-1;
        assert s.shortestPathBinaryMatrix(new int[][]{{0}})==1;
        assert s.shortestPathBinaryMatrix(new int[][]{{0,1,1},{1,1,1},{1,1,0}})==-1;
        assert s.shortestPathBinaryMatrix(new int[][]{{0,0,0},{0,0,0},{0,0,0}})==3;
    }
}
