// 1. Six-Month Electricity Average and Peak-Month Audit
public class question1 {

    public static void main(String[] args) {
        int[] units = {180, 220, 195, 310, 275, 200};
        int sum=0;
        int max= units[0];
        int month = 1;
        for (int i = 0; i < 6; i++) {

            sum = sum + units[i];

            if (units[i] > max) {
                max = units[i];
                month = i + 1;
            }
        }
         double avg = sum / 6.0;

        // Count above average months
        int count = 0;

        for (int i = 0; i < 6; i++) {
            if (units[i] > avg) {
                count++;
            }
        }

        System.out.println("Average: " + avg);
        System.out.println("Peak month :" + month);
        System.out.println("peak usage :" + max);
        System.out.println("Above average :" + count);

    }
}

    
