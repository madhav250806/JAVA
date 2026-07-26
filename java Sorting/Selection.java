import java.util.*;

public class Selection{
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
        //Time complexity = O(n^2)
        //Selection Sort
        for(int i =0 ;i<b-1;i++){
            int min = i;
            for(int j=i+1;j<b;j++){
                if(a[min]>a[j]){
                    min=j;
                }
            }
            int temp = a[min];
            a[min]=a[i];
            a[i]= temp ;
        }

        System.out.println("After sorting of Array we get ");
        for (int i = 0; i < b; i++) {
            System.out.print(a[i] + " ");
        }

        sc.close();
    }
}

