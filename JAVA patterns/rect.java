import java.util.Scanner;

public class rect {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ENter the length Rectangle ");
        int l = sc.nextInt();

        System.out.println("Enter the breadth of Rectangle");
        int b = sc.nextInt();

        System.out.println("\n");

        for(int i=0;i<l;i++)
        {
            for(int j=0;j<b;j++)
            {
                System.out.print("*");
            }
            System.out.print("\n");
        }
        sc.close();
    }
    
}
