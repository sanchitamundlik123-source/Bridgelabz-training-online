
public class question4 {

    public static void main(String[] args) {

        int[] jerseys = {3, 1, 3, 2, 1, 3, 4};

        boolean[] visited = new boolean[jerseys.length];

        for (int i = 0; i < jerseys.length; i++) {

            if (visited[i] == false) {

                int count = 0;

                for (int j = 0; j < jerseys.length; j++) {

                    if (jerseys[i] == jerseys[j]) {
                        count++;
                        visited[j] = true;
                    }
                }

                System.out.println(jerseys[i] + " -> " + count + " player(s)");
            }
        }
    }
}
