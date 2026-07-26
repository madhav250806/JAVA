import java.util.*;

public class insertion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of Array ");
        int b = sc.nextInt();

        int a[] = new int[b];

        System.out.println("Enter the element of Array ");
        for (int i = 0; i < b; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Before sorting our Array is ");
        for (int i = 0; i < b; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();

        //insertion sorting 
        // Time complexity
        for(int i=1;i<b;i++){
             int current = a[i];
             int j=i-1;
             while(j>=0 && current<a[j]){
                a[j+1]=a[j];
                j--;
             }
             //placement    
             a[j+1]=current ;
        }

        System.out.println("After sorting of Array we get ");
        for (int i = 0; i < b; i++) {
            System.out.print(a[i] + " ");
        }

        sc.close();
    }
}

