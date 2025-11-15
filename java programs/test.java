import java.util.*;
class static1 {
    static int count;
    static1()
    {
        count++;

    }
    static1(int x)
    {
        count++;
    }
    static
    {
        count=0;
    }
    static void display_count()
    {
        System.out.println(count);
    }
    
}
public class test
{

    public static void main(String args[])
    {
        static1 ob=new static1();
        ob.display_count();
        static1 ob2=new static1(5);
        ob.display_count();
        
    }
}
