import java.util.*;

public class Faculty
 {
     static String empid;
     static String name;
   public static void main(String args[])
   {
    Faculty ob1=new Faculty();
    Faculty ob2=new Faculty();
    Scanner sc=new Scanner(System.in);
    getdetails();
    empid=sc.nextLine();
    ob1.empid=empid;
    name=sc.nextLine();
    ob1.name=name;
    showdetails();
   }
   public static void getdetails()
   {
    System.out.println("Enter your empid");
    
    System.out.println("Enter the name of employee");
    
   }
   public static void showdetails()
   {
    System.out.println("YOUR empid is"+empid);
    System.out.println("Your name is="+name);

   }
    
}
