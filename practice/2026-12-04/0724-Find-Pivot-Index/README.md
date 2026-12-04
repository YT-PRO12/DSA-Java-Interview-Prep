# 724. Find Pivot Index

[Official problem](https://leetcode.com/problems/find-pivot-index/) · **Easy**

## Pattern
Running prefix sum.

## Approach
Compute the total array sum once. At index `i`, the right sum equals `total - leftSum - nums[i]`. Compare it with the running left sum before adding the current value. Return the first index that balances both sides.

## Complexity
**O(n) time** and **O(1) auxiliary space**.

## Edge cases
- Pivot at either endpoint.
- Multiple pivots: return the leftmost.
- Negative values.
- No pivot index.

The [Java solution](Solution.java) is compared with a direct two-sided sum reference on generated arrays.
