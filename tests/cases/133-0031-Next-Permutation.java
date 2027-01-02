import java.util.Arrays;

public class RegressionTest {
    private static void check(int[] input, int... expected) {
        int[] actual = input.clone();
        NextPermutation.nextPermutation(actual);
        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError(Arrays.toString(input) + ": expected "
                    + Arrays.toString(expected) + ", got " + Arrays.toString(actual));
        }
    }

    public static void main(String[] args) {
        check(new int[]{7}, 7);
        check(new int[]{4, 4, 4}, 4, 4, 4);
        check(new int[]{1, 2, 3}, 1, 3, 2);
        check(new int[]{3, 2, 1}, 1, 2, 3);
        check(new int[]{1, 3, 5, 4, 4}, 1, 4, 3, 4, 5);
        check(new int[]{0, 100, 0}, 100, 0, 0);

        int[][] cycle = {
                {1, 1, 2, 2}, {1, 2, 1, 2}, {1, 2, 2, 1},
                {2, 1, 1, 2}, {2, 1, 2, 1}, {2, 2, 1, 1}
        };
        for (int i = 0; i < cycle.length; i++) {
            check(cycle[i], cycle[(i + 1) % cycle.length]);
        }
    }
}
