# 714. Best Time to Buy and Sell Stock with Transaction Fee

[Official problem](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-transaction-fee/) · **Medium**

## Pattern
Dynamic programming with two rolling states.

## Approach
Maintain the best profit when not holding a share (`cash`) and when holding one (`hold`). For each price, compute the next states from the previous day's values: sell and pay the fee, or buy using the previous cash. Use temporary variables so one update cannot accidentally affect the other transition.

## Complexity
**O(n) time** and **O(1) auxiliary space**.

## Edge cases
- One price only.
- Fee is larger than every possible gain.
- Repeated equal prices.
- Multiple profitable trading intervals.

The [Java solution](Solution.java) is tested against a recursive state-search reference on short price arrays.
