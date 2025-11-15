import java.util.*;
public class jagged 
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the length of the outer array");
        int len=sc.nextInt();
        int jagged[][]=new int[len][];
        int i,sum=0,j;
        for(i=0;i<len;i++)
        {
            System.out.println("Enter the size of inner array");
            int s=sc.nextInt();
            jagged[i]=new int[s];
            System.out.println("Enter the elements of inner array");
            for(j=0;j<s;j++)
            {
             jagged[i][j]=sc.nextInt();
            }
        }
        for(i=0;i<len;i++)
        {
            for(j=0;j<jagged.length;j++)
            { 
    
                sum+=jagged[i][j];
                
            }
            System.out.println("The sum of row"+(i+1)+"="+sum);
            System.out.println("The length of row="+(i+1)+"="+j);

        }

       

    }
    
}
