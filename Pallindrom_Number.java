import java.util.*;
public class Pallindrom_Number {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t,n=0,digit,Pal=0;

        System.out.println("\t PROGRAM TO FIND PALLINDROM NUMBER");
        System.out.print("Enter any number to check");
        n=in.nextInt();
        t=n;
        if(n==0)
        {
            System.out.println("Enter a number other than zero");
        }
        else
        {
            while (n!=0)
            {
                digit=n%10;
                Pal=Pal*10+digit;
                n=n/10;
            }

            if(t==Pal)
            {
                System.out.println("The number is pallindrome ="+Pal);
            }
            else{
                System.out.println("The number is not Pallindrome"+Pal);
            }
        }
        in.close();
    }
}
