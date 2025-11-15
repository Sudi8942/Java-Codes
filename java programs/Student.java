import java.util.*;
public class Student
 {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the roll of students");
        int i;
        int a[]=new int[5];
        int roll;
        roll=sc.nextInt();
        System.out.println("Enter marks of 5 subjects");
        for(i=0;i<5;i++)
        {
            a[i]=sc.nextInt();
        }
        System.out.println("ROLL NO="+roll);
        fullmark(a);
    }
    public static void fullmark(int a[])
    {
        int sum=0;
       for(int i=0;i<5;i++)
       {
          sum=sum+a[i];
       }
       System.out.println("Full marks of 5 subject="+sum);
       
    }
    
}
