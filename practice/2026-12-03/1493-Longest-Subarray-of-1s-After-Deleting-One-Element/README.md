# 1493. Longest Subarray of 1's After Deleting One Element

[Official problem](https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element/) · **Medium**

## Pattern

Variable-size sliding window with at most one zero.

## Key invariant

The active window `[left, right]` contains at most one zero. When a second zero enters, move `left` forward until the window is valid again. Each index enters and leaves the window at most once.

## Why the answer is `right - left`

The current window has `right - left + 1` elements, but the task requires deleting exactly one element. Removing one element leaves `right - left` positions. This also handles an all-ones array: one element must still be deleted.

## Complexity

**O(n) time** and **O(1) auxiliary space**. The input array is unchanged.

## Edge cases

- All ones: return `n - 1`.
- All zeroes: return `0`.
- A single zero between long runs of ones.
- More than one zero forces the left boundary to move.

## Java solution and verification

[Solution.java](Solution.java) keeps the LeetCode method signature. The registered regression harness checks examples, deletion semantics, and deterministic random binary arrays against a remove-one-index brute-force oracle. Run `python scripts/verify_java.py --new-only` with JDK 17 or newer.
