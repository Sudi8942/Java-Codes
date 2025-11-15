import java.util.*;

public class ChristmasTree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of N: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n+1; i++) {
            
            for (int j = i; j <= n; j++) {
                System.out.print(" ");
            }
            // print stars
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for(int t=1;t<n-1;t++)
        {
        for(int i=1;i<n+1;i++)
        {
            for(int j=i;j<n+1;j++)
            {
                System.out.print(" ");
            }
            for(int k=1;k<=(2*i-1);k++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
     for (int i = 0; i < 2; i++) {
            for (int j = 0; j <= n - 1; j++) {
                System.out.print(" ");
            }
            System.out.println("*");
        }
        sc.close();
    }
}
