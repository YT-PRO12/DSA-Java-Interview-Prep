import java.util.Arrays;

class RegressionTest {
    private static void expect(int[] values, int expected) {
        int actual = LargestElement.findLargest(values);
        if (actual != expected) throw new AssertionError(Arrays.toString(values) + " expected " + expected + " but got " + actual);
    }
    public static void main(String[] args) {
        expect(new int[]{10, 5, 20, 8, 15}, 20);
        expect(new int[]{-9, -2, -14, -7}, -2);
        expect(new int[]{4, 4, 4}, 4);
        expect(new int[]{Integer.MIN_VALUE}, Integer.MIN_VALUE);
        expect(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE, 0}, Integer.MAX_VALUE);
    }
}