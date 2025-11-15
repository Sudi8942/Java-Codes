import java.util.*;
public class Rectangle
 {
    public static int len=0;
    public static int br=0;
    public static void main(String args[])
    {
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter the length of the rectangle");
      len=sc.nextInt();
      System.out.println("Enter the breadth of the rectangle");
      br=sc.nextInt();
      Rectanglee ob1=new Rectanglee();
      Circle ob2=new Circle();
      ob1.arrect(len,br);
      System.out.println("Enter the radius");
      int rad;
      rad=sc.nextInt();
      ob2.arcir(rad);

    }
}
    class Rectanglee
    {
    public void arrect(int len,int br)
    {
        System.out.println("The area of rectangle"+(int)len*br);

    }
}

 class Circle
 {
    public static int rad;

    public void arcir(int rad)
    {
        System.out.println("The area of circle"+(double)3.14*rad*rad);
    } 

 } 
