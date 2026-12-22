
import java.util.Scanner;

public class loanapproval {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Credit Score (0-900): ");
        int creditScore = sc.nextInt();

        System.out.print("Enter Annual Income: ");
        double annualIncome = sc.nextDouble();

        System.out.print("Enter Debt Ratio (%): ");
        double debtRatio = sc.nextDouble();

        String decision;

        if (creditScore < 0 || creditScore > 900 ||
            annualIncome < 0 || debtRatio < 0 || debtRatio > 100) {

            System.out.println("Invalid Input!");
            sc.close();
            return;
        }

        if (creditScore < 600) {

            decision = "Rejected";

        }
        else if (creditScore >= 750 && debtRatio <= 40) {

            decision = "Approved (Prime 9.0%)";

        }
        else if (creditScore >= 600 && creditScore <= 749 &&
                 debtRatio <= 35 && annualIncome >= 400000) {

            decision = "Approved (Standard 11.5%)";

        }
        else {

            decision = "Manual Review";

        }

        System.out.println("Loan Decision: " + decision);

        sc.close();
    }
}
