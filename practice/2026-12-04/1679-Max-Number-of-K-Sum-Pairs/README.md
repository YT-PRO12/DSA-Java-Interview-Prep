# 1679. Max Number of K-Sum Pairs

[Official problem](https://leetcode.com/problems/max-number-of-k-sum-pairs/) · **Medium**

## Pattern
Sorting + opposing two pointers.

## Approach
Sort a copy of the array. If the smallest and largest remaining values sum to `k`, use that pair and move both pointers. If the sum is too small, the left value cannot form a valid pair with any remaining value larger than the current right value, so discard it. If too large, discard the right value.

The implementation sorts a copy to avoid changing the caller's array.

## Complexity
**O(n log n) time** and **O(n) space** for the defensive copy.

## Edge cases
- Duplicate values create multiple pairs.
- No valid pair.
- Many values are too small or too large.
- Odd number of elements leaves one unused.

The [Java solution](Solution.java) is checked against exhaustive pair selection on small generated arrays.
