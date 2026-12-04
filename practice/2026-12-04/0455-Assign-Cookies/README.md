# 455. Assign Cookies

[Official problem](https://leetcode.com/problems/assign-cookies/) · **Easy**

## Pattern
Greedy matching after sorting.

## Approach
Sort child greed factors and cookie sizes independently. Process cookies from smallest to largest. Give the current cookie to the least-greedy child who has not yet been satisfied whenever the cookie is large enough. A smaller cookie cannot help a child with greater greed if it cannot satisfy the current child.

Clone before sorting so the method does not unexpectedly reorder caller-owned arrays.

## Complexity
**O(g log g + s log s)** time and **O(g + s)** space for the defensive copies.

## Edge cases
- No children or no cookies.
- Every cookie is too small.
- More cookies than children.
- Duplicate greed factors and cookie sizes.

The [Java solution](Solution.java) is compared with exhaustive assignment on small generated instances.
