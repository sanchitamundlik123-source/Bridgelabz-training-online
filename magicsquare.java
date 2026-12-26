
public class magicsquare {

    public static void main(String[] args) {

        int[][] grid = {
            {8, 1, 6},
            {3, 5, 7},
            {4, 9, 2}
        };

        int target = 0;
        boolean isMagic = true;

        // Calculate first row sum
        for (int j = 0; j < 3; j++) {
            target = target + grid[0][j];
        }

        // Check all rows
        for (int i = 0; i < 3; i++) {

            int sum = 0;

            for (int j = 0; j < 3; j++) {
                sum = sum + grid[i][j];
            }

            if (sum != target) {
                isMagic = false;
                break;
            }
        }

        // Check all columns
        if (isMagic) {

            for (int j = 0; j < 3; j++) {

                int sum = 0;

                for (int i = 0; i < 3; i++) {
                    sum = sum + grid[i][j];
                }

                if (sum != target) {
                    isMagic = false;
                    break;
                }
            }
        }

        // Check first diagonal
        if (isMagic) {

            int sum = 0;

            for (int i = 0; i < 3; i++) {
                sum = sum + grid[i][i];
            }

            if (sum != target) {
                isMagic = false;
            }
        }

        // Check second diagonal
        if (isMagic) {

            int sum = 0;

            for (int i = 0; i < 3; i++) {
                sum = sum + grid[i][2 - i];
            }

            if (sum != target) {
                isMagic = false;
            }
        }

        if (isMagic) {
            System.out.println("Magic Square Check: Valid (Target Sum: " + target + ")");
        } else {
            System.out.println("Not Magic");
        }
    }
}

