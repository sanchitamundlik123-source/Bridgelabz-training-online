
import java.util.Scanner;

public class resort {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Room Type (S/D/U): ");
        char room = sc.next().charAt(0);

        System.out.print("Enter Number of Nights: ");
        int nights = sc.nextInt();

        System.out.print("Peak Season? (true/false): ");
        boolean peak = sc.nextBoolean();

        System.out.print("Weekend? (true/false): ");
        boolean weekend = sc.nextBoolean();

        System.out.print("Breakfast? (true/false): ");
        boolean breakfast = sc.nextBoolean();

        double baseRate = 0;

        if (room == 'S') {
            baseRate = 2500;
        } else if (room == 'D') {
            baseRate = 4000;
        } else if (room == 'U') {
            baseRate = 7000;
        }

        if (peak) {
            baseRate = baseRate + (baseRate * 25 / 100);
        }

        if (weekend) {
            baseRate = baseRate + 500;
        }

        if (breakfast) {
            baseRate = baseRate + 350;
        }

        double total = baseRate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", baseRate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, total);

        sc.close();
    }
}
