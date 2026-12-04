import java.util.Arrays;

class Solution {
    public int maxOperations(int[] nums, int k) {
        int[] values = nums.clone();
        Arrays.sort(values);
        int left = 0;
        int right = values.length - 1;
        int operations = 0;
        while (left < right) {
            int sum = values[left] + values[right];
            if (sum == k) {
                operations++;
                left++;
                right--;
            } else if (sum < k) {
                left++;
            } else {
                right--;
            }
        }
        return operations;
    }
}
