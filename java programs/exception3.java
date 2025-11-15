import java.util.Scanner;

class HrsException extends Exception {
    public HrsException(String message) {
        super(message);
    }
}

class MinException extends Exception {
    public MinException(String message) {
        super(message);
    }
}

class SecException extends Exception {
    public SecException(String message) {
        super(message);
    }
}

class Time {
     int h;
     int m;
     int s;

    public void setTime(int h, int m, int s) throws HrsException, MinException, SecException {
        if (h<0||h>24)
            throw new HrsException("InvalidHourException: hour is not between 0 and 24");
        if (m<0||m>60)
            throw new MinException("InvalidMinuteException: minute is not between 0 and 60");
        if (s<0||s>60)
            throw new SecException("InvalidSecondException: second is not between 0 and 60");

        this.h=h;
        this.m=m;
        this.s=s ;
    }

    public String getTime()
    {
        return h + ":" + m + ":" + s;
    }
}

public class exception3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Time time = new Time();

        try {
            System.out.print("Enter hours: ");
            int hours=sc.nextInt();
            System.out.print("Enter minutes: ");
            int minutes=sc.nextInt();
            System.out.print("Enter seconds: ");
            int seconds=sc.nextInt();

            time.setTime(hours, minutes, seconds);
            System.out.println("Correct Time-> " + time.getTime());
        } catch (HrsException | MinException | SecException e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
