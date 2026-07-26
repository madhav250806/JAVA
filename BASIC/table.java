import java.util.Scanner;

public class table {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number ");
        int a = sc.nextInt();

        for(int i=10;i>=0;i--)
        {
            System.out.print("" +a);
            System.out.print("  x   " + i);
            System.out.println(" = " + i*a);
            sc.close();
        }
    }
}
