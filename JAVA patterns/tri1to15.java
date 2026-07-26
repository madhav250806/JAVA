import java.util.Scanner;

public class tri1to15 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number for length of right angle Triangle ");
        int n = sc.nextInt();
        int b = 1;
        
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=i;j++,b++)
            {
                System.out.print(" " +b);
            }
            System.out.println("");
        }
        sc.close();
    }
}
