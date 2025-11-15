import java.util.*;
public class array2d 
{
public static void main(String args[])
{
    Scanner sc=new Scanner(System.in);
    int r;
    int c;
    System.out.println("Enter the no of rows");
    r=sc.nextInt();
    System.out.print("Enter the no. of columns=");
    c=sc.nextInt();
    int a[][]=new int[r][c];
    int i,j;
    System.out.println("Enter the values");
    for(i=0;i<r;i++)
    {
        for(j=0;j<c;j++)
        {
            a[i][j]=sc.nextInt();
        }
    }
    System.out.println("THE ARRAY=");
    for(i=0;i<r;i++)
    {
        for(j=0;j<c;j++)
        {
            System.out.print(a[i][j]+" ");
        }
        System.err.println();
    }
    System.err.println("Your array in spiral order is=");
    System.out.print(a[0][0]);
    int k,l,m;
    double x=Math.ceil((int)r/2);
    for(i=0;i<=x;i++)
    {
        for(j=i++;j<c--;j++)
        {
            System.out.print(a[i][j]);
        }
        for(k=i+1;k<r;k++)
        {
            System.out.print(a[k][j]);
        }
        for(l=j;l>=0;l--)
        {
            System.out.print(a[k][j]);
        }
        for(m=k-1;m>0;m--)
        {
            System.out.print(a[m][0]);
        }
        
    }
}
    
}
