
public class FirstRepeating {

    public static void main(String[] args) {

        int[] arr = {4, 7, 2, 7, 9, 2, 5};

        boolean found = false;

        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < i; j++) {

                if (arr[i] == arr[j]) {

                    System.out.println("First Repeat Found: "
                            + arr[i] + " (at Position " + (i + 1) + ")");

                    found = true;
                    break;
                }
            }

            if (found) {
                break;
            }
        }

        if (!found) {
            System.out.println("No Repeating Element Found");
        }
    }
}
