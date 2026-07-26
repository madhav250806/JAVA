import java.util.*;

public class add {

    public static int   calculateSum(int a, int b){
        int sum;
        sum = a+b;
        
        return sum;

    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first Number ");
        int num1 = sc.nextInt();
        
        System.out.println("Enter Second Number");
        int num2 = sc.nextInt();

        int sum=calculateSum(num1,num2);
        System.out.println("Sum of Number is "+sum);

        sc.close();
    }
    
}
