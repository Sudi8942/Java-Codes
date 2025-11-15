public class sync {
    public static void main(String args[])
    {
        SharedData d= new SharedData();
        producer p=new producer(d);
        Consumer c=new Consumer(d);
        p.start();
        c.start();
            
        }
    }

    

class SharedData
{
    private int d;
    private boolean w=true;
    public synchronized void  produce(int x)
    { if(w==false)
        {
            try
            {
                wait();
            }
            catch(InterruptedException e)
            {
                System.out.println(e);
            }
            
        }
        
        d=x;
        System.out.println("Produced="+x);
        w=false;
        notify();
    }
    public synchronized int consume()
    {
        if(w==true)
        {
            try
            {
                wait();
            }
            catch(InterruptedException e)
            {
                System.out.println(e);
            }
        w=true;
        notify();
        return d;

    }
    return d;
}
}
class producer extends Thread{
    SharedData data;
    public producer(SharedData data)
    {
        this.data=data;

    }
    public void run()
    {
        for(int i=0;i<=10;i++)
        {
            data.produce(i);
            try{
                Thread.sleep(200);
            }
            catch(InterruptedException e)
            {
                System.out.println(e);
            }
        
        }
    }

}
class Consumer extends Thread{
    SharedData data;
    public Consumer(SharedData data)
    {
        this.data=data;
    }
    public void run()
    {
        for(int i=0;i<=10;i++)
        {
        System.out.println("Consumed value is:"+data.consume());
        try{
            Thread.sleep(200);
        }
        catch(InterruptedException e)
        {
            System.out.println(e);
        }
    }
}
}



