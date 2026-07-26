import java.util.*;

public class fibonacci {

    public static int calcfibonacci(int n){
        if(n <= 1){
            return n;
        }
        return calcfibonacci(n-1) + calcfibonacci(n-2);

    }

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Total number of Terms ");
        int n = sc.nextInt();

        for(int i=0;i<n;i++){
            System.out.print(calcfibonacci(i) + " ");
        }
        sc.close();
    }
    
}
