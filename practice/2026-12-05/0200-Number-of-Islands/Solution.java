class Solution {
    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }

        int rows = grid.length;
        int columns = grid[0].length;
        int[] stack = new int[rows * columns];
        int islands = 0;
        int[] rowOffset = {-1, 1, 0, 0};
        int[] columnOffset = {0, 0, -1, 1};

        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (grid[row][column] != '1') {
                    continue;
                }

                islands++;
                int top = 0;
                grid[row][column] = '0';
                stack[top++] = row * columns + column;

                while (top > 0) {
                    int cell = stack[--top];
                    int currentRow = cell / columns;
                    int currentColumn = cell % columns;

                    for (int direction = 0; direction < 4; direction++) {
                        int nextRow = currentRow + rowOffset[direction];
                        int nextColumn = currentColumn + columnOffset[direction];
                        if (nextRow < 0 || nextRow >= rows
                                || nextColumn < 0 || nextColumn >= columns
                                || grid[nextRow][nextColumn] != '1') {
                            continue;
                        }

                        grid[nextRow][nextColumn] = '0';
                        stack[top++] = nextRow * columns + nextColumn;
                    }
                }
            }
        }

        return islands;
    }
}
