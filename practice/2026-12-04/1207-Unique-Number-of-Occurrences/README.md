# 1207. Unique Number of Occurrences

[Official problem](https://leetcode.com/problems/unique-number-of-occurrences/) · **Easy**

## Pattern
Frequency map followed by uniqueness validation.

## Approach
Count the occurrences of every distinct value. Insert each frequency into a set; if a frequency is already present, two values share the same occurrence count and the answer is false.

## Complexity
**O(n) expected time** and **O(n) space**.

## Edge cases
- Every value appears once.
- One value appears many times.
- Two distinct values have equal frequencies.
- Negative values.

The [Java solution](Solution.java) is checked against the examples and repeated-frequency boundaries.
