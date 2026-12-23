# Matrix algorithm notes

## Clockwise 90-degree rotation

For an `n × n` matrix, transpose across the main diagonal and reverse every
row. Transposition moves the element at `(row, col)` to `(col, row)`;
reversing rows then maps the transposed columns into clockwise order.

- Transpose only above the diagonal: `col = row + 1 .. n - 1`.
- Swap each pair once; do not swap the diagonal.
- Reverse each row with two pointers.
- The transformation is in-place: `O(n²)` time and `O(1)` auxiliary space.

## Set Matrix Zeroes

To achieve constant auxiliary space, use the first row and first column as
markers. Record separately whether either already contains zero, mark the
remaining cells, apply row and column markers, then clear the first row/column
according to the saved flags.

## Matrix checklist

- Confirm the matrix is square when the operation requires it.
- Consider a 1 × 1 matrix and the smallest valid dimensions.
- Test zeros in the first row and first column.
- Check that each pair is swapped or marked exactly once.
- Distinguish in-place mutation from returning a new matrix.