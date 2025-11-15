import java.util.*;

public class MaxSub {

    public static int maxsubarray(int arr[],int n)
    {
        int sum=0,maxsum=Integer.MIN_VALUE;
        int start=0,end=0;
        for(int i=0;i<n;i++)
        {
            sum=sum+arr[i];

            if(sum>maxsum)
            {
                maxsum=sum;
                end=i;
            }
            if(sum<0)
            {
                sum=0;
                start=i+1;
            }
        }
        System.out.print("The substring= ");
        for(int i=start;i<=end;i++)
        {
            System.out.print(arr[i]+" ");
        }
        return maxsum;

    }
    public static void main(String args[])
    {
        int [] arr={-2,-3,4,-1,-2,1,5,-3};
        int maxsum=maxsubarray(arr,8);
        System.out.println("\n"+"Maxsum="+maxsum);

    }
    
}
