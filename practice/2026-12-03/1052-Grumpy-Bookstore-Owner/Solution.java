class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int alwaysSatisfied = 0;
        int recoverable = 0;
        int bestRecoverable = 0;

        for (int right = 0; right < customers.length; right++) {
            if (grumpy[right] == 0) {
                alwaysSatisfied += customers[right];
            } else {
                recoverable += customers[right];
            }

            if (right >= minutes && grumpy[right - minutes] == 1) {
                recoverable -= customers[right - minutes];
            }

            bestRecoverable = Math.max(bestRecoverable, recoverable);
        }
        return alwaysSatisfied + bestRecoverable;
    }
}
