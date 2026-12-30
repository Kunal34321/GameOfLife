
public class GameEngine {

    public static boolean[][] nextGeneration(boolean[][] current) {

        int rows = current.length;
        int cols = current[0].length;

        boolean[][] next = new boolean[rows][cols];

        for (int row = 0; row < rows; row++) {

            for (int col = 0; col < cols; col++) {

                int neighbours = countNeighbours(current, row, col);

                if (current[row][col]) {

                    // Living cell
                    next[row][col] =
                        neighbours == 2 || neighbours == 3;

                } else {

                    // Dead cell
                    next[row][col] = neighbours == 3;

                }
            }
        }

        return next;
    }

    private static int countNeighbours(
        boolean[][] cells, int row, int col
    ) {

        int count = 0;

        for (int r = -1; r <= 1; r++) {

            for (int c = -1; c <= 1; c++) {

                if (r == 0 && c == 0) {
                    continue;
                }

                int newRow = row + r;
                int newCol = col + c;

                if (newRow >= 0 &&
                    newRow < cells.length &&
                    newCol >= 0 &&
                    newCol < cells[0].length) {

                    if (cells[newRow][newCol]) {
                        count++;
                    }
                }
            }
        }

        return count;
    }
}
