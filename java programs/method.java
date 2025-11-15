import java.util.*;//Encapsulation is a fundamental concept in object-oriented programming (OOP) that refers to the bundling of data and methods that operate on that data within a single unit, which is called a class in Java.
public class method
 {
    public static void main(String args[])
    {
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter the no.");
    
      int n=sc.nextInt();
      int f=factorial(n);
      System.out.println("The factorial of the given no. is="+f);

    }
    public static int factorial(int n)
    {
        int i,fact=1;
        if(n<0)
        {
            return 0;
        }
        else
        {
        for(i=1;i<=n;i++)
        {
            fact=fact*i;
        }
        return fact;
    }

    }
    
}
 
