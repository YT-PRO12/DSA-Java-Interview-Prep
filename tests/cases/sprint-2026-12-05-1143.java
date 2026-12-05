class RegressionTest {
    public static void main(String[] args) {
        Solution solution = new Solution();
        assert solution.longestCommonSubsequence("abcde", "ace") == 3;
        assert solution.longestCommonSubsequence("abc", "abc") == 3;
        assert solution.longestCommonSubsequence("abc", "def") == 0;
        assert solution.longestCommonSubsequence("abcba", "abcbcba") == 5;
        assert solution.longestCommonSubsequence("", "abc") == 0;
        assert solution.longestCommonSubsequence("abc", "") == 0;
        assert solution.longestCommonSubsequence("pmjghexybyrgzczy", "hafcdqbgncrcbihkd") == 4;
    }
}
