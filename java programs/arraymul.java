import java.util.*;
 public class arraymul
 {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the rows");
        int r=sc.nextInt();
        System.out.println("Enter the no. of columns");
        int c=sc.nextInt();
        int a[][]=new int[r][c];
        System.out.println("Enter the rows of the 2nd array");
        int m=sc.nextInt();
        System.out.println("Enter the columns of 2nd array");
        int n=sc.nextInt();
        int b[][]=new int[m][n];
       
        if(r==m && c==n)
        {
            int mul[][]=new int[r][c];
            int res=0;
            System.out.println("Enter the elememts of 1st array");
            for(int i=0;i<r;i++)
            {
                for(int j=0;j<c;j++)
                {
                  a[i][j]=sc.nextInt();
                }
               
            } 
            System.out.println("Enter the elememts of 2nd array");
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                b[i][j]=sc.nextInt();
            }
             
        }
        System.out.println("Your first array");
        for(int i=0;i<r;i++)
    {
        for(int j=0;j<c;j++)
        {
            System.out.print(" "+a[i][j]);
        }
        System.out.println();
    }
       
        System.out.println("Your second array");

        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                System.out.print(" "+b[i][j]);
            }
            System.out.println();
        }
        for(int i=0;i<r;i++) 
        {
            for(int j=0;j<c;j++)
        {       res=0;
               for(int k=0;k<r;k++)
               {
                res+=a[i][j]*b[k][j];
               }
            mul[i][j]=res;
        }        
    }
    System.out.println("Your multiplied array is:");
    for(int i=0;i<r;i++)
    {
        for(int j=0;j<c;j++)
        {
            System.out.print(" "+mul[i][j]);
        }
        System.out.println();
    }
 }
 else{
    System.out.println("Array is not fit for multipliction");
 }
}
 }