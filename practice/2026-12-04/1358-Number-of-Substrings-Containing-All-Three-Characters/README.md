# 1358. Number of Substrings Containing All Three Characters

[Official problem](https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/) · **Medium**

## Pattern
Variable sliding window with a three-character frequency count.

## Approach
Expand the right boundary and count occurrences of `a`, `b`, and `c`. Once the current window contains all three, every extension to the right remains valid, so add `n - right` substrings. Then shrink from the left while the window remains valid, counting each newly minimal start.

## Complexity
**O(n) time** because each boundary moves only forward, and **O(1) auxiliary space** for three counters.

## Edge cases
- No occurrence of one required character.
- All three characters appear only near the end.
- Repeated characters within a valid window.
- Shortest possible valid substring.

The [Java solution](Solution.java) is compared with exhaustive substring enumeration on generated strings over the alphabet `{a,b,c}`.
