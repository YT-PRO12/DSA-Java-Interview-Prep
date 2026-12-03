import java.util.HashMap;
import java.util.Map;

class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        Map<Integer, Integer> prefixFrequency = new HashMap<>();
        prefixFrequency.put(0, 1);

        int prefix = 0;
        int total = 0;
        for (int value : nums) {
            prefix += value;
            total += prefixFrequency.getOrDefault(prefix - goal, 0);
            prefixFrequency.put(
                prefix,
                prefixFrequency.getOrDefault(prefix, 0) + 1
            );
        }
        return total;
    }
}
