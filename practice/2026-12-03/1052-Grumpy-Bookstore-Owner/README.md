# 1052. Grumpy Bookstore Owner

[Official problem](https://leetcode.com/problems/grumpy-bookstore-owner/) · **Medium**

## Pattern

Fixed-size sliding window over the customers who can be recovered by using the owner's technique.

## Decomposition

1. Count customers who are already satisfied (`grumpy[i] == 0`). They contribute regardless of the technique window.
2. Maintain a length-`minutes` window containing only recoverable customers (`grumpy[i] == 1`).
3. Keep the maximum recoverable total seen as the window slides.
4. Return the always-satisfied total plus the best recoverable total.

The technique changes satisfaction only inside one contiguous window. Adding customers from non-grumpy minutes to the recoverable sum would double-count them, so the condition is checked at both entry and exit.

## Complexity

**O(n) time** and **O(1) auxiliary space**. Neither input array is modified.

## Edge cases

- `minutes == 1` and `minutes == customers.length`.
- No grumpy minutes: the recoverable gain is zero.
- Every minute is grumpy.
- The best window touches either end of the day.

## Java solution and verification

[Solution.java](Solution.java) uses the LeetCode method signature. The registered tests cover the statement examples, boundary windows, and deterministic random inputs checked against an exhaustive window enumeration. Run `python scripts/verify_java.py --new-only` with JDK 17 or newer.
