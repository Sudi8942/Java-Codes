class mythr extends Thread
{
    public mythr(String name)
    { 
        super(name);

    }
    public void run()
    { 
        int i=10;
        System.out.println("Thank you!");

    }
}
    public class threadp {
    public static void main(String args[])
    {
      mythr t1= new mythr("Dipayan");
      mythr t2=new mythr("Joy");
      t1.start();
      t2.start();
      System.out.println("The id of thread t1 is"+t1.getId());
      System.out.println("The name of thread t1 is"+t1.getName());
    }
    
}