
import java.util.Scanner;

public class bakery{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of bread loaves: ");
        int loaves = sc.nextInt();

        System.out.print("Enter number of butter buns: ");
        int buns = sc.nextInt();

        if (loaves < 0 || buns < 0) {
            System.out.println("Invalid Quantity!");
            sc.close();
            return;
        }

        double breadTotal = loaves * 40.00;
        double bunTotal = buns * 15.00;
        double bagFee = 5.00;

        double totalPayable = breadTotal + bunTotal + bagFee;

        System.out.printf("Bread Loaves (%d x Rs 40.00): Rs %.2f%n",
                          loaves, breadTotal);

        System.out.printf("Butter Buns (%d x Rs 15.00): Rs %.2f%n",
                          buns, bunTotal);

        System.out.printf("Carry Bag Fee: Rs %.2f%n", bagFee);

        System.out.printf("Total Payable: Rs %.2f%n", totalPayable);

        sc.close();
    }
}

