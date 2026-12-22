
import java.util.Scanner;

public class transportation {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter Zone (N/S/E/W): ");
        char zone = sc.next().charAt(0);

        System.out.print("Enter Weight in kg: ");
        double weight = sc.nextDouble();

        System.out.print("Is cargo hazardous? (true/false): ");
        boolean hazardous = sc.nextBoolean();

        System.out.print("Is priority service required? (true/false): ");
        boolean priority = sc.nextBoolean();

        double rate = 0;
        double baseCharge;
        double totalCharge;

        // Step 1: Select zone rate
        if (zone == 'N') {
            rate = 12;
        }
        else if (zone == 'S') {
            rate = 15;
        }
        else if (zone == 'E') {
            rate = 18;
        }
        else if (zone == 'W') {
            rate = 14;
        }
        else {
            System.out.println("Invalid Zone!");
            sc.close();
            return;
        }

        // Step 2: Calculate base charge
        baseCharge = weight * rate;
        totalCharge = baseCharge;

        // Step 3: Check weight condition
        if (weight > 50) {
            totalCharge = totalCharge + (baseCharge * 0.10);
        }

        // Step 4: Check hazardous condition
        if (hazardous == true) {
            totalCharge = totalCharge + 500;
        }

        // Step 5: Check priority condition
        if (priority == true) {
            totalCharge = totalCharge * 1.25;
        }

        // Step 6: Display result
        System.out.println("Base Charge: " + baseCharge);
        System.out.println("Final Freight Charge: " + totalCharge);

        sc.close();
    }
}
