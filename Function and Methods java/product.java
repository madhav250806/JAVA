import java.util.*;

public class product {

    public static int   calculateProduct(int a, int b){
        int product;
        product = a*b;
        
        return product;

    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first Number ");
        int num1 = sc.nextInt();
        
        System.out.println("Enter Second Number");
        int num2 = sc.nextInt();

        int product=calculateProduct(num1,num2);
        System.out.println("Product of Two Numbers is "+product);

        sc.close();
    }
    
}

