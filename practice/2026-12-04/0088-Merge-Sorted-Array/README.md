# 88. Merge Sorted Array

[Official problem](https://leetcode.com/problems/merge-sorted-array/) · **Easy**

## Pattern
Two pointers, writing from the end.

## Approach
The first array already has enough trailing capacity. Compare the largest remaining values and place the larger one at the last unwritten position. Continue until every value from the second array has been copied; any remaining prefix of the first array is already in place.

Writing backward prevents overwriting unread values in `nums1`.

## Complexity
**O(m + n) time** and **O(1) auxiliary space**. The destination array is modified in place.

## Edge cases
- First array has zero initialized values.
- Second array is empty.
- Inputs occupy disjoint value ranges.
- Duplicate and negative values.

The [Java solution](Solution.java) is checked against sorted reference outputs for empty, singleton, and mixed cases.
