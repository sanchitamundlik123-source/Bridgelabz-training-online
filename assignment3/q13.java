
import java.util.Scanner;

public class q13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number > 0) {
            long formulaSum = (long) number * (number + 1) / 2;
            long forSum = 0;

            for (int i = 1; i <= number; i++) {
                forSum = forSum + i;
            }

            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using for loop: " + forSum);

            if (formulaSum == forSum) {
                System.out.println("Both results are correct.");
            } else {
                System.out.println("Both results are not equal.");
            }
        } else {
            System.out.println("The number is not a natural number.");
        }
    }
}

