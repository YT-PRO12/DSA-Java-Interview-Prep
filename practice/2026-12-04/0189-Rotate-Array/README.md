# 189. Rotate Array

[Official problem](https://leetcode.com/problems/rotate-array/) · **Medium**

## Pattern
In-place reversal.

## Approach
A right rotation by `k` is equivalent to reversing the entire array, reversing the first `k` values, then reversing the remaining suffix. Reduce `k` modulo the array length before the three reversals.

## Complexity
**O(n) time** and **O(1) auxiliary space**. The input is modified in place.

## Edge cases
- `k == 0`.
- `k` exceeds the array length.
- Singleton and empty arrays.
- Rotation by a multiple of the length.

The [Java solution](Solution.java) is checked against direct index mapping on deterministic random arrays.
