# 304. Range Sum Query 2D — Immutable

[Official problem](https://leetcode.com/problems/range-sum-query-2d-immutable/) · **Medium**

## Pattern
Two-dimensional prefix sums.

## Approach
Build a padded prefix matrix where each cell stores the sum of the rectangle from the origin through that cell. Padding creates a zero row and column, so every query uses the same inclusion-exclusion expression without special cases at row or column zero.

A rectangle sum is total bottom-right prefix, minus the area above it, minus the area to its left, plus the overlap removed twice.

## Complexity
Construction: **O(rows × columns)** time and space. Each `sumRegion` query: **O(1)**.

## Edge cases
- Query touches the first row or first column.
- Query is a single cell.
- Query covers the full matrix.

The [Java solution](Solution.java) is checked against direct nested-loop summation on multiple rectangles.
