import java.util.*;

public class exception2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the dividend: ");
        int d= sc.nextInt();

        System.out.print("Enter the divisor: ");
        int dv= sc.nextInt();

        try
        {
            int r= divide(d,dv);
            System.out.println("Result of division: "+r);
        } 
        catch (ArithmeticException e)
        {
            System.out.println("ArithmeticException" + e.getMessage());
        }
         finally 
        {
            System.out.println("Finally block executed.");
            
        }
    }

    public static int divide(int dv, int d) {
        return dv/d;
    }
}