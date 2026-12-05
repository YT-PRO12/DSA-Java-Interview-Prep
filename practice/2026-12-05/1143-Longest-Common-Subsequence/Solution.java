class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        // Keep the DP row on the shorter string to use O(min(m, n)) space.
        if (text1.length() < text2.length()) {
            String temporary = text1;
            text1 = text2;
            text2 = temporary;
        }

        int[] dp = new int[text2.length() + 1];
        for (int i = 1; i <= text1.length(); i++) {
            int diagonal = 0;
            for (int j = 1; j <= text2.length(); j++) {
                int previousRowValue = dp[j];
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[j] = diagonal + 1;
                } else {
                    dp[j] = Math.max(dp[j], dp[j - 1]);
                }
                diagonal = previousRowValue;
            }
        }

        return dp[text2.length()];
    }
}
