import java.util.Arrays;

class Solution {
    public int minIncrementForUnique(int[] nums) {
        int[] values = nums.clone();
        Arrays.sort(values);
        long nextAvailable = 0;
        long moves = 0;
        for (int value : values) {
            long assigned = Math.max(value, nextAvailable);
            moves += assigned - value;
            nextAvailable = assigned + 1;
        }
        return (int) moves;
    }
}
