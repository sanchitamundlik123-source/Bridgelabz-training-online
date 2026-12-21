
public class question3 {

    public static void main(String[] args) {

        int[][] marks = {
            {80, 70, 90},
            {60, 80, 70},
            {100, 90, 80}
        };

        
        for (int i = 0; i < 3; i++) {

            int sum = 0;

            for (int j = 0; j < 3; j++) {
                sum += marks[i][j];
            }

            System.out.println("Student " + (i + 1) + " Average: " + (sum / 3.0));
        }

       
        for (int j = 0; j < 3; j++) {

            int sum = 0;

            for (int i = 0; i < 3; i++) {
                sum += marks[i][j];
            }

            System.out.println("Subject " + (j + 1) + " Average: " + (sum / 3.0));
        }
    }
}
