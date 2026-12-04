# 705. Design HashSet

[Official problem](https://leetcode.com/problems/design-hashset/) · **Easy**

## Pattern
Direct-address set.

## Approach
The problem bounds keys to the inclusive range 0 through 1,000,000. A boolean array can therefore represent membership directly: the index is the key and the stored bit indicates presence. Repeated insertion and deletion are naturally idempotent.

This deliberately uses no built-in hash-set collection.

## Complexity
Each `add`, `remove`, and `contains` operation takes **O(1)** time. Storage is **O(U)** for the fixed key universe.

## Edge cases
- Duplicate insertion.
- Removing a key that is absent.
- Querying after removal and re-insertion.
- Minimum and maximum valid keys.

The [Java implementation](Solution.java) is verified with a sequence of operations and a reference boolean set.
