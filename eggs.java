import java.util.Scanner;

public class eggs {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Total Eggs Collected: ");
        int totalEggs = sc.nextInt();

        int fullTrays = totalEggs / 12;

        int leftoverEggs = totalEggs % 12;

        System.out.println("Total Eggs    : " + totalEggs);
        System.out.println("Full Trays(12): " + fullTrays);
        System.out.println("Leftover Eggs : " + leftoverEggs);

        sc.close();
    }
}