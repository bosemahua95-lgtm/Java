import java.util.*;
public class Special_Digit
{
    public static void main(String arsgs[])
    {
        Scanner in = new Scanner(System.in);
        int num, d, tens, ones, sum=0; 
        int prod = 1, totdigit;
        System.out.print("Enter a 2 digit number");
        num = in.nextInt();
        
        d= Math.abs(num);
        if (num >= 10 && num<=99) {
            //To extract the digits
            tens = num / 10;
            ones = num % 10;

            //Calculation of the digits
            sum = tens + ones;
            prod = tens * ones;
            totdigit = sum+prod;

            //Checking
            String ans = (totdigit == num)?"Special Digit":"Not a Special Digit";
            System.out.println(ans);
        }
        else{
            System.out.println("PLease Enter a 2 Digit Number Again");
        }
        in.close();
    }
}