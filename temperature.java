
import java.util.Scanner;

public class temperature {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Measured Temperature: ");
        double celsius = sc.nextDouble();

        double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;

        if (celsius >= 37.5) {
            System.out.println("Status    : Fever Alert");
        } else {
            System.out.println("Status    : Normal Reading");
        }

        System.out.printf("Celsius   : %.2f C%n", celsius);
        System.out.printf("Fahrenheit: %.2f F%n", fahrenheit);

        sc.close();
    }
}
