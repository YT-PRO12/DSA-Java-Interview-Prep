# 752. Open the Lock

[Official problem](https://leetcode.com/problems/open-the-lock/) · **Medium**

## Pattern
Breadth-first search over an implicit state graph.

## Approach
Each four-digit lock state is a vertex. Turning one wheel up or down creates up to eight neighboring states, with digits wrapping between 0 and 9. BFS explores states in increasing number of turns, so the first discovered target has the minimum number of moves.

Track visited states and reject deadends before enqueueing. If the initial state is blocked, no move is possible.

## Complexity
There are at most 10,000 states and eight transitions per state: **O(10⁴) time and space**.

## Edge cases
- Target is `0000`.
- Initial state is a deadend.
- Target is unreachable.
- Wheel wrap-around from 0 to 9 or 9 to 0.

The [Java solution](Solution.java) is checked against known examples and boundary cases.
