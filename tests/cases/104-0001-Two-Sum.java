class RegressionTest {
    private static void expect(int[] values, int target, int first, int second) {
        int[] actual = TwoSum.findTwoSum(values, target);
        if (actual.length != 2 || actual[0] != first || actual[1] != second)
            throw new AssertionError("Unexpected indices: " + java.util.Arrays.toString(actual));
    }
    public static void main(String[] args) {
        expect(new int[]{2, 7, 11, 15}, 9, 0, 1);
        expect(new int[]{3, 2, 4}, 6, 1, 2);
        expect(new int[]{3, 3}, 6, 0, 1);
        expect(new int[]{1, 2, 3}, 7, -1, -1);
        expect(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}, -1, 0, 1);
        expect(new int[]{}, 0, -1, -1);
    }
}