import java.util.*;
public class Neon_Number
{
    public static void main(String args[])
    {
        Scanner in = new Scanner(System.in);
        int t, num, digit,square=0, sum=0;
        System.out.print("Enter a Number");
        num = in.nextInt();
        
        t=num;
        square= num*num;
        while(num!=0)
        {
          digit = square%10;
          sum += digit;
          square = square / 10;
        }
        String ans = (t==sum)?"Neon Number":"Not a Neon Number";
        System.out.println(ans);
        in.close();
    }
}