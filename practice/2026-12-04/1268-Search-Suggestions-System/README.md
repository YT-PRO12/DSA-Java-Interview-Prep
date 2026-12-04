# 1268. Search Suggestions System

[Official problem](https://leetcode.com/problems/search-suggestions-system/) · **Medium**

## Pattern
Sorting + lower-bound binary search.

## Approach
Sort a copy of the product list once. As each search character is added, the matching product range can only shrink. Binary-search for the first product not lexicographically smaller than the current prefix, beginning at the previous prefix's lower bound. Collect up to the next three products while they share the prefix.

## Complexity
Sorting is **O(n log n)**. Each character uses **O(log n + 3)** lookup work, plus output construction. Space is **O(n)** for the sorted copy and output.

## Edge cases
- No product matches a prefix.
- Fewer than three products match.
- Search word is longer than every product.
- Prefix range narrows after an initially broad match.

The [Java solution](Solution.java) is checked against the canonical example and prefix-range boundaries.
