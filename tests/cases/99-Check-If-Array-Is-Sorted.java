class RegressionTest {
    private static void expect(int[] input, boolean expected) {
        boolean actual = CheckIfArrayIsSorted.isSorted(input);
        if (actual != expected) throw new AssertionError("Unexpected sorted result for input length " + input.length);
    }
    public static void main(String[] args) {
        expect(new int[]{}, true);
        expect(new int[]{1}, true);
        expect(new int[]{1, 1, 2, 2, 3}, true);
        expect(new int[]{-5, -3, -3, 0, 7}, true);
        expect(new int[]{1, 3, 2}, false);
        expect(new int[]{5, 4, 3, 2, 1}, false);
    }
}