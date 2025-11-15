import java.util.*;
class obcount{
    int a;
    static int obCount = 0;
    public obcount()
    {
        obCount++;
    }  
    
}
public class staticob
{

    public static void main(String[] args) {
        obcount obj1 = new obcount();
        obcount obj2 = new obcount();
        obcount obj3 = new obcount();

        // Getting the object count using the static method
 
        System.out.println("Number of objects created: " + obcount.obCount);
    }
    
}
