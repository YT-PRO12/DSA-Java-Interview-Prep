# Practice — 4 December 2026

Daily Java additions. Each entry links to a standalone implementation and notes; each solution has a registered regression harness in [the repository test registry](../../tests/cases.json).

## Problem Index

| LeetCode | Problem | Pattern | Java | Notes |
|---:|---|---|---|---|
| 16 | [3Sum Closest](https://leetcode.com/problems/3sum-closest/) | Sorting + two pointers | [Java](0016-3Sum-Closest/Solution.java) | [Notes](0016-3Sum-Closest/README.md) |
| 88 | [Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/) | Two pointers from the end | [Java](0088-Merge-Sorted-Array/Solution.java) | [Notes](0088-Merge-Sorted-Array/README.md) |
| 122 | [Best Time to Buy and Sell Stock II](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/) | Greedy accumulation | [Java](0122-Best-Time-to-Buy-and-Sell-Stock-II/Solution.java) | [Notes](0122-Best-Time-to-Buy-and-Sell-Stock-II/README.md) |
| 167 | [Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) | Opposing two pointers | [Java](0167-Two-Sum-II-Input-Array-Is-Sorted/Solution.java) | [Notes](0167-Two-Sum-II-Input-Array-Is-Sorted/README.md) |
| 189 | [Rotate Array](https://leetcode.com/problems/rotate-array/) | In-place reversal | [Java](0189-Rotate-Array/Solution.java) | [Notes](0189-Rotate-Array/README.md) |
| 304 | [Range Sum Query 2D - Immutable](https://leetcode.com/problems/range-sum-query-2d-immutable/) | 2D prefix sums | [Java](0304-Range-Sum-Query-2D-Immutable/Solution.java) | [Notes](0304-Range-Sum-Query-2D-Immutable/README.md) |
| 455 | [Assign Cookies](https://leetcode.com/problems/assign-cookies/) | Greedy + sorting | [Java](0455-Assign-Cookies/Solution.java) | [Notes](0455-Assign-Cookies/README.md) |
| 509 | [Fibonacci Number](https://leetcode.com/problems/fibonacci-number/) | Iterative dynamic programming | [Java](0509-Fibonacci-Number/Solution.java) | [Notes](0509-Fibonacci-Number/README.md) |
| 649 | [Dota2 Senate](https://leetcode.com/problems/dota2-senate/) | Queue simulation | [Java](0649-Dota2-Senate/Solution.java) | [Notes](0649-Dota2-Senate/README.md) |
| 673 | [Number of Longest Increasing Subsequence](https://leetcode.com/problems/number-of-longest-increasing-subsequence/) | Dynamic programming + counting | [Java](0673-Number-of-Longest-Increasing-Subsequence/Solution.java) | [Notes](0673-Number-of-Longest-Increasing-Subsequence/README.md) |
| 705 | [Design HashSet](https://leetcode.com/problems/design-hashset/) | Direct-address set | [Java](0705-Design-HashSet/Solution.java) | [Notes](0705-Design-HashSet/README.md) |
| 714 | [Best Time to Buy and Sell Stock with Transaction Fee](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-transaction-fee/) | Dynamic programming with cash/hold states | [Java](0714-Best-Time-to-Buy-and-Sell-Stock-with-Transaction-Fee/Solution.java) | [Notes](0714-Best-Time-to-Buy-and-Sell-Stock-with-Transaction-Fee/README.md) |
| 724 | [Find Pivot Index](https://leetcode.com/problems/find-pivot-index/) | Prefix sum | [Java](0724-Find-Pivot-Index/Solution.java) | [Notes](0724-Find-Pivot-Index/README.md) |
| 746 | [Min Cost Climbing Stairs](https://leetcode.com/problems/min-cost-climbing-stairs/) | 1D dynamic programming | [Java](0746-Min-Cost-Climbing-Stairs/Solution.java) | [Notes](0746-Min-Cost-Climbing-Stairs/README.md) |
| 752 | [Open the Lock](https://leetcode.com/problems/open-the-lock/) | Breadth-first search on implicit graph | [Java](0752-Open-the-Lock/Solution.java) | [Notes](0752-Open-the-Lock/README.md) |
| 797 | [All Paths From Source to Target](https://leetcode.com/problems/all-paths-from-source-to-target/) | DFS + backtracking | [Java](0797-All-Paths-From-Source-to-Target/Solution.java) | [Notes](0797-All-Paths-From-Source-to-Target/README.md) |
| 841 | [Keys and Rooms](https://leetcode.com/problems/keys-and-rooms/) | Graph traversal | [Java](0841-Keys-and-Rooms/Solution.java) | [Notes](0841-Keys-and-Rooms/README.md) |
| 846 | [Hand of Straights](https://leetcode.com/problems/hand-of-straights/) | Greedy + ordered frequency map | [Java](0846-Hand-of-Straights/Solution.java) | [Notes](0846-Hand-of-Straights/README.md) |
| 945 | [Minimum Increment to Make Array Unique](https://leetcode.com/problems/minimum-increment-to-make-array-unique/) | Greedy + sorting | [Java](0945-Minimum-Increment-to-Make-Array-Unique/Solution.java) | [Notes](0945-Minimum-Increment-to-Make-Array-Unique/README.md) |
| 981 | [Time Based Key-Value Store](https://leetcode.com/problems/time-based-key-value-store/) | Hash map + ordered timestamp map | [Java](0981-Time-Based-Key-Value-Store/Solution.java) | [Notes](0981-Time-Based-Key-Value-Store/README.md) |
| 1007 | [Minimum Domino Rotations For Equal Row](https://leetcode.com/problems/minimum-domino-rotations-for-equal-row/) | Greedy candidate checking | [Java](1007-Minimum-Domino-Rotations-For-Equal-Row/Solution.java) | [Notes](1007-Minimum-Domino-Rotations-For-Equal-Row/README.md) |
| 1091 | [Shortest Path in Binary Matrix](https://leetcode.com/problems/shortest-path-in-binary-matrix/) | BFS on an 8-direction grid | [Java](1091-Shortest-Path-in-Binary-Matrix/Solution.java) | [Notes](1091-Shortest-Path-in-Binary-Matrix/README.md) |
| 1122 | [Relative Sort Array](https://leetcode.com/problems/relative-sort-array/) | Frequency counting | [Java](1122-Relative-Sort-Array/Solution.java) | [Notes](1122-Relative-Sort-Array/README.md) |
| 1207 | [Unique Number of Occurrences](https://leetcode.com/problems/unique-number-of-occurrences/) | Hash map + hash set | [Java](1207-Unique-Number-of-Occurrences/Solution.java) | [Notes](1207-Unique-Number-of-Occurrences/README.md) |
| 1268 | [Search Suggestions System](https://leetcode.com/problems/search-suggestions-system/) | Sorting + binary search prefix range | [Java](1268-Search-Suggestions-System/Solution.java) | [Notes](1268-Search-Suggestions-System/README.md) |
| 1293 | [Shortest Path in a Grid with Obstacles Elimination](https://leetcode.com/problems/shortest-path-in-a-grid-with-obstacles-elimination/) | BFS with remaining-resource state | [Java](1293-Shortest-Path-in-a-Grid-with-Obstacles-Elimination/Solution.java) | [Notes](1293-Shortest-Path-in-a-Grid-with-Obstacles-Elimination/README.md) |
| 1347 | [Minimum Number of Steps to Make Two Strings Anagram](https://leetcode.com/problems/minimum-number-of-steps-to-make-two-strings-anagram/) | Character frequency difference | [Java](1347-Minimum-Number-of-Steps-to-Make-Two-Strings-Anagram/Solution.java) | [Notes](1347-Minimum-Number-of-Steps-to-Make-Two-Strings-Anagram/README.md) |
| 1358 | [Number of Substrings Containing All Three Characters](https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/) | Variable sliding window | [Java](1358-Number-of-Substrings-Containing-All-Three-Characters/Solution.java) | [Notes](1358-Number-of-Substrings-Containing-All-Three-Characters/README.md) |
| 1679 | [Max Number of K-Sum Pairs](https://leetcode.com/problems/max-number-of-k-sum-pairs/) | Sorting + two pointers | [Java](1679-Max-Number-of-K-Sum-Pairs/Solution.java) | [Notes](1679-Max-Number-of-K-Sum-Pairs/README.md) |
