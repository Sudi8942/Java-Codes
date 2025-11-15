import java.util.Scanner;

class Account {
    protected int accNo;
    protected double balance;

    public void input() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Account Number: ");
        accNo = scanner.nextInt();
        System.out.print("Enter Balance: ");
        balance = scanner.nextDouble();
    }

    public void disp() {
        System.out.println("Account Number: " + accNo);
        System.out.println("Balance: " + balance);
    }
}

class Person extends Account {
    private String name;
    private String aadharNo;

    @Override
    public void input() {
        super.input();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Name: ");
        name = scanner.nextLine();
        System.out.print("Enter Aadhar Number: ");
        aadharNo = scanner.nextLine();
    }

    @Override
    public void disp() {
        super.disp();
        System.out.println("Name: " + name);
        System.out.println("Aadhar Number: " + aadharNo);
    }
}

public class persondetails{
    public static void main(String[] args) {
        Person[] persons = new Person[3];

        for (int i = 0; i < 3; i++) {
            persons[i] = new Person();
            persons[i].input();
        }

        System.out.println("\nDetails of Three Persons:");
        for (Person person : persons) {
            System.out.println("\nPerson Details:");
            person.disp();
            System.out.println("=====================");
        }
    }
}
