# Array practice · 2 January 2027

| Problem | Java | Regression tests |
|---|---|---|
| [18. 4Sum](https://leetcode.com/problems/4sum/) | [FourSum.java](../../00-DSA-Roadmap/06-Two-Pointers/0018-4Sum/FourSum.java) | [Compare with exhaustive search](../../tests/cases/132-0018-4Sum.java) |
| [31. Next Permutation](https://leetcode.com/problems/next-permutation/) | [NextPermutation.java](../../00-DSA-Roadmap/13-Greedy/0031-Next-Permutation/NextPermutation.java) | [Check duplicates and wraparound](../../tests/cases/133-0031-Next-Permutation.java) |

## Why does 4Sum loop over two fixed indices?

**Fixed means unchanged during one two-pointer scan.** In [3Sum](../../00-DSA-Roadmap/06-Two-Pointers/0015-3Sum/ThreeSum.java), choosing one value leaves a pair to find. In 4Sum, choosing two values leaves a pair to find.

Take `[-3, -1, 0, 0, 1, 2, 3]` with target `0`. Each row shows a scan that finds at least one pair.

| Indices `(i, j)` | Fixed values | Sum needed from the pair | Pairs found |
|---|---|---:|---|
| `(0, 1)` | `-3, -1` | 4 | `1, 3` |
| `(0, 2)` | `-3, 0` | 3 | `0, 3` and `1, 2` |
| `(1, 2)` | `-1, 0` | 1 | `0, 1` |

Keeping the first two indices fixed for the entire method would miss three of the four answers. The loops try each distinct starting pair. Each scan starts at `left = j + 1` and `right = n - 1`, so all four indices stay distinct.

In the first row, `0 + 3` is too small even with the largest available value. Advancing `left` discards that zero safely. If the sum is too large even with the smallest available value, decrease `right`. After a match, skip repeats on both sides.

The implementation sorts the input in place and takes **O(n³)** time. Casting the first term to `long` prevents four values of one billion from wrapping to `-294967296` and creating a false match.

## How does Next Permutation make the smallest increase?

Start with `[1, 3, 5, 4, 4]`.

1. The suffix `[5, 4, 4]` is already in non-increasing order. Rearranging it alone cannot increase the array, so the pivot is `3`.
2. Swap the pivot with the rightmost value greater than it. Choosing the last `4` gives `[1, 4, 5, 4, 3]` and keeps the suffix in non-increasing order.
3. Reverse the suffix to get `[1, 4, 3, 4, 5]`. This is the smallest arrangement with the new prefix.

When there is no pivot, reversing the whole array returns the first arrangement. The method runs in **O(n)** time and uses **O(1)** extra space.

## Run the registered tests

From the repository root with Java 17+ and Python 3.10+ installed, run `python scripts/verify_java.py --new-only`.
