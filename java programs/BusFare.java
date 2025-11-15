import java.util.*;

public class BusFare {
    public static void main(String[] args) {
        
    Scanner sc=new Scanner(System.in);
    int [] path={800,600,750,900,1400,1200,1100,1500};
    String[] Busstops={"TH","GA","IC","HA","TE","LU","NI","CA"};
    System.out.print("Enter the Source=");
    String src=sc.nextLine();
    src=src.toUpperCase();
    System.out.print("Enter destination=");
    String dest=sc.nextLine();
    dest=dest.toUpperCase();
    int s=-1,d=-1;
    int fare=0;
    for(int i=0;i<Busstops.length;i++)
    {
        if(src.equals(Busstops[i]))
        {
            s=i;
        }
        if(dest.equals(Busstops[i]))

        {
            d=i;
        }
    }
    if(s==-1 || d==-1)
    {
        System.out.println("Invalid input");
    }
    if(s>d)
    {
        for(int i=s;i<Busstops.length;i++)
        {
            
            fare = fare + path[i];
        }
        for(int i=0;i<d;i++)
        {
             fare=fare+path[i];
        }
    }
    else if(s<d)
    {
        for(int i=s;i<d;i++)
        {
            fare=fare+path[i];
        }

    }
    System.out.println("Estimated fare="+Math.ceil(fare/1000.0)*5);  
    
    }
}
