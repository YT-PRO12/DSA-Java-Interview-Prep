class RegressionTest {
    private static void expect(int[] values, int expected) {
        int actual = MaximumConsecutiveOnes.findMaxConsecutiveOnes(values);
        if (actual != expected)
            throw new AssertionError("Expected " + expected + " but got " + actual);
    }
    public static void main(String[] args) {
        expect(new int[]{1, 1, 0, 1, 1, 1, 0, 1}, 3);
        expect(new int[]{}, 0);
        expect(new int[]{0, 0, 0}, 0);
        expect(new int[]{1, 1, 1, 1}, 4);
        expect(new int[]{1, 0, 1, 1, 1, 1, 0}, 4);
        expect(new int[]{2, 1, 1, 2, 1}, 2);
    }
}