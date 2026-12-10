import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * LeetCode 863 — All Nodes Distance K in Binary Tree.
 *
 * First record each node's parent, then perform BFS from target over the
 * undirected tree edges (left, right, parent). Identity-based collections
 * make node identity explicit; equal values are not interchangeable nodes.
 * Time: O(n). Auxiliary space: O(n).
 */
class Solution {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        List<Integer> answer = new ArrayList<>();
        if (root == null || target == null || k < 0) {
            return answer;
        }

        Map<TreeNode, TreeNode> parent = new IdentityHashMap<>();
        buildParents(root, null, parent);

        if (!parent.containsKey(target)) {
            return answer;
        }

        Set<TreeNode> visited =
                Collections.newSetFromMap(new IdentityHashMap<>());
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(target);
        visited.add(target);

        int distance = 0;
        while (!queue.isEmpty() && distance < k) {
            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                addIfUnvisited(node.left, visited, queue);
                addIfUnvisited(node.right, visited, queue);
                addIfUnvisited(parent.get(node), visited, queue);
            }

            distance++;
        }

        if (distance == k) {
            while (!queue.isEmpty()) {
                answer.add(queue.poll().val);
            }
        }

        return answer;
    }

    private void buildParents(
            TreeNode node,
            TreeNode previous,
            Map<TreeNode, TreeNode> parent) {
        if (node == null) {
            return;
        }

        parent.put(node, previous);
        buildParents(node.left, node, parent);
        buildParents(node.right, node, parent);
    }

    private void addIfUnvisited(
            TreeNode node,
            Set<TreeNode> visited,
            Queue<TreeNode> queue) {
        if (node != null && visited.add(node)) {
            queue.offer(node);
        }
    }
}
