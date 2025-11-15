import java.util.*;
public class arrays1 
{
    public static void main(String args[])
    {
    System.out.println("Hello");
    System.out.println("world");
    Scanner sc = new Scanner(System.in);
     int a[]=new int[10];
     int i;
     System.out.println("Enter 10 numbers into the array");
     for(i=0;i<10;i++)
     {
        a[i]=sc.nextInt();
     }
     System.out.print("Enter the no. to be searched into the array");
     int n;
     n=sc.nextInt();
     int m=search(n,a);
     if(m!=0)
     {
     System.out.println("The position of the identified number is"+m);
     }
     else
     System.out.print("The no. is not found");   
}
public static int search(int n,int a[])
{
    int i;
    for(i=0;i<10;i++)
    {
        if(a[i]==n)
        {
            return i;
        }
    }
        return 0;
}
}