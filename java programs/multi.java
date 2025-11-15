
class mythread1 extends Thread // implements runnable
{
    public void run()
    {
        int i=0;
        while(i<10)
        {
        System.out.println("Thread1 is running");
        i++;
    }
    
}
}
class mythread2 extends Thread
{

   public void run()
   {
    int j=0;
    while(j<10)
    {
        System.out.println("Thread 2 is running");
        j++;
    }

}
}
public class multi
{
    public static void main(String args[])
    {
      mythread1 obj1=new mythread1();
      //Thread a=new Thread(obj1);
      mythread2 obj2=new mythread2();
      //Thread b=new Thread(obj2);
      obj1.start();
      obj2.start();
    }
}


