class RegressionTest {
    public static void main(String[] args) {
        Solution s=new Solution();
        assert s.minDominoRotations(new int[]{2,1,2,4,2,2},new int[]{5,2,6,2,3,2})==2;
        assert s.minDominoRotations(new int[]{3,5,1,2,3},new int[]{3,6,3,3,4})==-1;
        assert s.minDominoRotations(new int[]{1,1,1},new int[]{1,2,3})==0;
        assert s.minDominoRotations(new int[]{1},new int[]{2})==0;
        assert s.minDominoRotations(new int[]{1,2,1,1},new int[]{2,1,2,2})==1;
    }
}
