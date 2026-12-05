import java.util.Arrays;
import java.util.Collections;

class RegressionTest {
    public static void main(String[] args) {
        Solution solution = new Solution();
        assert solution.wordBreak("leetcode", Arrays.asList("leet", "code"));
        assert solution.wordBreak("applepenapple", Arrays.asList("apple", "pen"));
        assert !solution.wordBreak("catsandog",
                Arrays.asList("cats", "dog", "sand", "and", "cat"));
        assert solution.wordBreak("cars", Arrays.asList("car", "ca", "rs"));
        assert solution.wordBreak("", Arrays.asList("a", "b"));
        assert !solution.wordBreak("a", Collections.emptyList());
        assert solution.wordBreak("aaaaaaa", Arrays.asList("aaaa", "aaa"));
    }
}
