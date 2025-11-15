import java.util.*;

public class ManeuveringCaveRecursive {

    // Recursive function to count paths
    static int countPaths(int i, int j, int m, int n) {
        // Base case: reached destination
        if (i == m && j == n) {
            return 1;
        }

        // Out of bounds
        if (i > m || j > n) {
            return 0;
        }

        // Move down
        int downPaths = countPaths(i + 1, j, m, n);

        // Move right
        int rightPaths = countPaths(i, j + 1, m, n);

        // Total
        return downPaths + rightPaths;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of test cases: ");
        int t = sc.nextInt();

        while (t-- > 0) {
            System.out.print("Enter grid dimensions (rows cols): ");
            int m = sc.nextInt();
            int n = sc.nextInt();

            int totalPaths = countPaths(1, 1, m, n);
            System.out.println("Total possible paths: " + totalPaths);
        }
        sc.close();
    }
}
