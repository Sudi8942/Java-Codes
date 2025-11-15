import java.util.Scanner;

public class kthlargestfactor {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n,k;
        int[] a=new int[1000000];
        int b=0;
        System.out.println("Enter the value of N");
        n=sc.nextInt();
        System.out.println("Enter the value of k");
        k=sc.nextInt();
        for(int i=1;i<=n;i++)
        {
            if(n%i==0)
            {
                a[b++]=i;
            }
        }
        System.out.println("K th largest factor="+a[b-k]);
    }
    
}
