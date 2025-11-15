import java.util.*;
class oops 
{
    
        String name;
        int age;
        public void printinfo()
        {
            System.out.println(this.name);
            System.out.println(this.age);
        }
        oops()//(String name,int age)||for copy constructors :(oops s2)
        //this.name=name;            ||this.name=s2.name;
        //this.age=age;              ||this.age=s2.age;
        {
            System.out.println("Constructor called");
        }
        //oops(){Create an empty object}
        //{

       // }
}
public class constructors
{
    public static void main(String args[])
    {
    oops s1=new oops();//non parameterized constructors.|| for copy constructors :
    //for parameterized constructors ("Dipayan",19);
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter your name");
    String name=sc.nextLine();
    s1.name=name;
    s1.age=19;
    //oops s2=new oops(s1);
    s1.printinfo();
    }
        }