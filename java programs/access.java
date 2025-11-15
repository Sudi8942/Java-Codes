import java.util.*;//access modifiers public,private,protected

public class access 
{
    /*private String name;
    private String email;
    private String pass;/* */

    public static void main(String args[])
    {
        account ob1=new account();
        ob1.name="Dipayan";
        ob1.email="kundudipayan353@gmail.com";
        ob1.pass="1234";
        ob1.printinfo();}
    
}
class account
{
public String name;//available to all the classes
protected String email;//available to same package and sublclasses not accesssable to other packages
String pass;//private String pass is not accesible by other classes it is exclusive to its class.

    account()
    {
        System.out.println("constructor called");

    }
    public void printinfo()
    {
        System.out.println(this.name);
        System.out.println(this.email);
        System.out.println(this.pass);
    }

}
