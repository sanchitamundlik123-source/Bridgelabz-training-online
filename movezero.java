import java.util.Arrays;

public class movezero {

    public static void main(String[] args) {

        int[] arr = {0, 14, 0, 28, 9, 0, 35};

        int index = 0;

        // Step 1: Move non-zero elements to the left
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] != 0) {

                arr[index] = arr[i];

                index++;
            }
        }

        // Step 2: Fill remaining positions with zero
        while (index < arr.length) {

            arr[index] = 0;

            index++;
        }

        System.out.println(Arrays.toString(arr));
    }
}
