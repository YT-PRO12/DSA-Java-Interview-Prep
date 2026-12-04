# 16. 3Sum Closest

[Official problem](https://leetcode.com/problems/3sum-closest/) · **Medium**

## Pattern
Sorting + two pointers.

## Approach
Sort the array. Fix one index, then move left and right pointers through the remaining suffix. Update the best sum whenever a closer triplet is found. A sum below the target needs a larger left value; a sum above it needs a smaller right value. Return immediately on an exact match.

Use `long` for temporary sums and distances to avoid intermediate overflow.

## Complexity
**O(n²) time** after sorting and **O(1) auxiliary space** beyond the in-place sort.

## Edge cases
- Exact target reached.
- Negative values and duplicates.
- Closest sum lies above or below the target.
- Several triplets have equal distance.

The [Java solution](Solution.java) is checked against exhaustive triplet enumeration on deterministic small arrays.
