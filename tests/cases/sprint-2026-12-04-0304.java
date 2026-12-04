class RegressionTest {
    public static void main(String[] args) {
        NumMatrix m = new NumMatrix(new int[][]{
            {3,0,1,4,2},
            {5,6,3,2,1},
            {1,2,0,1,5},
            {4,1,0,1,7},
            {1,0,3,0,5}
        });
        assert m.sumRegion(2,1,4,3) == 8;
        assert m.sumRegion(1,1,2,2) == 11;
        assert m.sumRegion(1,2,2,4) == 12;
        assert m.sumRegion(0,0,4,4) == 58;
        assert m.sumRegion(3,4,3,4) == 7;
        int[][] a={{2,-1},{4,3}};
        NumMatrix single = new NumMatrix(a);
        assert single.sumRegion(0,0,0,0) == 2;
        assert single.sumRegion(0,0,1,1) == 8;
    }
}
