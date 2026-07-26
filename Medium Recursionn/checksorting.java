import java.util.*;

public class checksorting {
    //Strictly increasing 

    public static boolean isSorted(int a[],int idx){

        if(idx==a.length-1){
                return true;
        }
        if(a[idx]<a[idx+1]){
           return isSorted(a, idx+1);

        }else{
            return false;
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number of Array");
        int n = sc.nextInt();

        int a[]=new int[n];
        System.out.println("Enter Array");
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        System.out.println("Array is ");
        for(int i=0;i<n;i++){
            System.out.print(a[i]+ " ");
        }
        System.out.println(

        );

       System.out.println( isSorted(a, 0));
       sc.close();
    }
}
