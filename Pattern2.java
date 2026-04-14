public class Pattern2 {
    public static void main(String[] args) {
        int i , j;
        System.out.println("Pattern");
        for(i=1; i<=5; i++)
        {
            for(j=1; j<=i; j++)
                System.out.print("@");
            System.out.println();
        }
    }
}
