# 1007. Minimum Domino Rotations For Equal Row

[Official problem](https://leetcode.com/problems/minimum-domino-rotations-for-equal-row/) · **Medium**

## Pattern
Greedy candidate checking.

## Approach
If an entire row can be made equal, the target must be the top or bottom value of the first domino. Check those two candidates. For a candidate, every domino must contain it on at least one side; otherwise the candidate is impossible. Count the rotations needed to make either the top row or bottom row equal and take the smaller count.

## Complexity
**O(n) time** and **O(1) auxiliary space**.

## Edge cases
- Both rows already equal.
- Only the top or bottom candidate works.
- No common target is possible.
- One domino.

The [Java solution](Solution.java) is tested with both feasible and impossible arrangements.
