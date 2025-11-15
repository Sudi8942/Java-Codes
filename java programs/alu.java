import java.util.*;
public class alu {
    public static void main(String[] args) {
        
          for(int j=0;j<11;j++)
          {
              if(j<4 || j>6)
        {
          System.out.print("*");
        }
        else{
          System.out.print(" ");
        }
    
            }
            System.out.println();
            for(int j=0;j<11;j++)
            { 
                if(j==0 || j==4 || j==6 || j==10)
                System.out.print("*");
                else
                {
                    System.out.print(" ");
                }
            }
            System.out.println();
            for(int j=0;j<11;j++)
            {
                if(j==0 || j==5 || j==10)
                System.out.print("*");
                else
                {
                    System.out.print(" ");
                }
            }
            System.out.println();
            for(int i=0;i<5;i++)
            {
               for(int j=0;j<11;j++)
               {
                if(i==j-1 || i+j==9)
                {
                    System.out.print("*");
                }
                else
                {
                    System.out.print(" ");
                }
               }
               System.out.println();
            }  
            

    }

    
}
