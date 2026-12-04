# 167. Two Sum II — Input Array Is Sorted

[Official problem](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) · **Medium**

## Pattern
Opposing two pointers on sorted input.

## Approach
Start at both ends. If the pair sum is too small, move the left pointer to a larger value. If it is too large, move the right pointer to a smaller value. Sorted order makes each move safe: it rules out all pairs using that discarded endpoint and the current opposite endpoint.

Return one-based indices as required.

## Complexity
**O(n) time** and **O(1) auxiliary space**.

## Edge cases
- Pair uses the first and last values.
- Negative values.
- Duplicate values.
- Several pointer moves before the match.

The [Java solution](Solution.java) is checked for valid one-based indices and the requested sum across generated sorted inputs.
