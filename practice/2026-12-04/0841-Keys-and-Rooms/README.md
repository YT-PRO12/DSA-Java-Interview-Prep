# 841. Keys and Rooms

[Official problem](https://leetcode.com/problems/keys-and-rooms/) · **Medium**

## Pattern
Breadth-first graph traversal.

## Approach
Treat rooms as vertices and keys as directed edges. Room 0 is initially open. Use a queue to visit each newly discovered room once, following every key found in the current room. All rooms are reachable exactly when the visited count equals the total room count.

Mark a room visited when it is enqueued to prevent duplicate work.

## Complexity
**O(V + E) time** and **O(V) space**, where `V` is the number of rooms and `E` is the total number of keys.

## Edge cases
- Every room is reachable.
- A room cannot be reached from room 0.
- Duplicate keys.
- A room contains no keys.

The [Java solution](Solution.java) is checked with reachable, disconnected, and single-room examples.
