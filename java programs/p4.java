import java.util.*;
public class p4
 {
    public static int len;
    public static int br;
    public static int side;
    public static int rad;
    public static void main(String args[])
    {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the length of the rectangle");
    len=sc.nextInt();
    System.out.println("Enter the breadth of the rectangle");
    br=sc.nextInt();

    Rectangle ob1=new Rectangle();
    Circle ob2=new Circle();
    ob1.arrec(len,br);
    ob1.perrec(len,br);
    System.out.println("Enter the radius");
    int rad;
    rad=sc.nextInt();
    ob2.arcir(rad);
    ob2.prcir(rad);
    System.out.println("Enter the side of the square");
    side=sc.nextInt();
    Square ob3=new Square();
    ob3.arsq(side);
    ob3.prsq(side);
}
 }
class Rectangle 
{
    int len;
    int br;
    public void arrec(int len,int br)
    {
        System.out.println("The area pf rectangle is="+len*br);
    }
    public void perrec(int len,int br)
    {
        System.out.println("The perimeter of the rectangle is="+2*(len+br));
    }
}
class Square
{
    int side;
    public void arsq(int side)
    {
        System.out.println("The area of square="+side*side);
    }
    public void prsq(int side)
    {
        System.out.println("The perimeter of Square="+4*side);
    }
}
class Circle
 {
     int rad;

    public void arcir(int rad)
    {
        System.out.println("The area of circle"+(double)Math.PI*rad*rad);
    } 
    public void prcir(int rad)
    {
        System.out.println("The  circumference of circle"+2*3.14*rad);
    }

 } 