
import java.util.Scanner;

public class calenderdate {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Taking input from user
        System.out.print("Enter day: ");
        int day = sc.nextInt();

        System.out.print("Enter month: ");
        int month = sc.nextInt();

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        int daysInMonth = 0;
        boolean leapYear = false;

        // Checking leap year
        if ((year % 400 == 0) ||
            (year % 4 == 0 && year % 100 != 0)) {

            leapYear = true;
        }

        // Finding number of days in the month
        if (month == 1 || month == 3 || month == 5 ||
            month == 7 || month == 8 || month == 10 ||
            month == 12) {

            daysInMonth = 31;
        }
        else if (month == 4 || month == 6 ||
                 month == 9 || month == 11) {

            daysInMonth = 30;
        }
        else if (month == 2) {

            if (leapYear) {
                daysInMonth = 29;
            }
            else {
                daysInMonth = 28;
            }
        }
        else {
            System.out.println("Invalid Month!");
            sc.close();
            return;
        }

        // Validating the date
        if (day < 1 || day > daysInMonth) {
            System.out.println("Invalid Date!");
            sc.close();
            return;
        }

        // Calculating next date
        if (day < daysInMonth) {

            day = day + 1;

        }
        else {

            day = 1;

            if (month == 12) {

                month = 1;
                year = year + 1;

            }
            else {

                month = month + 1;

            }
        }

        // Displaying next date
        System.out.printf("Next Date: %02d-%02d-%04d%n",
                          day, month, year);

        sc.close();
    }
}
