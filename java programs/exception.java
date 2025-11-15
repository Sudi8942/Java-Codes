import java.util.*;
public class exception
 {
    public static void main(String args[])
    {
        int i,j;
        i=100;
        j=0;
        try{
            float div=i/j;
        }
       catch(Exception e)
       {
            System.out.println("not running because"+e);
       }

       

    }
    
}
