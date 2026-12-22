
import java.util.Scanner;

public class armstrong{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 3; i++) {

            System.out.print("Enter a 3-digit number: ");
            int number = sc.nextInt();

            int original = number;
            int sum = 0;

            while (number > 0) {

                int digit = number % 10;

                sum = sum + (digit * digit * digit);

                number = number / 10;
            }

            if (sum == original) {
                System.out.println(original + " -> Special Match");
            } else {
                System.out.println(original + " -> Regular");
            }
        }

        sc.close();
    }
}
