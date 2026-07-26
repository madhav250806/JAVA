import java.util.*;

public class xraisedton {
    public static int raisedTo (int x , int n ){
    if(n==0){
        return 1;
    }
    if(n==1){
        return x;
    }
    return x*raisedTo(x, n-1);
}

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number ");
        int x = sc.nextInt();

        System.out.println("Enter the power factor of x");
        int n = sc.nextInt();

        int Ans = raisedTo(x, n);
        System.out.println(Ans);
        sc.close();
    }

}
