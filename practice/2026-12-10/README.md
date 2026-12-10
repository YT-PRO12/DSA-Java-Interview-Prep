# Daily Java Practice — 10 December 2026

Seven advanced binary-tree exercises extending the tree curriculum from basic traversals and BST operations into ancestor queries, path aggregation, structural matching, and distance-based traversal. Each implementation uses the LeetCode method signature and has a registered assertion harness in [the regression registry](../../tests/cases.json).

## Problem index

| LeetCode | Problem | Core pattern | Java implementation | Regression test |
|---:|---|---|---|---|
| 199 | [Binary Tree Right Side View](https://leetcode.com/problems/binary-tree-right-side-view/) | Level-order BFS | [Java](0199-BinaryTreeRightSideView.java) | [Test](../../tests/cases/sprint-2026-12-10-0199.java) |
| 236 | [Lowest Common Ancestor of a Binary Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/) | Recursive return contract | [Java](0236-LowestCommonAncestorBinaryTree.java) | [Test](../../tests/cases/sprint-2026-12-10-0236.java) |
| 437 | [Path Sum III](https://leetcode.com/problems/path-sum-iii/) | Prefix sums + frequency map | [Java](0437-PathSumIII.java) | [Test](../../tests/cases/sprint-2026-12-10-0437.java) |
| 572 | [Subtree of Another Tree](https://leetcode.com/problems/subtree-of-another-tree/) | Structural equality | [Java](0572-SubtreeOfAnotherTree.java) | [Test](../../tests/cases/sprint-2026-12-10-0572.java) |
| 617 | [Merge Two Binary Trees](https://leetcode.com/problems/merge-two-binary-trees/) | Recursive tree merge | [Java](0617-MergeTwoBinaryTrees.java) | [Test](../../tests/cases/sprint-2026-12-10-0617.java) |
| 863 | [All Nodes Distance K in Binary Tree](https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree/) | Parent map + BFS | [Java](0863-AllNodesDistanceKBinaryTree.java) | [Test](../../tests/cases/sprint-2026-12-10-0863.java) |
| 1448 | [Count Good Nodes in Binary Tree](https://leetcode.com/problems/count-good-nodes-in-binary-tree/) | DFS with path maximum | [Java](1448-CountGoodNodesBinaryTree.java) | [Test](../../tests/cases/sprint-2026-12-10-1448.java) |

## Algorithm notes and complexity

### 199 — Right Side View

Process the tree one level at a time with a queue. The final node removed for each level is the node visible from the right. This remains correct even when the rightmost visible node is physically in the left subtree.

**Time:** O(n). **Auxiliary space:** O(w), where w is the maximum number of nodes on a level.

### 236 — Lowest Common Ancestor

The recursive helper returns one of three useful states: the current target node, a target found below, or null. When the left and right recursive calls both return non-null, the current node is the lowest common ancestor. When one side is non-null, propagate it upward.

**Time:** O(n). **Auxiliary space:** O(h) recursion stack. The standard problem contract guarantees both target nodes exist in the tree.

### 437 — Path Sum III

Maintain the prefix sum from the root to the current node. A downward path ending at this node has sum target when an earlier prefix equals current sum minus target. Store prefix frequencies so repeated prefix sums are counted correctly. Remove the current prefix before returning to the parent branch; otherwise paths from sibling branches could be mixed.

Use `long` for prefix sums even though node values and target are integers, because a path accumulates many values.

**Time:** O(n) expected. **Auxiliary space:** O(n) prefix frequencies plus O(h) recursion stack.

### 572 — Subtree of Another Tree

Try every node in the main tree as a possible subtree root. A candidate matches only when values and both child structures match recursively. The null checks are important: a node with an extra child is not structurally identical.

**Time:** O(n × m) worst case. **Auxiliary space:** O(h1 + h2) recursion stack.

### 617 — Merge Two Binary Trees

When both nodes exist, add the second node's value into the first tree and recursively merge corresponding children. When either node is null, reuse the non-null subtree directly. This is an in-place operation on overlapping nodes; callers should not expect the first input tree to remain unchanged.

**Time:** O(p), where p is the number of overlapping node pairs visited. **Auxiliary space:** O(h) recursion stack.

### 863 — All Nodes Distance K

A binary tree has parent-to-child edges but the requested distance can move upward as well. First map each node to its parent, then run BFS from the target over left child, right child, and parent neighbors. An identity-based visited set is used because two distinct tree nodes may contain the same value.

**Time:** O(n). **Auxiliary space:** O(n).

### 1448 — Count Good Nodes

Carry the maximum value seen on the path from the root. The current node is good when its value is greater than or equal to that maximum. Pass the updated maximum independently to both children.

Initialize with `Integer.MIN_VALUE` so trees containing the smallest possible integer are handled correctly.

**Time:** O(n). **Auxiliary space:** O(h) recursion stack.

## Verification

Run only registered regression suites (including this batch) from the repository root:

```bash
python scripts/validate_repository.py
python scripts/verify_java.py --new-only
```

The seven new suites cover sparse and left-heavy trees, target identity, repeated prefix sums, negative path values, structural mismatches, merge mutation/reuse behavior, distance-layer boundaries, and the integer-minimum boundary. These are deterministic local tests; they do not represent LeetCode submissions or online acceptance claims.
