import java.util.*;
public class electricitybill {
    public static void main(String[] args)
    {
    Scanner sc=new Scanner(System.in);
    int eb;
    double ch=0.0;
    System.out.println("Enter electricity bill");
    eb=sc.nextInt();
    if(eb>0 && eb<=50)
    {
        ch=(double)0.50*eb;
    }
    else if(eb>50 && eb<=150)
    {
        ch=(double)0.50*50+0.75*(eb-100);
    }
    else if(eb>150 && eb<=250)
    {
        ch=(double)0.50*50+0.75*100+1.20*(eb-150);
    }
    else if(eb>250)
    {
        ch=(double)0.50*50+0.75*100+1.20*100+1.50*(eb-250);
    }
    if(ch>0)
    {
        ch=(double)ch+ch*0.2;
    }
    System.out.println("Electric bill charge="+ch);
    
}
}

