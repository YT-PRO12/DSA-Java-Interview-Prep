class RegressionTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        assert s.isNStraightHand(new int[]{1, 2, 3, 6, 2, 3, 4, 7, 8}, 3);
        assert !s.isNStraightHand(new int[]{1, 2, 3, 4, 5}, 4);
        assert s.isNStraightHand(new int[]{1, 1, 2, 2, 3, 3}, 3);
        assert s.isNStraightHand(new int[]{5, 5, 6, 6, 7, 7}, 3);
        assert s.isNStraightHand(new int[]{1, 2, 3, 4}, 1);
        assert s.isNStraightHand(new int[]{1, 2, 4, 5}, 2);
        assert !s.isNStraightHand(new int[]{1, 2, 4, 6}, 2);
        assert !s.isNStraightHand(new int[]{1, 2, 3}, 2);
    }
}
