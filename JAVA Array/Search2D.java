import java.util.*;

public class Search2D {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the numbers of rows");
        int rows = sc.nextInt();

        System.out.println("Enterr the numbers of columns");
        int cols = sc.nextInt();

        int a[][] = new int[rows][cols];
        System.out.println("Enter the 2D Array");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("2D Array is ");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Enter the NUMber to be Search");
        int b = sc.nextInt();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (a[i][j] == b) {
                    System.out.println("Number is found at (" + i + "," + j + ")");
                } else {
                    // System.out.println("Number not found ");
                }

            }
        }

        sc.close();
    }

}
