import java.util.*;
public class Swapping
{
    public static void main(String args[])
    {
        Scanner in = new Scanner(System.in);
        int a,b;

        System.out.print("Enter the Value of A =");
        a=in.nextInt();

        System.out.print("Enter the value of B =");
        b =in.nextInt();
        a= a+b;
        b= a-b;
        a= a-b;

        System.out.println("The Numbers after Swapping are");
        System.out.println("A ="+ a);
        System.out.println("b ="+ b);

        in.close();
    }
}