import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> words = new HashSet<>(wordDict);
        int maxWordLength = 0;
        for (String word : words) {
            maxWordLength = Math.max(maxWordLength, word.length());
        }

        boolean[] reachable = new boolean[s.length() + 1];
        reachable[0] = true;

        for (int end = 1; end <= s.length(); end++) {
            int earliestStart = Math.max(0, end - maxWordLength);
            for (int start = end - 1; start >= earliestStart; start--) {
                if (reachable[start] && words.contains(s.substring(start, end))) {
                    reachable[end] = true;
                    break;
                }
            }
        }

        return reachable[s.length()];
    }
}
