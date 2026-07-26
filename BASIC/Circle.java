
//Make a program that takes the radius of a circle as input, calculates its radius and area and prints it as output to the user.



import java.util.Scanner;

public class Circle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Prompt the user
        System.out.print("Enter the radius of the circle: ");
        double radius = sc.nextDouble();

        // Calculate area and circumference
        double area = Math.PI * radius * radius;
        double circumference = 2 * Math.PI * radius;

        // Output the results
        System.out.println("Area of the circle: " + area);
        System.out.println("Circumference of the circle: " + circumference);
        
        sc.close(); // Always good practice to close the scanner
    }
}

