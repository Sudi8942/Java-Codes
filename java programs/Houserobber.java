import java.util.*;

public class Houserobber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of houses");
        int n = sc.nextInt();
        int[] house = new int[n];
        System.out.println("Enter the value of each house");
        for (int i = 0; i < n; i++) {
            house[i] = sc.nextInt();
        }

        if (n == 1) {
            System.out.println("Maximum robbery possible = " + house[0]);
            return;
        }

        int Maxrob1 = Maxrobbery(house);   // exclude last
        int Maxrob2 = Maxrobbery2(house);  // exclude first

        System.out.println("Maximum robbery possible = " + Math.max(Maxrob1, Maxrob2));
    }

    // case 1 → exclude last house
    public static int Maxrobbery(int house[]) {
        if (house.length == 1)
            return house[0];
        int n = house.length;
        int[] dp = new int[n];
        dp[0] = house[0];
        dp[1] = Math.max(house[0], house[1]);

        for (int i = 2; i < n - 1; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + house[i]);
        }
        return dp[n - 2];  // since last is excluded
    }

    // case 2 → exclude first house
    public static int Maxrobbery2(int house[]) {
        if (house.length == 1)
            return house[0];
        int n = house.length;
        int[] dp = new int[n];
        dp[1] = house[1];
        dp[2] = Math.max(house[1], house[2]);

        for (int i = 3; i < n; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + house[i]);
        }
        return dp[n - 1];
    }
}
