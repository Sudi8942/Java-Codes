import java.util.*;

public class Collectingcandies {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of test cases");
        int t=sc.nextInt();
        for(int i=0;i<t;i++)
        {
        System.out.println("Enter the number of candy bags in cases"+" "+(i+1)+" ");
        int cb=sc.nextInt();
        int[] a=new int[cb];
        System.out.println("Enter the number of candies in each bag");
        for(int j=0;j<cb;j++)
        {
                a[j]=sc.nextInt();
        }
        Arrays.sort(a);
        for(int c=0;c<cb;c++)
        {
            System.out.print(a[c]+" ");
        }
        int s=0;int ns=0;
        for(int k=0;k<cb;k++)
        {
          if(s==0)
          {
            s+=a[k]+a[k+1];
            ns=s;
          }
          else{
          s=s+a[k];
          ns=ns+s;
          }

        }
        System.out.println("The minimum time="+ns);
    }
}
}

