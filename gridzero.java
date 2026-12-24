class gridzero {

    public static void main(String[] args) {

        int[][] grid = {
            {1, 1, 1},
            {1, 0, 1},
            {1, 1, 1}
        };

        boolean[] row = new boolean[3];
        boolean[] col = new boolean[3];

        // First pass: Find original zeros
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (grid[i][j] == 0) {
                    row[i] = true;
                    col[j] = true;
                }
            }
        }

        // Second pass: Make rows and columns zero
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (row[i] || col[j]) {
                    grid[i][j] = 0;
                }
            }
        }

        // Print updated matrix
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }
}