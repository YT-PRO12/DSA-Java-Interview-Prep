# 1122. Relative Sort Array

[Official problem](https://leetcode.com/problems/relative-sort-array/) · **Easy**

## Pattern
Frequency counting over a bounded value range.

## Approach
Count every value in `arr1`. Emit values in the exact order specified by `arr2`, using their stored frequencies. Then scan the frequency table in ascending value order to append values that did not occur in `arr2`.

The problem bounds values to 0 through 1000, making a direct frequency array simple and predictable.

## Complexity
**O(n + m + U)** time and **O(U)** auxiliary space, where `U = 1001`.

## Edge cases
- Some values in `arr1` are absent from `arr2`.
- Repeated values.
- Empty `arr2`.
- Already-relative-sorted input.

The [Java solution](Solution.java) is tested against the statement examples and ordering invariants.
