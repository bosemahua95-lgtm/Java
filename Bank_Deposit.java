import java.util.*;
public class Bank_Deposit {
    public static void main(String args[])
    {
        Scanner in = new Scanner(System.in);
        double p,a,r;
        int n, ch;

        System.out.println("****MENU****");
        System.out.println("1. TERM DEPOSIT");
        System.out.println("2. RECURRING DEPOSIT");
        System.out.print("Enter your choice\t");
        ch =in.nextInt();

        switch (ch) {
            case 1:
                System.out.print("Enter your Principal Amount");
                p=in.nextDouble();
                System.out.print("Enter the Rate of Interest");
                r=in.nextDouble();
                System.out.print("Enter the time in years");
                n=in.nextInt();

                a=p*Math.pow((1+r/100.0), n);
                System.out.println("The Maturity Amount ="+a);
                break;

            case 2:
                System.out.print("Enter your Principal Amount");
                p=in.nextDouble();
                System.out.print("Enter the Rate of Interest");
                r=in.nextDouble();
                System.out.print("Enter the time in years");
                n=in.nextInt();

                a = p*n +((n*(n+1))/2.0) *r/100.0 * 1.0/12.0;
                System.out.println("Maturity Amount ="+a);
                break;

            default:
                System.out.println("WRONG KEY ENTERED !!");
                break;
        }
        in.close();
    }
}
