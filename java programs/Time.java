class HrsException extends Exception
{
    HrsException(String message)
    {
        super(message);

    }

}

class MinException extends Exception{
    MinException(String message)
    {
        super(message);
    }
}

class SecException extends Exception{
    SecException(String message)
    {
        super(message);
    }
}

public class Time
{

    int h;
    int min;
    int sec;
    public Time(int h,int min,int sec)throws HrsException,MinException,SecException
    {
        
        this.h=h;
        this.min=min;
        this.sec=sec;
        validateTime(h,min,sec);

    }
    
        
    void validateTime(int h,int min,int s)throws HrsException,MinException,SecException
    {
        if(h<0 || h>24)
        {
            throw new HrsException("Hours must be between 0 and 24 (inclusive).");
        }
        if(min<0 || min >60)
        {
           throw new MinException("Minutes must be between 0 and 60");
        }
        if(sec<0 || sec>60)
        {
            throw new SecException("Seconds must be between 0 and 60");
        }
        }
    }
    
    
    

