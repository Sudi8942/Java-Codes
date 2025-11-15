import java.util.*;

public class p1 {
    public static void main(String args[])
    {
        int n=5,s=0,i,j;
        for(i=1;i<=n;i++)
        {
            for(j=1;j<=i;j++)
            {
                System.out.print("*");
                
            }
        s=2*(n-1);
       for(j=1;j<=s;j++)
       {
        System.out.println(" ");
       }
       for(j=1;j<=i;j++)
       {
         System.out.print("*");
       }
       System.out.println();
    }
    for(i=n;i>=1;i--)
    {
       for(j=1;j<=i;j++)
       {
        System.out.print("*");
       }
       System.out.println();
    }
}
    
}
