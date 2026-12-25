import java.util.*;
public class Electronics {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String name;
        int amt=0, ch;
        double tax=0.0, dis=0.0, netamt=0.0, totamt=0.0,d=0.0;

        System.out.print("Enter the name of the Customer\t");
        name=in.nextLine();

        System.out.println("Press 1 for AC and 2 for LED TV");
        ch=in.nextInt();

        if(ch==1)
        {
            System.out.print("Enter your amount of purchase");
            amt= in.nextInt();
            if(amt <=20000)
                dis =  amt*5.0/100.0;
            if(amt>20000 && amt<=40000)
                dis = amt*7.5/100.0;
            if(amt>40000 && amt<=60000)
                dis = amt*10.0/100.0;
            if(amt>60000)
                dis = amt*12.0/100.0;

            
            totamt = amt-dis;
            tax = totamt*12.5/100.0;
            netamt = tax +totamt;
        }
        else if(ch ==2)
        {
             System.out.print("Enter your amount of purchase");
             amt= in.nextInt();

             if(amt <=20000)
                dis =  amt*2.5/100.0;
            if(amt>20000 && amt<=40000)
                dis = amt*5.0/100.0;
            if(amt>40000 && amt<=60000)
                dis = amt*7.0/100.0;
            if(amt>60000)
                dis = amt*8.5/100.0;

            totamt = amt-dis;
            tax = totamt*12.5/100.0;
            netamt = tax +totamt;
        }
        else
        {
            System.out.println("Wrong Choice entered");
            System.exit(0);
        }

        System.out.println("Customer Name \t"+name);
        System.out.println("Purchase Amount \t"+amt);
        System.out.println("The discount \t"+dis);
        System.out.println("The Tax \t"+tax);
        System.out.println("The Amount to be paid \t"+netamt);
        in.close();
    }
}
