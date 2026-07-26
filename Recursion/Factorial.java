import java.util.*;

public class Factorial {
//Recursion
    public static int ofFactorial(int n) {

        if (n == 1 || n == 0) {
            return 1;
        } else {
            return n * ofFactorial(n - 1);
        }

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number for Factorial");
        int num = sc.nextInt();

        int factorial = ofFactorial(num);

        System.out.println("Factorial of the number is " + factorial);
        sc.close();

    }

}
