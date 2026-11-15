import java.util.*;
public class LastDigi
{
    public static void main(String args[])
    {
        Scanner in =new Scanner(System.in);
        int num, lastd;
        System.out.print("Enter a 3 digit or a 4 digit Nmbner only");
        num=in.nextInt();
       
        if ((num>99 && num<=999)||(num>999 && num<=9999)) 
        {
            System.out.print("Enter a digit");
            lastd = in.nextInt();
            if(num%10==lastd)
            {
                System.out.println("The number ends with the given digit");
            }
            else
                System.out.println("The number does not end with the given digit");
        }
        else
            System.out.println("PLEASE ENTER A 3 OR 4 DIGIT NUMBER ONLY !!!");
        in.close();
    }

}