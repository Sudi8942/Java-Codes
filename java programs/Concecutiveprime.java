import java.util.*;

public class Concecutiveprime {

    public static boolean prime(int n)
    {
        int limit = (int)Math.sqrt(n);
        for (int i = 2; i <= limit; i++)
        {
            if (n % i == 0)
            {
                return false;
            }
        }
        return true;

    }
    
public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
System.out.println("Enter the value of n");
int n=sc.nextInt();
int s=0;int c=0;
List<Integer> Prime=new ArrayList<>();

for(int i=2;i<=n;i++)
{
    if(prime(i)==true)
    {
        Prime.add(i);
    }
}
for( int p:Prime)
{
    s+=p;
    if(prime(s)==true && s<=n && s!=2)
    {
        c++;
    }
}
System.out.println(c);
}
}