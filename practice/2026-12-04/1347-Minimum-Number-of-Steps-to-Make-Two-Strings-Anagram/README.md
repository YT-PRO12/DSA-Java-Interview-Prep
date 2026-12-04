# 1347. Minimum Number of Steps to Make Two Strings Anagram

[Official problem](https://leetcode.com/problems/minimum-number-of-steps-to-make-two-strings-anagram/) · **Medium**

## Pattern
Character frequency difference.

## Approach
Count each character in the source string and subtract the matching character in the target. Every positive balance represents one source character that must be replaced in the target. The sum of positive balances is the minimum number of replacements needed.

Both strings have equal length, so the total positive and negative balances have equal magnitude.

## Complexity
**O(n + alphabet)** time and **O(alphabet)** space; for lowercase English letters the alphabet size is 26.

## Edge cases
- Strings already match.
- All characters differ.
- Repeated characters and uneven frequency distributions.

The [Java solution](Solution.java) is checked against direct frequency recomputation on generated pairs.
