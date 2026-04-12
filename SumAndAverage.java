import java.util.Scanner;
public class SumAndAverage
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int a, b, c, sum, avg;
        //Variable Declaration
        System.out.println("Enter three numbers");
        a = sc.nextInt();
        //User input
        System.out.println("Enter second number");
        b = sc.nextInt();
        System.out.println("Enter third number");
        c = sc.nextInt();
        sum = a + b + c;//Calculating the sum
        avg = sum / 3;//Calculating the average
        System.out.println("Sum of three numbers is " + sum);
        //printing the sum
        System.out.println("Average of three numbers is " + avg);
        //printing the average
        sc.close();
    }
}