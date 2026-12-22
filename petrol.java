
import java.util.Scanner;

public class petrol {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total distance (km): ");
        double distance = sc.nextDouble();

        System.out.print("Enter car mileage (km/L): ");
        double mileage = sc.nextDouble();

        System.out.print("Enter petrol price per litre: ");
        double petrolPrice = sc.nextDouble();

        System.out.print("Enter number of friends: ");
        int friends = sc.nextInt();

        if (distance < 0 || mileage <= 0 ||
            petrolPrice < 0 || friends <= 0) {

            System.out.println("Invalid Input!");
            sc.close();
            return;
        }

        double fuelNeeded = distance / mileage;

        double totalCost = fuelNeeded * petrolPrice;

        double sharePerHead = totalCost / friends;

        System.out.printf("Fuel Needed    : %.2f L%n", fuelNeeded);

        System.out.printf("Total Fuel Cost: Rs %.2f%n", totalCost);

        System.out.printf("Share Per Head : Rs %.2f%n", sharePerHead);

        sc.close();
    }
}

