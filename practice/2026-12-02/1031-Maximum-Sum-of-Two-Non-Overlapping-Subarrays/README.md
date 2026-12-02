# 1031. Maximum Sum of Two Non-Overlapping Subarrays

[Official problem](https://leetcode.com/problems/maximum-sum-of-two-non-overlapping-subarrays/) · **Medium**

## Pattern

Two fixed-size sliding windows with a running prefix maximum. The windows may appear in either order, so solve both orderings rather than assuming the first window is on the left.

## Invariant

For a chosen ordering `leftLen` then `rightLen`, keep:

- `leftSum`: the sum of the length-`leftLen` window immediately before the current right window.
- `bestLeft`: the maximum left-window sum seen among all positions that can legally precede the current right window.
- `rightSum`: the current length-`rightLen` window sum.

At every right-window start, `bestLeft + rightSum` is the best valid pair ending at that position. A second pass swaps the two lengths, covering the opposite ordering.

## Update logic

1. Initialize adjacent left and right windows.
2. Move both windows one position to the right using one entering and one leaving value per window.
3. Update `bestLeft` before combining it with the current `rightSum`.
4. Repeat with the requested lengths exchanged.

## Complexity

Each ordering scans the array once: **O(n) time** overall and **O(1) auxiliary space**. The input array is not modified.

## Cases worth checking

- Either length is 1.
- The two lengths sum to the entire array length.
- The best first-length window occurs before the second-length window.
- The best second-length window occurs first.
- Multiple windows tie for the best sum.

## Java solution and verification

[Solution.java](Solution.java) follows the LeetCode method signature. The registered regression suite checks published examples, exact-fit windows, both orderings, and deterministic random arrays against an exhaustive reference. Run `python scripts/verify_java.py --new-only` with JDK 17 or newer.
