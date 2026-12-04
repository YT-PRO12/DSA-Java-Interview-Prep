class RegressionTest {
    public static void main(String[] args) {
        Solution s=new Solution();
        assert s.uniqueOccurrences(new int[]{1,2,2,1,1,3});
        assert !s.uniqueOccurrences(new int[]{1,2});
        assert s.uniqueOccurrences(new int[]{-3,0,1,-3,1,1,1,-3,10,0});
        assert s.uniqueOccurrences(new int[]{});
        assert !s.uniqueOccurrences(new int[]{5,5,6,6});
    }
}
