# 846. Hand of Straights

[Official problem](https://leetcode.com/problems/hand-of-straights/) · **Medium**

## Pattern
Greedy grouping with an ordered frequency map.

## Approach
Count each card in a `TreeMap`. The smallest remaining card must start the next consecutive group; there is no smaller card available to place before it. If it occurs `copies` times, then `copies` groups must begin there, so each of the next `groupSize - 1` values must have at least that many copies. Subtract those copies and continue.

## Complexity
**O(n log n)** time and **O(n)** space for the frequency map.

## Edge cases
- Hand size is not divisible by the group size.
- Group size is one.
- Missing value inside a required run.
- Duplicate cards require multiple consecutive groups.

The [Java solution](Solution.java) is checked against canonical valid and invalid grouping examples.
