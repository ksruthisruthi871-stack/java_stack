
public class CelebrityProblem {
    public static void main(String[] args) {

        int[][] a = {
            {0, 1, 1},
            {0, 0, 1},
            {0, 0, 0}
        };

        int n = a.length;

        int i = 0;
        int j = n - 1;

        // Find candidate
        while (i < j) {

            if (a[i][j] == 1) {
                i++;
            }
            else {
                j--;
            }
        }

        int candidate = i;

        boolean celebrity = true;

        // Verify candidate
        for (int k = 0; k < n; k++) {

            if (k != candidate) {

                if (a[candidate][k] == 1 ||
                    a[k][candidate] == 0) {

                    celebrity = false;
                    break;
                }
            }
        }

        if (celebrity) {
            System.out.println("Celebrity = " + candidate);
        }
        else {
            System.out.println("No Celebrity");
        }
    }
}
