import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 437 — Path Sum III.
 *
 * Prefix sums turn the number of downward paths ending at a node into a
 * frequency lookup: count(previousPrefix = currentPrefix - targetSum).
 * Long keys avoid overflow when many node values are accumulated.
 * Time: O(n) expected. Auxiliary space: O(n) for prefix frequencies and O(h)
 * recursion stack.
 */
class Solution {
    public int pathSum(TreeNode root, int targetSum) {
        Map<Long, Integer> prefixFrequency = new HashMap<>();
        prefixFrequency.put(0L, 1);
        return countPaths(root, 0L, targetSum, prefixFrequency);
    }

    private int countPaths(
            TreeNode node,
            long runningSum,
            int targetSum,
            Map<Long, Integer> prefixFrequency) {
        if (node == null) {
            return 0;
        }

        long currentSum = runningSum + node.val;
        long requiredPrefix = currentSum - targetSum;

        int pathsEndingHere = prefixFrequency.getOrDefault(requiredPrefix, 0);

        prefixFrequency.merge(currentSum, 1, Integer::sum);
        int pathsInChildren =
                countPaths(node.left, currentSum, targetSum, prefixFrequency)
                + countPaths(node.right, currentSum, targetSum, prefixFrequency);

        int frequency = prefixFrequency.get(currentSum) - 1;
        if (frequency == 0) {
            prefixFrequency.remove(currentSum);
        } else {
            prefixFrequency.put(currentSum, frequency);
        }

        return pathsEndingHere + pathsInChildren;
    }
}
