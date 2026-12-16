class RegressionTest {
    private static void expect(int[] values, int target, int expected) {
        int actual = LinearSearch.search(values, target);
        if (actual != expected) throw new AssertionError("Expected index " + expected + " but got " + actual);
    }
    public static void main(String[] args) {
        expect(new int[]{10, 25, 7, 40, 15}, 40, 3);
        expect(new int[]{4, 2, 4, 4}, 4, 0);
        expect(new int[]{-8, -3, -1}, -3, 1);
        expect(new int[]{1, 2, 3}, 9, -1);
        expect(new int[]{}, 9, -1);
    }
}