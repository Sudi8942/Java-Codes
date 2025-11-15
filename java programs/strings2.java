import java.util.*;
public class strings2
{
    public static void main(String args[])
{
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a string");
    String s=sc.nextLine();
    s=s.trim();
    String w=" ";
    String c=s.toUpperCase();
    for(int i=0;i<s.length();i++)
    {
        while(s.charAt(i)!=' ')
    {
            char ch=s.charAt(i);
            w=w+ch;
    }
    }
String r=" ";
            for(int j=w.length()-1;j>=0;j--)
            {
               r=r+w.charAt(j); 
            }
            System.out.println("The string after reversing is:"+r);
            System.out.println("Enter another string");
            String s2=sc.nextLine();
            int a=s2.compareTo(s);
            System.out.println("The difference between two string is:"+a);
            System.out.println("Enter a string to be inserted");
            String s3=sc.nextLine();
            String s4=s3.concat(s);
            System.out.println("The string after insertion is:"+s4);
            System.out.println("To upper case string:"+s4.toUpperCase());
            System.out.println("The string to lower case:"+s4.toLowerCase());
            System.out.println("Enter a character to be searched into a string");
            char n=sc.next().charAt(0);
            System.out.println("The character is present in:");
            for(int i=0;i<s.length();i++)
            {
                if(s.charAt(i)==n)
                {
                    System.out.println(i);
                }
            }
            if(r==s)
            {
                System.out.println("The string is palindrome");

            }
            else
            {
                System.out.println("Not palindrome");
            }
            System.out.println("The string is not present");
             
       
       
    }
}

    

