import java.util.*;

public class F1{

   public static void printMyName(String name)
    {
        System.out.println(name);
        return;
    }
    public static void main(String argsString[])
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the Name");
        String name = sc.next();

        printMyName(name);

        sc.close();
    }

}