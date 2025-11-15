import java.util.*;
public class Chainmarketing
{
   public static void main(String[] args) {
    
    Scanner sc=new Scanner(System.in);
    String s=sc.nextLine();
    s = s.trim();
    String o = sc.nextLine();
    String w="";
    int c=0;
    String [] name=new String[100];
    int k=0;
    if (o.equalsIgnoreCase("N")) {
        System.out.println("Total Members:"+"1");
        System.out.println("Commision Details");
        System.out.println(s+":"+(int)(0.05*5000)+" INR");
    }
    else if(o.equalsIgnoreCase("Y"))
    {
        String child=sc.nextLine();
        child=child.trim();
        for(int i=0;i<child.length();i++)
        {
            if(child.charAt(i)!=',')
            {
                char ch=child.charAt(i);
                w=w+ch;
            }
            else{
                name[k]=w.trim();
                k++;
                c++;
                w="";
            }
           
        }
         if(w!=null)
            {
                name[k]=w.trim();
                c++;
            }
        System.out.println("Total members:"+(c+1));
        System.out.println("Commision Details");
        System.out.println(s+":"+(int)((c*0.10)*5000)+" INR");
        for(int i=0;i<c;i++)
        {
            System.out.println(name[i]+":"+(int)(0.05*5000)+" INR");
        }
    }
    else
    {
        System.out.println("INVALID INPUT");
    }
   sc.close();
}
}