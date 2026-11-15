import java.util.*;
public class Char_Number
{
    public static void main(String args[])
    {
        Scanner in = new Scanner(System.in);
        char c;
        int n1, n2, n3, sum=0, prod=1;

        System.out.print("Enter ther first number =");
        n1 =in.nextInt();
        System.out.print("Enter the second number =");
        n2 =in.nextInt();
        System.out.print("Enter the third number");
        n3 =in.nextInt();

        System.out.println("Enter 's' for Sum and 'p' for product");
        c=in.next().charAt(0);

        if(c =='s')
        {
            sum=n1+n2+n3;
            System.out.println("The sum is ="+sum);
        }
        else if (c =='p')
        {
            prod =n1*n2*n3;
            System.out.println("The Product is ="+prod);
        }
        else
            System.out.println("INVALID CHARACTER ENTERED !!!");

        in.close();
    }
}