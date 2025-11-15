import java.util.*;
public class pr1
 {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter dimensions of box(length width and height) ");
        int l=sc.nextInt();
        int w=sc.nextInt();
        int t=sc.nextInt();
        box ob1=new box(l, w, t);
        System.out.println("Enter the dimensions of plate(length,width)");
        int l2=sc.nextInt();
        int w2=sc.nextInt();
        plate ob2=new plate(l2,w2);
        System.out.println("Enter the dimensions of woodbox(length,width,height,thickness)");
        int l3=sc.nextInt();
        int w3=sc.nextInt();
        int h3=sc.nextInt();
        int t3=sc.nextInt();
        woodbox ob3=new woodbox(l3,w3,h3,t3);

    }
    
}
class box extends plate
{
    int l,w,h;
    box(int l,int w,int h)
    {
        super(l,w);
        System.out.println("Your dimensions are"+l+" "+w+" "+h);


    }
}
class plate
{
    plate(int l,int w)
    {
       System.out.println("Dimensions are"+l+" "+w);
    }

}
class woodbox extends box
{
    int l,w,h,t;
    public woodbox(int l, int w, int h,int t)
     {
        super(l,w,h);
        
        System.out.println("Dimensions are"+l+" "+w+" "+h+" "+t);
    }

}
class jdk
{
    public static void main(String[] args)
    {
        System.out.println("HII");
    }
}