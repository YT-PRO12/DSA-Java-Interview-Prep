# 649. Dota2 Senate

[Official problem](https://leetcode.com/problems/dota2-senate/) · **Medium**

## Pattern
Two queues with round-index simulation.

## Approach
Store the original positions of Radiant and Dire senators in separate queues. The senator with the smaller index acts first in the current round and bans the opponent. The surviving senator is re-enqueued at index `currentIndex + n`, representing the next round. When one queue empties, the other party wins.

## Complexity
**O(n) time** and **O(n) space**. Each senator is re-enqueued only while their party remains competitive; each round removes one senator permanently.

## Edge cases
- Only one party is present.
- A single senator.
- Alternating parties.
- One senator repeatedly gets the earliest turn.

The [Java solution](Solution.java) is tested against direct next-opponent simulation on small senate strings.
