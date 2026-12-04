# 746. Min Cost Climbing Stairs

[Official problem](https://leetcode.com/problems/min-cost-climbing-stairs/) · **Easy**

## Pattern
One-dimensional dynamic programming with rolling state.

## Approach
Let the state at step `i` be the minimum cost to reach that step. The last move comes from either step `i - 1` or step `i - 2`, paying the cost of the stair being stepped on. The destination is one step beyond the final stair, so the loop runs through `cost.length`.

Only the previous two states are required.

## Complexity
**O(n) time** and **O(1) auxiliary space**.

## Edge cases
- Two stairs.
- Equal costs.
- The cheapest route uses alternating one- and two-step moves.

The [Java solution](Solution.java) is checked against a full-array DP reference on deterministic small costs.
