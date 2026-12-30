
public class GameEngineTest {

    public static void main(String[] args) {

        testSingleCell();
        testBlock();
        testBlinker();

        System.out.println("\nAll tests completed!");
    }

    // Test 1: A lonely cell should die
    public static void testSingleCell() {

        boolean[][] board = {
            {false, false, false},
            {false, true, false},
            {false, false, false}
        };

        boolean[][] result =
            GameEngine.nextGeneration(board);

        if (!result[1][1]) {
            System.out.println("PASS: Single cell dies");
        } else {
            System.out.println("FAIL: Single cell dies");
        }
    }

    // Test 2: A 2x2 block should remain stable
    public static void testBlock() {

        boolean[][] board = {
            {true, true},
            {true, true}
        };

        boolean[][] result =
            GameEngine.nextGeneration(board);

        boolean passed = true;

        for (int r = 0; r < 2; r++) {
            for (int c = 0; c < 2; c++) {
                if (!result[r][c]) {
                    passed = false;
                }
            }
        }

        System.out.println(
            passed
                ? "PASS: Block remains stable"
                : "FAIL: Block remains stable"
        );
    }

    // Test 3: Blinker should rotate
    public static void testBlinker() {

        boolean[][] board = {
            {false, true, false},
            {false, true, false},
            {false, true, false}
        };

        boolean[][] result =
            GameEngine.nextGeneration(board);

        boolean passed =
            result[1][0] &&
            result[1][1] &&
            result[1][2] &&
            !result[0][1] &&
            !result[2][1];

        System.out.println(
            passed
                ? "PASS: Blinker rotates"
                : "FAIL: Blinker rotates"
        );
    }
}
