# 673. Number of Longest Increasing Subsequence

[Official problem](https://leetcode.com/problems/number-of-longest-increasing-subsequence/) · **Medium**

## Pattern
Dynamic programming with two states per ending index.

## Approach
For every index, `length[i]` stores the longest increasing subsequence ending there and `count[i]` stores how many subsequences achieve that length. For each earlier smaller value, either replace the current best length and inherit its count, or add its count when it ties the best length. Finally sum counts for endpoints whose length equals the global maximum.

## Complexity
**O(n²) time** and **O(n) space**.

## Edge cases
- Strictly decreasing values: each index is a length-one subsequence.
- Strictly increasing values: one longest subsequence.
- Multiple ways to achieve the maximum length.
- Duplicate values do not extend a strictly increasing subsequence.

The [Java solution](Solution.java) is checked against exhaustive subsequence enumeration on small arrays.
