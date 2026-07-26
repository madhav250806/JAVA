import java.util.*;

public class Bubble {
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
        //time Complexity  = O(n^2)
        // Bubble sort
        for (int i = 0; i < b - 1; i++) {
            for (int j = 0; j < b - 1 - i; j++) {
                if (a[j] > a[j + 1]) {  // for DEscending a[j] < a[j+1]
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
        }

        System.out.println("After sorting of Array we get ");
        for (int i = 0; i < b; i++) {
            System.out.print(a[i] + " ");
        }

        sc.close();
    }
}

