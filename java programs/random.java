import java.util.*;
public class random 
{
    static int n;
    int i;
    random()
    {
        n=i;
    }
    public static void main(String[] args)
     {
        random ob1=new random();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the no. of times you want it to be generated");
        int a=sc.nextInt();
        ob1.n=a;
        for(int i=0;i<n;i++)
        {
          double r=Math.random();
          if(r>0.5)
          {
            System.out.println("Random no. generated is greater than 0.5="+r);
          }
          else if(r<0.5)
          {
            System.out.println("Random no. generated is lesser than 0.5="+r);
          }
        }
        
    }
    
}
