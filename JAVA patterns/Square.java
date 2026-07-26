import java.util.Scanner;

public class Square {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ENter the side of Square ");
        int num = sc.nextInt();
        System.out.println("\n");

        for(int i=0;i<num;i++)
        {
            for(int j=0;j<num;j++)
            {
                System.out.print("*");
            }
            System.out.print("\n");
        }
        sc.close();
    }
    
}