
public class saddle {
    public static void main(String[] args) {

        int[][] arr = {
            {3, 7, 8},
            {9, 11, 13},
            {15, 16, 17}
        };

        int rows = arr.length;
        int cols = arr[0].length;

        boolean found = false;

        for (int i = 0; i < rows; i++) {

            int minCol = 0;

            // Find minimum in the current row
            for (int j = 1; j < cols; j++) {
                if (arr[i][j] < arr[i][minCol]) {
                    minCol = j;
                }
            }

            // Check whether it is maximum in its column
            boolean isMax = true;

            for (int k = 0; k < rows; k++) {
                if (arr[k][minCol] > arr[i][minCol]) {
                    isMax = false;
                    break;
                }
            }

            if (isMax) {
                System.out.println("Saddle Point: " + arr[i][minCol]
                        + " at (Row " + (i + 1)
                        + ", Col " + (minCol + 1) + ")");

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point Found");
        }
    }
}
