import java.util.*;
class overload
 {
    int a;
    public overload(int a)
    {
        System.out.println("paramterized");
        System.out.println(a);   
    }
    overload()
    {
        System.out.println("Default");
        this.a=0;
        System.out.println(a);
    }
    
}
public class overloadcon
{
public static void main(String args[])
{
    overload ob=new overload(5);
    overload ob1=new overload(); 

}
}

