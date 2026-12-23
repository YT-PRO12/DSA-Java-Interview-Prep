# Array and two-pointer invariants

An invariant is a statement that remains true before and after each iteration.
Writing it down makes array algorithms easier to prove and debug.

## Linear scan

For a running maximum, after processing index `i`, the stored value equals
the maximum of the prefix `0..i`. Initialize from the first element when the
input is guaranteed non-empty; otherwise handle the empty case before indexing.

## Two pointers

For a sorted pair-sum problem, maintain `left < right`. If the current sum is
too small, moving `left` rightward is safe because every remaining value at
that left position would be no larger. If the sum is too large, moving
`right` leftward is safe for the symmetric reason.

## Sliding window

At each step, define exactly what the window contains. A fixed-size window
must contain the required number of elements after each adjustment. A variable
window is safe only when the condition supports monotonic shrinking or growing.

## Prefix sums

Define `prefix[i]` as the sum of elements before index `i`. Then the sum of
the half-open range `[left, right)` is `prefix[right] - prefix[left]`.
This convention makes empty prefixes and boundary ranges explicit.

## Mutation review

Before an in-place update, ask whether a value will be overwritten before it
is read. For matrix marking, preserve first-row and first-column state before
using them as marker storage.