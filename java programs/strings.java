import java.util.*;
public class strings
{
    public static void main(String args[] )
    {
        Scanner sc = new Scanner(System.in);
        System.err.println("Enter your name 1");
        String name=sc.nextLine();
        name=name.trim();
        System.out.println(name.length());
        name=name.toUpperCase();
        System.out.println(name);
        System.out.println("Enter your name 2");
        String name2=sc.nextLine();
        name2=name2.trim();
        System.out.println(name2.length());
        name2=name2.toUpperCase();
        System.out.println(name2);
          int i,f=0;
          String w=" ";
        for(i=0;i<name.length();i++)
        {
            w=w+name.charAt(i);
            
        }
        w=w.trim();
        for(i=0;i<name2.length();i++)
        {
            if(w.charAt(i)!=name2.charAt(i))
            {
            f=1;
            break;
            }
        }
    if(f==0)
    System.out.println("The names are same");
    else
    System.out.println("The names are not same");
    
}
}
