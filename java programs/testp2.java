import java.util.*;

class NameNotCorrectException extends Exception {
    public NameNotCorrectException(String message) {
        super(message);
    }
}

public class testp2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        try {
            validateName(name);
            System.out.println("Name is valid.");
              
        } 
        catch (NameNotCorrectException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

   public static void validateName(String name) throws NameNotCorrectException {
        
    for(int i=0;i<name.length();i++)
    {
        char c=name.charAt(i);
        for(char j='a';j<='z';j++)
        {
            if(c!=j)
            {
                throw new NameNotCorrectException("Name not correct");
            }
        }
            
        }

    }
    
