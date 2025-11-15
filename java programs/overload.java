import java.util.*;
 class oops
{
    String name;
    int age;
  public static void printinfo(String name)
  {
    System.out.println(name);
  }
  public static void printinfo(int age)
  {
    System.out.println(age);
  }
  public static void printinfo(int age,String name)
  {
    System.out.println(age+" "+name);
  }
  oops()
  {
    
  }

}
public class overload
{
    public static void main(String args[])
    {
        oops ob=new oops();
        ob.name="Dipayan";
        ob.age=24;
        ob.printinfo(ob.name);
        ob.printinfo(ob.age);
        ob.printinfo(ob.age,ob.name);

    }

}
