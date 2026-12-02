class Solution {
    public int maxSumTwoNoOverlap(int[] nums, int firstLen, int secondLen) {
        return Math.max(
            maxWithOrder(nums, firstLen, secondLen),
            maxWithOrder(nums, secondLen, firstLen)
        );
    }

    // The left window must finish before the right window begins.
    private int maxWithOrder(int[] nums, int leftLen, int rightLen) {
        int leftSum = 0;
        int rightSum = 0;
        for (int i = 0; i < leftLen; i++) leftSum += nums[i];
        for (int i = leftLen; i < leftLen + rightLen; i++) rightSum += nums[i];

        int bestLeft = leftSum;
        int bestTotal = leftSum + rightSum;

        for (int rightStart = leftLen + 1;
             rightStart + rightLen <= nums.length;
             rightStart++) {
            leftSum += nums[rightStart - 1] - nums[rightStart - leftLen - 1];
            rightSum += nums[rightStart + rightLen - 1] - nums[rightStart - 1];
            bestLeft = Math.max(bestLeft, leftSum);
            bestTotal = Math.max(bestTotal, bestLeft + rightSum);
        }
        return bestTotal;
    }
}
