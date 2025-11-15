import java.util.*;

public class CountingRock {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int sample,range;

        System.out.println("Enter the number of Samples");
        sample=sc.nextInt();
        System.out.println("Enter the Range");
        range=sc.nextInt();
        System.out.println("Enter the Rock samples");
        ArrayList<Integer> Samples=new ArrayList<>();
        for(int i=0;i<sample;i++)
        {
            int n=sc.nextInt();
            Samples.add(n);
        }
        Collections.sort(Samples);
        for(int i=0;i<range;i++)
        {
        System.out.println("Enter the Range Limits");
        int ll=sc.nextInt();
        int ul=sc.nextInt();
        int count=countofsamples(ul,ll,Samples);
        System.out.println("Number of samples in range: " + count);
        }
        sc.close();
    }
    public static int countofsamples(int ul,int ll,ArrayList<Integer> list)
    {
        int c=0;
        for(int s:list)
        {
            if(s>=ll && s<=ul)
            {
                c++;
            }
        }
        return c;

    }
    
}
