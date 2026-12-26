
import java.util.ArrayList;
import java.util.Scanner;

public class primefactor {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Number: ");
        int n = sc.nextInt();

        ArrayList<Integer> factors = new ArrayList<>();

        for (int d = 2; d * d <= n; d++) {

            while (n % d == 0) {

                factors.add(d);

                n = n / d;
            }
        }

        if (n > 1) {
            factors.add(n);
        }

        System.out.println("Prime Factors of 360: " + factors);

        sc.close();
    }
}
