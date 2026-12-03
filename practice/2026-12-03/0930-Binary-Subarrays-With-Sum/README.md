# 930. Binary Subarrays With Sum

[Official problem](https://leetcode.com/problems/binary-subarrays-with-sum/) · **Medium**

## Pattern

Prefix sum with a frequency map. For binary arrays, a zero target is important: repeated equal prefix sums count all-zero subarrays.

## Derivation

Let `prefix` be the number of ones through the current index. A subarray ending here has sum `goal` exactly when an earlier prefix sum equals `prefix - goal`.

- Seed frequency `0 -> 1` to count subarrays that begin at index zero.
- For each value, update the running prefix.
- Add the frequency of `prefix - goal` to the answer.
- Record the current prefix for future right endpoints.

The lookup must happen before recording the current prefix; otherwise the current position could be paired with itself when `goal == 0`.

## Complexity

**O(n) expected time** and **O(n) space** for the prefix-frequency map. The input array is not modified.

## Edge cases

- `goal == 0` with all zeroes.
- Leading and trailing zeroes around a matching block.
- No subarray has the requested sum.
- Multiple equal prefix sums.

## Java solution and verification

[Solution.java](Solution.java) follows the LeetCode signature. The registered harness checks zero-target cases, statement examples, and deterministic random binary arrays against an exhaustive subarray counter. Run `python scripts/verify_java.py --new-only` with JDK 17 or newer.
