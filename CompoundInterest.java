import java.util.Scanner;
public class CompoundInterest
{
    public static void main(String args[])
    {
        Scanner in = new Scanner(System.in);
        int p,r,t;
        double CI, a, e;
        System.out.println("\t  \"Calculate Compound Interest\" ");
        System.out.println("Enter the Principal Amount");
        p = in.nextInt();
        System.out.println("Enter the Rate of Interest");
        r = in.nextInt();
        System.out.println("Enter the Time in years");
        t = in.nextInt();
        
        double d1=Math.pow(1+r/100.0, t);
        a= p*d1;
        CI= a-p;

        System.out.println("The Principal ="+p);
        System.out.println("The Amount ="+a);
        System.out.println("The Compound Interest"+CI);

        in.close();
    }
}