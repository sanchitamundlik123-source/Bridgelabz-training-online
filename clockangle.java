
import java.util.Scanner;

public class clockangle {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hour (1-12): ");
        int hour = sc.nextInt();

        System.out.print("Enter minute (0-59): ");
        int minute = sc.nextInt();

        if (hour < 1 || hour > 12 || minute < 0 || minute > 59) {
            System.out.println("Invalid Time!");
            sc.close();
            return;
        }

        double hourAngle = (hour % 12) * 30 + minute * 0.5;

        double minuteAngle = minute * 6;

        double angle = Math.abs(hourAngle - minuteAngle);

        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.println("Smaller Hand Angle: " + angle + " degrees");

        sc.close();
    }
}
