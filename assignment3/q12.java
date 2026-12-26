
import java.util.Scanner;

public class q12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number > 0) {
            long formulaSum = (long) number * (number + 1) / 2;
            long whileSum = 0;
            int i = 1;

            while (i <= number) {
                whileSum = whileSum + i;
                i++;
            }

            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using while loop: " + whileSum);

            if (formulaSum == whileSum) {
                System.out.println("Both results are correct.");
            } else {
                System.out.println("Both results are not equal.");
            }
        } else {
            System.out.println("The number is not a natural number.");
        }
    }
}

