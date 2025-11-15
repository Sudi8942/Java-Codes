import java.util.*;

public class propertypainting
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of interior walls");
        int in=sc.nextInt();
        System.out.println("Enter the numeber of exterior walls");
        int ex=sc.nextInt();
        System.out.println("Enter the surface area of interior walls");
        double sin=0,sex=0;
        for(int i=0;i<in;i++)
        {
          double sain=sc.nextDouble();
          sin+=sain;

        }
        System.out.println("Enter the surface area of exterior walls");
        for(int i=0;i<ex;i++)
        {
            double saex=sc.nextDouble();
            sex+=saex;
        }
        System.out.println("The total estimated cost="+((sin*18)+(sex*12)));

    }
}