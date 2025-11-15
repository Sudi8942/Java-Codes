import java.util.*;
public class m1 {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the name of thread 1");
        String threadnm=sc.nextLine();
        System.out.println("Enter the lower range of the counter");
        int lr=sc.nextInt();
        System.out.println("Enter the upper range of counter");
        int ur=sc.nextInt();
        CounterThread Thread =new CounterThread(threadnm,lr,ur);
        Thread.start();
    }
        
   }
   class CounterThread extends Thread{
    String threadnm;
    int lr;
    int ur;
    public CounterThread(String threadnm,int lr,int ur)

    {
        this.threadnm=threadnm;
        this.lr=lr;
        this.ur=ur;

    }
    public void run()
    {
        System.out.println("The name of the thread="+threadnm);
        for(int i=lr;i<=ur;i++)
        {
            System.out.println("Counter"+i);
            try{
                Thread.sleep(5);
            }
            catch(InterruptedException e)
            {
                e.printStackTrace();
            }
        }
    }
}

    
