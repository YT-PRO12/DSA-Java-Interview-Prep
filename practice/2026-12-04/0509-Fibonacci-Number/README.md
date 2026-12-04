# 509. Fibonacci Number

[Official problem](https://leetcode.com/problems/fibonacci-number/) · **Easy**

## Pattern
Bottom-up dynamic programming with rolling state.

## Approach
The recurrence is `F(n) = F(n - 1) + F(n - 2)`, with `F(0) = 0` and `F(1) = 1`. Only the previous two values are needed, so keep two variables instead of an array or recursive call stack.

## Complexity
**O(n) time** and **O(1) auxiliary space**.

## Edge cases
- `n == 0`.
- `n == 1`.
- Small transition values and the maximum constraint.

The [Java solution](Solution.java) is checked against a simple recursive reference for the permitted input range.
