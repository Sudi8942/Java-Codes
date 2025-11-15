import java.util.*;
public class string2 
{
    public static void main(String[] args)
     {
StringBuilder sc=new StringBuilder("Dipayan");
System.out.println(sc.charAt(0));
sc.setCharAt(0,'P');
System.out.println("modified name"+sc);
sc.insert(2,'k');
System.out.println(sc);
sc.delete(2, 3);
System.out.println(sc);
sc.append(" Kundu");
System.err.println(sc);
int i;
for(i=0;i<sc.length()/2;i++)
{
  int front=i;
  int back=sc.length()-i-1;
  sc.setCharAt(front,sc.charAt(back));
  sc.setCharAt(back,sc.charAt(front));

}
System.out.println("The reversed string in String builder is="+sc);
    
}
}