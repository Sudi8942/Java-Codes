import java.util.*;

public class Squarefree {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int n=sc.nextInt();
        if(issqaure(n)==true)
        {
            System.out.println("The number is a square free number");

        }
        else{
            System.out.println("The number is not a square free number");
        }
        

    }

    public static boolean issqaure(int n)
    {
        if(n<=0)
        return false;
        if(n==1)
        return true;
        for(int i=2;i<=Math.sqrt(n);i++)
        {
            if(n%(i*i)==0)
            {
             return false;
            }
            
        }
        return true;
    }
    
}
