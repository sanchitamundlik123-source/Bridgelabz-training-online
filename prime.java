
import java.util.Scanner;

public class prime {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter starting number: ");
        int start = sc.nextInt();

        System.out.print("Enter ending number: ");
        int end = sc.nextInt();

        int count = 0;

        System.out.print("Primes (" + start + "-" + end + "): [");

        for (int num = start; num <= end; num++) {

            boolean isPrime = true;

            if (num < 2) {
                isPrime = false;
            }

            for (int j = 2; j < num; j++) {

                if (num % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {

                if (count > 0) {
                    System.out.print(", ");
                }

                System.out.print(num);
                count++;
            }
        }

        System.out.println("] | Count: " + count);

        sc.close();
    }
}

