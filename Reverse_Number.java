import java.util.*;
public class Reverse_Number {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int rev=0,digit,n;
        System.out.println("\t Reversing a Two-digit number");
        System.out.print("Enter a two-digit number");
        n=in.nextInt();

        if(n<10 || n>99)
        {
            System.out.println("Pls enter a number of two-digit");
        }
        else
        {
                while (n!=0)
            {
                digit=n%10;
                rev = rev*10+digit;
                n=n/10;
            }
        }
        System.out.println("The number after Reversing"+rev);
        in.close();
    }
}
