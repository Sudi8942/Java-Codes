import java.util.*;
 class calculate
 {
    int a;
    int l,b;
    int h;

    public void calc(int a)
    {
        System.out.println("Area of square="+(a*a));
    }
    public void calc(int l,int b)
    {
        System.out.println("Area of rectangle="+(l*b));
    }
    public void calc(int l,int b,int h)
    {
        System.out.println("Volume of cuboid="+(l*b*h));

    }
}
public class overcalc
{
    public static void main(String args[])

{
   calculate ob=new calculate();
   Scanner sc=new Scanner(System.in);
   System.out.println("Enter your choice:1.area of square\n2.area of rectangle\n3.volume of cuboid");
   int ch=sc.nextInt();
   if(ch==1)
   {
    System.out.println("Enter side of the square");
    int s=sc.nextInt();
    ob.a=s;
    ob.calc(ob.a);
   }
   else if(ch==2)
   {
    System.out.println("Enter length and breadth of the rectangle");
    int p=sc.nextInt();
    int q=sc.nextInt();
    ob.l=p;
    ob.b=q;
    ob.calc(ob.l,ob.b);

   }
   else if(ch==3)
   {
    System.out.println("Enter length and breadth and height of the cuboid");
    int m=sc.nextInt();
    int n=sc.nextInt();
    int o=sc.nextInt();
    ob.l=m;
    ob.b=n;
    ob.h=o;
    ob.calc(ob.l,ob.b,ob.h);
   }
   else
   {
    System.out.println("Wrong choice");
   }


}
}
