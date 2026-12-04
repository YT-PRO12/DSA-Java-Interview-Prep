# 122. Best Time to Buy and Sell Stock II

[Official problem](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/) · **Medium**

## Pattern
Greedy accumulation of each positive adjacent price change.

## Approach
The problem allows multiple non-overlapping transactions. Every increasing run can be captured by buying at its start and selling at its end, which is equivalent to summing each positive adjacent difference. Add `prices[i] - prices[i - 1]` only when it is positive.

## Complexity
**O(n) time** and **O(1) auxiliary space**.

## Edge cases
- Strictly decreasing prices.
- Strictly increasing prices.
- Flat prices.
- Several separated rising runs.

The [Java solution](Solution.java) is cross-checked with a dynamic-programming reference on generated price sequences.
