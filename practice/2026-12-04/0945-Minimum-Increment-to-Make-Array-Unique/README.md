# 945. Minimum Increment to Make Array Unique

[Official problem](https://leetcode.com/problems/minimum-increment-to-make-array-unique/) · **Medium**

## Pattern
Greedy assignment after sorting.

## Approach
Sort a copy of the values. Assign each element the smallest value that is both at least its original value and larger than the value assigned to the previous element. This is optimal because assigning a smaller available value never increases the number of increments needed by later elements.

Use `long` for the running next value and total moves.

## Complexity
**O(n log n) time** and **O(n) space** for the copy.

## Edge cases
- All values equal.
- Already unique and sorted.
- Long duplicate runs.
- Large original values.

The [Java solution](Solution.java) is checked against a direct incremental reference for small random arrays.
