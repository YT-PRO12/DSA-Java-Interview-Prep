class Solution {
    public int lengthOfLIS(int[] nums) {
        int[] tails = new int[nums.length];
        int size = 0;

        for (int value : nums) {
            int left = 0;
            int right = size;

            // Find the first tail that is greater than or equal to value.
            while (left < right) {
                int middle = left + (right - left) / 2;
                if (tails[middle] < value) {
                    left = middle + 1;
                } else {
                    right = middle;
                }
            }

            tails[left] = value;
            if (left == size) {
                size++;
            }
        }

        return size;
    }
}
