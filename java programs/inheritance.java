import java.util.*;
public class inheritance {//Inheritance in Java
    // is the method to create a hierarchy between classes by inheriting from other classes.
   public static void main(String args[])
   {
    Triangle ob=new Triangle();
    ob.length=23;
    ob.height=12;
    ob.area(ob.length,ob.height);
   }  
   public void area()
    {
        System.out.println("Displays the area");
    }
}
class Triangle extends inheritance
{
    int length;
    int height;
    public void area(int length,int height)
    {
       System.out.println(1/2*(length*height));
    }
}//single level inheritance
class eqtriangle extends Triangle
{
    public void area(int length,int height)
    {
        System.out.println(1/2*length*height);
    }
}//multi level inheritance
class circle extends inheritance//heirarchial inheritance
{
    public void area(int r)
    {
        System.out.println(Math.PI*r*r);
    }

}

