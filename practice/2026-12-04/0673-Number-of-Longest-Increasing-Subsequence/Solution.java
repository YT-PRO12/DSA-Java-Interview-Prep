class Solution {
    public int findNumberOfLIS(int[] nums) {
        int n = nums.length;
        if (n == 0) return 0;
        int[] length = new int[n];
        int[] count = new int[n];
        java.util.Arrays.fill(length, 1);
        java.util.Arrays.fill(count, 1);
        int longest = 1;
        int total = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    if (length[j] + 1 > length[i]) {
                        length[i] = length[j] + 1;
                        count[i] = count[j];
                    } else if (length[j] + 1 == length[i]) {
                        count[i] += count[j];
                    }
                }
            }
            longest = Math.max(longest, length[i]);
        }
        for (int i = 0; i < n; i++) if (length[i] == longest) total += count[i];
        return total;
    }
}
