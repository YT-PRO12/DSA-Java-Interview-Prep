# 981. Time Based Key-Value Store

[Official problem](https://leetcode.com/problems/time-based-key-value-store/) · **Medium**

## Pattern
Hash map of ordered timestamp maps.

## Approach
Map each key to a `TreeMap` from timestamp to value. A lookup uses `floorEntry(timestamp)` to find the greatest stored timestamp not exceeding the requested time. Returning the floor entry directly handles exact matches and earlier values; no entry means the empty string.

This representation also handles timestamps inserted out of order, even though the usual operation sequence is monotonic per key.

## Complexity
`set`: **O(log m)**. `get`: **O(log m)**, where `m` is the number of timestamps for the key. Storage is **O(total writes)**.

## Edge cases
- Key has never been written.
- Query precedes the first timestamp.
- Query equals a timestamp.
- Query lies between writes.
- A timestamp is overwritten.

The [Java implementation](Solution.java) is checked with out-of-order writes and floor-boundary lookups.
