
import java.util.*;
//Another method    
public class xraisednwithlogn {
    public static int calcPower(int x, int n) {
        if (n == 0) {
            return 1;
        }
        if (n == 1) {
            return x;
        }
        //if n is even number 
        if(n%2==0){
            return  calcPower(x, n/2)* calcPower(x, n/2);
        }
        else//it will be odd 
        return calcPower(x, n/2)*calcPower(x, n/2)*x;   
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number ");
        int x = sc.nextInt();

        System.out.println("Enter the power factor of x");
        int n = sc.nextInt();

        int Ans = calcPower(x, n);
        System.out.println(Ans);
        sc.close();
    }

}
